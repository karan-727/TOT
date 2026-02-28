package com.tasteoftradition.catalog;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequest {
    private String name;
    private Category.CategoryType type;
}
