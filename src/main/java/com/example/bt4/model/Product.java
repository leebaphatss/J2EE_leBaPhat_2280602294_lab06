package com.example.bt4.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "product")
@Getter
@Setter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name", nullable = false, length = 100)
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;

    @Column(name = "price")
    @Min(value = 1, message = "Giá sản phẩm không được để trống")
    @Max(value = 9999999, message = "Giá sản phẩm không được lớn hơn 9999999")
    private int price;

    @Column(name = "image", length = 255)
    @Size(max = 200, message = "Tên hình ảnh không được quá 200 ký tự")
    private String image;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    private Category category;

    @Transient
    private Double discountedPrice;
}
