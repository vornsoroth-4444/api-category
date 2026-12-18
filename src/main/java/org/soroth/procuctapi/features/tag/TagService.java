package org.soroth.procuctapi.features.tag;

import org.soroth.procuctapi.features.tag.dto.TagRequest;
import org.soroth.procuctapi.features.tag.dto.TagResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TagService {
    TagResponse createTag(TagRequest request);
    Page<TagResponse> getAllTags(Pageable pageable);
}
