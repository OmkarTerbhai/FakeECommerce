package com.app.ecommerce.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Getter
@Setter
@Builder
@Table(name = "products")
@NoArgsConstructor
@AllArgsConstructor
public class Product extends BaseEntity implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    public Long productId;

    @Column(name = "product_name")
    public String productName;

   @ManyToOne(fetch =  FetchType.LAZY)
   @JoinColumn(name = "category_id")
   private Category category;

   @Column(name = "price")
   public Double price;
}
