package com.flower.core.entity;

import com.flower.core.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@Entity
public class User extends BaseEntity {
    /**
     * tên đăng nhập
     */
    @Column(length = 30, nullable = false)
    private String userName;

    /**
     * Mật khẩu
     */
    @Column(nullable = false)
    private String password;

    /**
     * Ảnh đại diện người dùng
     */
    private String avatar;

    /**
     * Giới tính người dùng
     */
    @Column(nullable = false)
    private String sex;

    /**
     * Email người dùng
     */
    @Column(length = 50)
    private String email;

    /**
     * Số điện thoại
     */
    @Column(length = 11)
    private String phoneNumber;

    /**
     * Thời gian đăng nhập cuối cùng
     */
    private Date loginDate;

    /**
     * Thời gian cập nhật mật khẩu cuối cùng
     */
    private Date pwdUpdateDate;

    private Set<Role> roles = new HashSet<>();

}
