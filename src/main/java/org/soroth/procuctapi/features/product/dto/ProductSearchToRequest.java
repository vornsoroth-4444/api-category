package org.soroth.procuctapi.features.product.dto;

public record ProductSearchToRequest (
        String name,
        String description,
        String categoryName
){
}
