package com.flower.filter;

/**
 * Bộ lọc HTML, dùng để loại bỏ nguy cơ lỗ hổng XSS.
 * <p>
 * Không cho phép thẻ HTML nào: mọi ký tự {@code <} và {@code >} đều được đổi thành
 * thực thể ({@code &lt;} / {@code &gt;}) nên trình duyệt chỉ hiển thị như văn bản thường,
 * không thể tạo thẻ {@code <script>}, {@code <img onerror=...>}, {@code <a href="javascript:...">}...
 * <p>
 * Văn bản thường (không chứa {@code <} hoặc {@code >}) được trả về nguyên vẹn, cùng một đối tượng,
 * nhờ vậy {@code XssImpl} có thể so sánh kết quả với bản gốc để biết chuỗi có chứa HTML hay không.
 *
 * @author dungcony
 */
public final class HTMLFilter {

    /**
     * Làm sạch chuỗi đầu vào.
     *
     * @param input chuỗi cần lọc, có thể null
     * @return chuỗi đã escape; trả về chính {@code input} nếu không cần thay đổi
     */
    public String filter(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        StringBuilder sb = null;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            String replacement = switch (c) {
                case '<' -> "&lt;";
                case '>' -> "&gt;";
                default -> null;
            };

            if (replacement != null) {
                if (sb == null) {
                    // Chỉ cấp phát khi thực sự có ký tự cần thay
                    sb = new StringBuilder(input.length() + 16);
                    sb.append(input, 0, i);
                }
                sb.append(replacement);
            } else if (sb != null) {
                sb.append(c);
            }
        }
        return sb == null ? input : sb.toString();
    }
}
