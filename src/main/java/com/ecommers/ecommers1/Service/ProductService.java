package com.ecommers.ecommers1.Service;

import com.ecommers.ecommers1.Model.ProductModel;
import com.ecommers.ecommers1.Repository.ProductRepository;
import com.ecommers.ecommers1.data.ProductModelData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    public ProductModel updateProductByName(Long id, ProductModelData productModelData) {
        ProductModel product = productRepository.findById(id).orElse(null);

        if(product != null){
            product.setName(productModelData.getName());
            product.setStockQuantity(productModelData.getStockQuantity());
            product.setPrice(productModelData.getPrice());
            return productRepository.save(product);
        }

        return null;

    }

    public ProductModel getProductById(Long id)  {
        return productRepository.findById(id).orElse(null);

    }

    public List<ProductModel> getAllProducts()  {
        return productRepository.findAll();

    }

    public ProductModel creatProduct(ProductModel product) {
        return productRepository.save(product);
    }

    public ProductModel creatProduct1(ProductModelData productModelData) {
        ProductModel product =new ProductModel();
        product.setName(productModelData.getName());
        product.setStockQuantity(productModelData.getStockQuantity());
        product.setPrice(productModelData.getPrice());
        return productRepository.save(product);
    }



    public ProductModel deleteProductById(Long id) {

        ProductModel product = productRepository.findById(id).orElse(null);

            if(product != null){
                productRepository.delete(product);
            }

            return product;
    }


}
