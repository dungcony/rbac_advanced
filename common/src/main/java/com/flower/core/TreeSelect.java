package com.flower.core;

import java.util.List;

public record TreeSelect(
        Long id,
        String label,
        boolean disabled,
        List<TreeSelect> children
) {
}