package com.ecommers.ecommers1.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "product_model", schema = "public")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductModel implements Serializable {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   private String name;
   private Double stockQuantity;
   private BigDecimal price;
}
