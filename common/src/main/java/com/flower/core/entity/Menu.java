package com.flower.core.entity;

import com.flower.core.TreeEntity;
import com.flower.enums.MenuType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Menu điều hướng. Chỉ phục vụ giao diện, quyền thật được kiểm tra qua {@link Perm}.
 *
 * @author dungcony
 */

@Entity
@Getter
@Setter
public class Menu extends TreeEntity<Menu> {

    /**
     * Tên hiển thị.
     */
    @Column(nullable = false, length = 50)
    private String menuName;

    /**
     * DIRECTORY: thư mục gom nhóm, PAGE: trang màn hình.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 1)
    private MenuType type;

    /**
     * Đường dẫn route trên frontend.
     */
    @Column(length = 200)
    private String path;

    /**
     * Component frontend, ví dụ "system/user/index". Thư mục thì để null.
     */
    private String component;

    /**
     * Tên icon.
     */
    private String icon;

    /**
     * false = ẩn khỏi thanh bên nhưng vẫn truy cập được.
     */
    private boolean visible = true;

    /**
     * Quyền cần có để thấy menu, null nếu không yêu cầu.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id")
    private Perm perm;
}