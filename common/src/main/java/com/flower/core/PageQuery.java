package com.flower.core;

import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Set;

/**
 * Tham số phân trang và sắp xếp nhận từ client.
 *
 * @author dungcony
 */
@Getter
@Setter
@NullMarked
public class PageQuery {

    private static final int DEFAULT_SIZE = 10;
    private static final int MAX_SIZE = 500;

    private @Nullable Integer pageNum;      // bắt đầu từ 1
    private @Nullable Integer pageSize;
    private @Nullable String orderByColumn; // tên thuộc tính entity
    private @Nullable String isAsc;

    public Pageable toPageable(Set<String> sortableFields, Sort defaultSort) {
        int page = pageNum == null ? 0 : Math.max(pageNum - 1, 0);
        int size = pageSize == null ? DEFAULT_SIZE : Math.clamp(pageSize, 1, MAX_SIZE); // Java 21+
        return PageRequest.of(page, size, toSort(sortableFields, defaultSort));
    }

    private Sort toSort(Set<String> sortableFields, Sort defaultSort) {
        if (orderByColumn == null || orderByColumn.isBlank()) {
            return defaultSort;
        }
        if (!sortableFields.contains(orderByColumn)) {
            throw new IllegalArgumentException("Không hỗ trợ sắp xếp theo: " + orderByColumn);
        }
        boolean desc = "desc".equalsIgnoreCase(isAsc) || "descending".equalsIgnoreCase(isAsc);
        return Sort.by(desc ? Sort.Direction.DESC : Sort.Direction.ASC, orderByColumn);
    }
}
