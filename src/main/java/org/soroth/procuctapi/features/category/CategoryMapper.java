package org.soroth.procuctapi.features.category;

import org.mapstruct.Mapper;
import org.soroth.procuctapi.features.category.dto.CategoryRequest;
import org.soroth.procuctapi.features.category.dto.CategoryResponse;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse toResponse(Category category);
   Category toEntity(CategoryRequest request);
}
