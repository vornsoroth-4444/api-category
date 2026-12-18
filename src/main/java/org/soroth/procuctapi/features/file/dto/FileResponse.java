package org.soroth.procuctapi.features.file.dto;

import lombok.Builder;

@Builder
public record FileResponse(
        String name,
        String caption,
        String extension,
        Long size,
        String url
) {
}
