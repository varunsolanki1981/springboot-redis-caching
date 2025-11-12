package com.redis.cache.models.responses;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.redis.cache.models.Product;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;


@Setter
@Getter
@Accessors(chain = true)
public class ProductListResponse {
    private List<Product> data;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public ProductListResponse(@JsonProperty("data") List<Product> data) {
        this.data = data;
    }
}
