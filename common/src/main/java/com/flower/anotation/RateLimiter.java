package com.flower.anotation;

import com.flower.constrant.CacheConstants;
import com.flower.enums.LimitType;

import java.lang.annotation.*;

/**
 * Annotation giới hạn lưu lượng
 *
 * @author dungcony
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RateLimiter {
    /**
     * Key giới hạn lưu lượng
     */
    public String key() default CacheConstants.RATE_LIMIT_KEY;

    /**
     * Thời gian giới hạn lưu lượng, đơn vị giây
     */
    public int time() default 60;

    /**
     * Số lần giới hạn lưu lượng
     */
    public int count() default 100;

    /**
     * Loại giới hạn lưu lượng
     */
    public LimitType limitType() default LimitType.DEFAULT;
}
