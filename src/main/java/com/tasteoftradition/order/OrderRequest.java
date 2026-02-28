package com.tasteoftradition.order;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequest {
    private String deliveryAddress;
    private String phone;
}
