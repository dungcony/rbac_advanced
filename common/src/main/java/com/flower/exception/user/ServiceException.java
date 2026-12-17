package com.flower.exception.user;

import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Ngoại lệ nghiệp vụ
 * ServiceException
 *
 * @author dungcony
 */
@Getter
@NoArgsConstructor
public class ServiceException extends RuntimeException {

    private static final long serialVersionId = 1L;
    /**
     * Mã lỗi
     */
    private Integer code;

    /**
     * Thông báo lỗi
     */
    private String message;

    /**
     * Chi tiết lỗi, lỗi gỡ rối nội bộ
     * <p>
     */
    private String detailMessage;

    public ServiceException(String message) {
        this.message = message;
    }

    public ServiceException(String message, Integer code) {
        this.message = message;
        this.code = code;
    }

    public ServiceException setMessage(String message) {
        this.message = message;
        return this;
    }

    public ServiceException setDetailMessage(String detailMessage) {
        this.detailMessage = detailMessage;
        return this;
    }

}

