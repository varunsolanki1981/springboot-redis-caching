package com.redis.cache.models.responses;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.redis.cache.models.Category;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;


@Setter
@Getter
@Accessors(chain = true)
public class CategoryListResponse {
    private List<Category> data;

    @JsonCreator(mode = JsonCreator.Mode.PROPERTIES)
    public CategoryListResponse(@JsonProperty("data") List<Category> data) {
        this.data = data;
    }
}