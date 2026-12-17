package com.flower.core;

import com.flower.core.model.LoginUser;
import com.flower.utils.DateUtils;
import com.flower.utils.SecurityUtils;
import jakarta.persistence.MappedSuperclass;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;

import java.beans.PropertyEditorSupport;
import java.util.Date;

@MappedSuperclass
public abstract class BaseController {
    protected final Logger log = LoggerFactory.getLogger(this.getClass());

    /**
     * Tự động chuyển chuỗi ngày tháng nhận từ frontend thành kiểu Date
     */
    @InitBinder
    public void initBinder(WebDataBinder binder) {
        // Chuyển đổi kiểu Date
        binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                setValue(DateUtils.parseDate(text));
            }
        });
    }

    /**
     * Lấy thông tin người dùng trong cache
     */
    public LoginUser getLoginUser() {
        return SecurityUtils.getLoginUser();
    }

    /**
     * Lấy ID người dùng đang đăng nhập
     */
    public Long getUserId() {
        return getLoginUser().getUserId();
    }

    /**
     * Lấy ID phòng ban của người dùng đang đăng nhập
     */
    public Long getDeptId() {
        return getLoginUser().getDeptId();
    }

    /**
     * Lấy tên người dùng đang đăng nhập
     */
    public String getUsername() {
        return getLoginUser().getUsername();
    }

}
