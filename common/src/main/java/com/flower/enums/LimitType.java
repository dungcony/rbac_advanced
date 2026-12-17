package com.flower.enums;

/**
 * Loại giới hạn tốc độ
 *
 * @author ruoyi
 */

public enum LimitType {
    /**
     * Mặc định giới hạn tốc độ trên toàn hệ thống
     */
    DEFAULT,

    /**
     * Giới hạn tốc độ theo địa chỉ IP của người gửi yêu cầu
     */
    IP
}
