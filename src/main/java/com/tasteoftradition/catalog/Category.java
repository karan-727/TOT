package com.tasteoftradition.catalog;

import com.tasteoftradition.entity.BaseEntity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "categories")
public class Category extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String name;

    @Enumerated(EnumType.STRING)
    private CategoryType type;

    public enum CategoryType {
        RELIGION,
        TRADITION
    }
}
