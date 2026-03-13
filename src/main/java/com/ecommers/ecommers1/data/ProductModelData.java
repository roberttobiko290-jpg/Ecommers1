package com.ecommers.ecommers1.data;

import com.ecommers.ecommers1.Model.ProductModel;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductModelData {
    private String name;
    private Double stockQuantity;
    private BigDecimal price;


    public  ProductModelData mapToEntity(ProductModelData productModelData){
        ProductModel product =new ProductModel();
        product.setName(productModelData.getName());
        product.setStockQuantity(productModelData.getStockQuantity());
        product.setPrice(productModelData.getPrice());

        return productModelData;
    }

    public  ProductModel mapToDto(ProductModel productModel){
        ProductModelData productModelData = new ProductModelData();
        productModelData.setName(productModelData.getName());
        productModelData.setStockQuantity(productModelData.getStockQuantity());
        productModelData.setPrice(productModelData.getPrice());

        return productModel;
    }

}
