package com.flower.filter;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Bộ lọc HTML dạng whitelist: giữ lại một số thẻ vô hại ({@code a, img, b, strong, i, em}),
 * loại bỏ mọi thẻ và thuộc tính còn lại.
 * <b>Lưu ý:</b> vẫn dùng regex để hiểu HTML nên có thể còn kiểu lệch khác chưa được phát hiện.
 *
 * @author dungcony
 */
public final class HTMLFilter {

    private static final Pattern P_COMMENTS = Pattern.compile("<!--(.*?)-->", Pattern.DOTALL);
    private static final Pattern P_TAGS = Pattern.compile("<(.*?)>", Pattern.DOTALL);
    private static final Pattern P_END_TAG = Pattern.compile("^/([a-z0-9]+)", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
    private static final Pattern P_START_TAG = Pattern.compile("^([a-z0-9]+)(.*?)(/?)$", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
    private static final Pattern P_QUOTED_ATTRIBUTES = Pattern.compile("([a-z0-9]+)=([\"'])(.*?)\\2", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
    private static final Pattern P_UNQUOTED_ATTRIBUTES = Pattern.compile("([a-z0-9]+)(=)([^\"\\s']+)", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
    private static final Pattern P_PROTOCOL = Pattern.compile("^([^:]+):", Pattern.CASE_INSENSITIVE | Pattern.DOTALL);
    private static final Pattern P_ENTITY = Pattern.compile("&#(\\d+);?");
    private static final Pattern P_ENTITY_UNICODE = Pattern.compile("&#x([0-9a-f]+);?");
    private static final Pattern P_ENCODE = Pattern.compile("%([0-9a-f]{2});?");
    private static final Pattern P_VALID_ENTITIES = Pattern.compile("&([^&;]*)(?=(;|&|$))");
    private static final Pattern P_STRAY_LEFT_ARROW = Pattern.compile("<([^>]*?)(?=<|$)");
    private static final Pattern P_STRAY_RIGHT_ARROW = Pattern.compile("(^|>)([^<]*?)(?=>)");
    private static final Pattern P_BOTH_ARROWS = Pattern.compile("<>");

    private static final Map<String, List<String>> ALLOWED = Map.of(
            "a", List.of("href", "target"),
            "img", List.of("src", "width", "height", "alt"),
            "b", List.of(),
            "strong", List.of(),
            "i", List.of(),
            "em", List.of());
    private static final List<String> SELF_CLOSING = List.of("img");
    private static final List<String> NEED_CLOSING = List.of("a", "b", "strong", "i", "em");
    private static final List<String> PROTOCOL_ATTRS = List.of("src", "href");
    private static final List<String> ALLOWED_PROTOCOLS = List.of("http", "https", "mailto");
    private static final List<String> ALLOWED_ENTITIES = List.of("amp", "gt", "lt", "quot");

    private static final List<Pattern> REMOVE_BLANKS = new ArrayList<>();

    static {
        for (String tag : NEED_CLOSING) {
            REMOVE_BLANKS.add(Pattern.compile("<" + tag + "(\\s[^>]*)?></" + tag + ">"));
            REMOVE_BLANKS.add(Pattern.compile("<" + tag + "(\\s[^>]*)?/>"));
        }
    }

    /**
     * Số thẻ đang mở của từng loại, dùng để tự đóng thẻ còn thiếu.
     */
    private final Map<String, Integer> tagCounts = new LinkedHashMap<>();

    /**
     * Lọc chuỗi do người dùng gửi lên.
     *
     * @param input chuỗi có thể chứa HTML, có thể null
     * @return chuỗi chỉ còn các thẻ trong whitelist
     */
    public String filter(final String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        tagCounts.clear();
        String s = escapeComments(input);
        s = escapeStrayBrackets(s);
        s = checkTags(s);
        return removeBlanks(s);
    }

    private static String escapeComments(final String s) {
        final Matcher m = P_COMMENTS.matcher(s);
        final StringBuilder buf = new StringBuilder();
        if (m.find()) {
            final String inner = m.group(1).replace("&", "&amp;").replace("\"", "&quot;")
                    .replace("<", "&lt;").replace(">", "&gt;");
            m.appendReplacement(buf, Matcher.quoteReplacement("<!--" + inner + "-->"));
        }
        m.appendTail(buf);
        return buf.toString();
    }

    private static String escapeStrayBrackets(String s) {
        s = P_STRAY_LEFT_ARROW.matcher(s).replaceAll("&lt;$1");
        s = P_STRAY_RIGHT_ARROW.matcher(s).replaceAll("$1$2&gt;<");
        return P_BOTH_ARROWS.matcher(s).replaceAll("");
    }

    private String checkTags(final String s) {
        final Matcher m = P_TAGS.matcher(s);
        final StringBuilder buf = new StringBuilder();
        while (m.find()) {
            m.appendReplacement(buf, Matcher.quoteReplacement(processTag(m.group(1))));
        }
        m.appendTail(buf);

        // đóng nốt các thẻ còn mở
        for (Map.Entry<String, Integer> e : tagCounts.entrySet()) {
            for (int i = 0; i < e.getValue(); i++) {
                buf.append("</").append(e.getKey()).append(">");
            }
        }
        return buf.toString();
    }

    private static String removeBlanks(String s) {
        for (Pattern p : REMOVE_BLANKS) {
            s = p.matcher(s).replaceAll("");
        }
        return s;
    }

    private String processTag(final String s) {
        Matcher m = P_END_TAG.matcher(s);
        if (m.find()) {
            final String name = m.group(1).toLowerCase(Locale.ROOT);
            if (ALLOWED.containsKey(name) && !SELF_CLOSING.contains(name) && tagCounts.containsKey(name)) {
                tagCounts.merge(name, -1, Integer::sum);
                return "</" + name + ">";
            }
        }

        m = P_START_TAG.matcher(s);
        if (m.find()) {
            final String name = m.group(1).toLowerCase(Locale.ROOT);
            final String body = m.group(2);
            String ending = m.group(3);

            if (!ALLOWED.containsKey(name)) {
                return "";
            }

            final List<String> names = new ArrayList<>();
            final List<String> values = new ArrayList<>();
            final Matcher quoted = P_QUOTED_ATTRIBUTES.matcher(body);
            while (quoted.find()) {
                names.add(quoted.group(1));
                values.add(quoted.group(3));
            }
            final Matcher unquoted = P_UNQUOTED_ATTRIBUTES.matcher(body);
            while (unquoted.find()) {
                names.add(unquoted.group(1));
                values.add(unquoted.group(3));
            }

            final StringBuilder params = new StringBuilder();
            for (int i = 0; i < names.size(); i++) {
                final String paramName = names.get(i).toLowerCase(Locale.ROOT);
                String paramValue = values.get(i);
                if (ALLOWED.get(name).contains(paramName)) {
                    if (PROTOCOL_ATTRS.contains(paramName)) {
                        paramValue = processParamProtocol(paramValue);
                    }
                    params.append(' ').append(paramName).append("=\"")
                            .append(escapeAttr(paramValue)).append('"');
                }
            }

            if (SELF_CLOSING.contains(name)) {
                ending = " /";
            }
            if (NEED_CLOSING.contains(name)) {
                ending = "";
            }
            if (ending == null || ending.isEmpty()) {
                tagCounts.merge(name, 1, Integer::sum);
            } else {
                ending = " /";
            }
            return "<" + name + params + ending + ">";
        }

        // comment hoặc thứ không nhận ra: bỏ
        return "";
    }

    private static String escapeAttr(final String v) {
        return v.replace("\"", "&quot;").replace("'", "&#39;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private static String processParamProtocol(String s) {
        s = decodeEntities(s);
        final Matcher m = P_PROTOCOL.matcher(s);
        if (m.find()) {
            final String protocol = m.group(1);
            if (!ALLOWED_PROTOCOLS.contains(protocol.toLowerCase(Locale.ROOT))) {
                // giao thức lạ (javascript:, data:...) -> biến thành neo nội bộ
                s = "#" + s.substring(protocol.length() + 1);
                if (s.startsWith("#//")) {
                    s = "#" + s.substring(3);
                }
            }
        }
        return s;
    }

    /**
     * Đọc mã ký tự an toàn: số sai hoặc quá lớn đều thành ký tự thay thế U+FFFD.
     */
    private static char parseCode(final String digits, final int radix) {
        try {
            final int cp = Integer.parseInt(digits, radix);
            return (cp < 0 || cp > 0xFFFF) ? '�' : (char) cp;
        } catch (NumberFormatException e) {
            return '�';
        }
    }

    private static String decodeEntities(String s) {
        s = replaceCodes(P_ENTITY, s, 10);
        s = replaceCodes(P_ENTITY_UNICODE, s, 16);
        s = replaceCodes(P_ENCODE, s, 16);
        return validateEntities(s);
    }

    private static String replaceCodes(final Pattern p, final String s, final int radix) {
        final Matcher m = p.matcher(s);
        final StringBuilder buf = new StringBuilder();
        while (m.find()) {
            m.appendReplacement(buf, Matcher.quoteReplacement(String.valueOf(parseCode(m.group(1), radix))));
        }
        m.appendTail(buf);
        return buf.toString();
    }

    /**
     * Entity hợp lệ thì giữ, còn lại đổi dấu {@code &} thành {@code &amp;}.
     */
    private static String validateEntities(final String s) {
        final Matcher m = P_VALID_ENTITIES.matcher(s);
        final StringBuilder buf = new StringBuilder();
        while (m.find()) {
            final String name = m.group(1);
            final String term = m.group(2);
            final String out = ";".equals(term) && ALLOWED_ENTITIES.contains(name) ? "&" + name : "&amp;" + name;
            m.appendReplacement(buf, Matcher.quoteReplacement(out));
        }
        m.appendTail(buf);
        return buf.toString();
    }
}
