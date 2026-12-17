package com.flower.core.entity;

import com.flower.core.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * lớp tiện ích cache
 */
@Setter
@Getter
@Entity
public class Role extends BaseEntity {

    @Column(nullable = false)
    private String roleName;

    /**
     * quyền hạn vai trò
     */
    @Column(nullable = false)
    private String roleKey;

    /**
     * thứ tự vai trò
     */
    @Column(nullable = false)
    private Integer roleSort;
    /**
     * Phạm vi dữ liệu được cấp cho vai trò.
     *
     * <p>Mã lưu trong cột {@code data_scope}:</p>
     * <ul>
     *   <li>{@code 1}: Tất cả dữ liệu</li>
     *   <li>{@code 2}: Dữ liệu tùy chỉnh</li>
     *   <li>{@code 3}: Dữ liệu thuộc phòng ban hiện tại</li>
     *   <li>{@code 4}: Dữ liệu thuộc phòng ban hiện tại và cấp dưới</li>
     *   <li>{@code 5}: Chỉ dữ liệu của chính người dùng</li>
     * </ul>
     */
    @Column(nullable = false, length = 1)
    private String dataScope;

    @ManyToMany
    @JoinTable(name = "role_permission",
            joinColumns = @JoinColumn(name = "id"),
            inverseJoinColumns = @JoinColumn(name = "id"))
    private Set<Perm> permissions = new HashSet<>();
}
