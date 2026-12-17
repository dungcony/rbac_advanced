package com.flower.core.entity;

import com.flower.core.TreeEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

/**
 * Phòng ban, cơ sở để phân quyền dữ liệu.
 */
@Entity
@Getter
@Setter
public class Dept extends TreeEntity<Dept> {

    /**
     * Tên phòng ban.
     */
    @Column(nullable = false, length = 50)
    private String deptName;

    /**
     * Tên người phụ trách.
     */
    private String leader;

    /**
     * Số điện thoại liên hệ.
     */
    private String phone;

    /**
     * Email liên hệ.
     */
    private String email;
}