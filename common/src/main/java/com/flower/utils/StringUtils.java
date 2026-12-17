package com.flower.utils;


import java.util.Collection;

@SuppressWarnings("deprecation")
public class StringUtils extends org.apache.commons.lang3.StringUtils {
    /**
     * Chuỗi rỗng
     */
    private static final String NULLSTR = "";

    /**
     * Dấu gạch dưới
     */
    private static final char SEPARATOR = '_';

    /**
     * Dấu hoa thị
     */
    private static final char ASTERISK = '*';

    /**
     * Lấy tham số nếu không phải giá trị rỗng (null)
     *
     * @param value defaultValue Giá trị cần kiểm tra
     * @return value Giá trị trả về
     */
    public static <T> T nvl(T value, T defaultValue) {
        return value != null ? value : defaultValue;
    }

    /**
     * * Kiểm tra một Collection có rỗng hay không, bao gồm List, Set, Queue
     *
     * @param coll Collection cần kiểm tra
     * @return true: rỗng, false: không rỗng
     */
    public static boolean isEmpty(Collection<?> coll) {
        return isNull(coll) || coll.isEmpty();
    }

    /**
     * * Kiểm tra một đối tượng có rỗng (null) hay không
     *
     * @param object Object
     * @return true: rỗng, false: không rỗng
     */
    public static boolean isNull(Object object) {
        return object == null;
    }

    /**
     * * Kiểm tra một đối tượng có khác null hay không
     *
     * @param object Object
     * @return true: khác null, false: null
     */
    public static boolean isNotNull(Object object) {
        return !isNull(object);
    }


    /**
     * Kiểm tra chuỗi không rỗng và không phải chỉ gồm các ký tự khoảng trắng
     *
     * @param str Giá trị cần kiểm tra
     * @return Kết quả
     */
    public static boolean hasText(String str) {
        return (str != null && !str.isEmpty() && containsText(str));
    }

    private static boolean containsText(CharSequence str) {
        int strLen = str.length();
        for (int i = 0; i < strLen; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return true;
            }
        }
        return false;
    }

}
