package com.flower.anotation;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation tùy chỉnh kiểm tra xss
 *
 * @author ruoyi
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(value = {ElementType.METHOD, ElementType.FIELD, ElementType.CONSTRUCTOR, ElementType.PARAMETER})
@Constraint(validatedBy = {XssImpl.class})
public @interface Xss {
    String message()

            default "Không cho phép bất kỳ tập lệnh nào chạy";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
