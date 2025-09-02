package com.ecommerce.ecommerce_platform.request;

import com.ecommerce.ecommerce_platform.model.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
public class CreateProductRequest {

    private String title;
    private String description;
    private int price;
    private int discountedPrice;
    private int discountPercent;
    private int quantity;
    private String brand;
    private String color;
    private Set<Size> size = new HashSet<>();
    private String imageUrl;
    private String topLevelcategory;
    private String secondLevelcategory;
    private String thirdLevelcategory;
}
