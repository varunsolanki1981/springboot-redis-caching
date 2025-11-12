package com.redis.cache.models.responses;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.redis.cache.models.Product;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ProductResponse {
    private Product data;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductResponse(@JsonProperty("data") Product data) {
        this.data = data;
    }
}