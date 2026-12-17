package com.flower.anotation;

import java.lang.annotation.*;

/**
 * Annotation truy cập ẩn danh không cần xác thực
 *
 * @author dungcony
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Anonymous {
}
