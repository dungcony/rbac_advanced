package com.flower.core;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@MappedSuperclass
@Getter
@Setter
public abstract class TreeEntity<T extends TreeEntity<T>> extends BaseEntity {

    /**
     * Thứ tự hiển thị giữa các node cùng cấp, số nhỏ đứng trước.
     */
    @Column(nullable = false)
    private int orderNum;

    /**
     * Đường dẫn id từ gốc đến node cha, ví dụ "0,1,3".
     */
    @Column(nullable = false, length = 500)
    private String ancestors = "0";

    /**
     * Node cha, null nếu là node gốc.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private T parent;

    /**
     * Các node con trực tiếp.
     */
    @OneToMany(mappedBy = "parent")
    private List<T> children = new ArrayList<>();

    /**
     * Đặt node cha và tính lại ancestors (không cập nhật các node cấp dưới).
     */
    public void attachTo(T newParent) {
        this.parent = newParent;
        this.ancestors = newParent == null
                ? "0"
                : newParent.getAncestors() + "," + newParent.getId();
    }
}