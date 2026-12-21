package com.flower.anotation;

import com.flower.utils.EscapeUtils;
import com.flower.utils.StringUtils;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

/**
 * Triển khai annotation tùy chỉnh kiểm tra xss
 *
 * @author dungcony
 */
public class XssImpl implements ConstraintValidator<Xss, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext constraintValidatorContext) {
        if (StringUtils.isBlank(value)) {
            return true;
        }
        return !containsHtml(value);
    }

    public static boolean containsHtml(String value) {
        // Nếu sau khi làm sạch khác với bản gốc, tức là có chứa nội dung nguy hiểm
        String cleaned = EscapeUtils.clean(value);
        return !cleaned.equals(value);
    }
}