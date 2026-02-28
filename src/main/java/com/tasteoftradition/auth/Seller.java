package com.tasteoftradition.auth;

import com.tasteoftradition.common.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "sellers")
public class Seller extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(nullable = false)
    private String kitchenName;

    @Column(length = 1000)
    private String kitchenDescription;

    private boolean isApproved = false;
}
