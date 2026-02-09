package com.example.PixelCartP2.model;

import com.example.PixelCartP2.model.enums.Category;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String smallDescription;

    private int size;

    private float rating;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Lob
    private String Description;

    private int sellingPrice;
    private int discountPrice;

    @Lob
    private byte[] Image;

    public byte[] getProductIamge() {
        return this.Image;
    }

}
