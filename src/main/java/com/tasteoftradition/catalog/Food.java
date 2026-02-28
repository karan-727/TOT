package com.tasteoftradition.catalog;

import com.tasteoftradition.entity.BaseEntity;
import com.tasteoftradition.entity.Seller;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "foods")
public class Food extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private Double price;

    private Integer quantity; // Available stock
    
    private boolean isAvailable = true;

    private String imageUrl;

    @Enumerated(EnumType.STRING)
    private FoodType foodType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id")
    private Seller seller;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    public enum FoodType {
        VEG,
        NON_VEG,
        JAIN,
        HALAL
    }
}
