package com.flower.utils;

/**
 * Tiện ích escape và giải mã ký tự
 *
 * @author dungcony
 */
public class EscapeUtils {
    public static String clean(String content) {
        return new HTMLFilter().filter(content);
    }

}
