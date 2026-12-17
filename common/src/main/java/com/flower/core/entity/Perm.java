package com.flower.core.entity;

import com.flower.core.TreeEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Quyền trong hệ thống.
 *
 * <p>Mỗi quyền có thể là một thư mục, một màn hình hoặc một thao tác.
 * Các thông tin cây như {@code parentId}, {@code parentName},
 * {@code orderNum}, {@code ancestors} và {@code children} được kế thừa
 * từ {@link TreeEntity}.</p>
 */
@Getter
@Setter
@Entity
@Table(name = "permission")
public class Perm extends TreeEntity<Perm> {

    @Column(nullable = false, unique = true, length = 100)
    private String code;   // system:user:add

    private String icon;
}