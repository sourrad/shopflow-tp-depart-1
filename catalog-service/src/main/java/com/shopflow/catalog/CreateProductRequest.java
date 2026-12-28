package com.shopflow.catalog;

public record CreateProductRequest(@NotBlank String name, @Pattern String sku, @DecimalMin BigDecimal price) {
}