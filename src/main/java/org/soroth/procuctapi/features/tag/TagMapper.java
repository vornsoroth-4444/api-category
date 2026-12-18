package org.soroth.procuctapi.features.tag;

import org.mapstruct.Mapper;
import org.soroth.procuctapi.features.tag.dto.TagRequest;
import org.soroth.procuctapi.features.tag.dto.TagResponse;

@Mapper(componentModel = "spring")
public interface TagMapper {
    TagResponse toResponse(Tag tag);
    Tag toEntity(TagRequest tagRequest);
}
