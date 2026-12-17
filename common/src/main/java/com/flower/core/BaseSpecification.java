package com.flower.core;

import org.springframework.data.jpa.domain.Specification;

public class BaseSpecification {
    public static <T extends BaseEntity> Specification<T> notDeleted() {
        return (root, query, cb)
                -> cb.isNull(root.get("deleted_at"));
    }
}
