package org.soroth.procuctapi.features.category.dto;

public record UpdateCategoryRequest(
        String name,
        String description,
        Float price
) {
}
