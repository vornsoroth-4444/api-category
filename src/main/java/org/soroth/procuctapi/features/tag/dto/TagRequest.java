package org.soroth.procuctapi.features.tag.dto;

import lombok.Builder;

@Builder
public record TagRequest(
        String name
) {
}
