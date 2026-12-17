package com.flower.core;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Setter
@Getter
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * thời gian tạo
     */
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    /**
     * thời gian update gần nhất
     */
    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;

    // null = chưa xóa, có giá trị = đã xóa mềm vào thời điểm đó
    private Instant deletedAt;

    /**
     * Trạng thái hoạt động.
     * true  bth
     * false  ngừng hoạt động
     */
    @Column(nullable = false)
    private boolean status = true;

    @Version
    @Setter(AccessLevel.NONE) // Hibernate tự quản lý, không cho code gán tay
    private Long version;

    public boolean isDeleted() {
        return deletedAt != null;
    }

}