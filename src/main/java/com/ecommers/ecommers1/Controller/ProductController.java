package com.ecommers.ecommers1.Controller;

import com.ecommers.ecommers1.Model.ProductModel;
import com.ecommers.ecommers1.Service.ProductService;
import com.ecommers.ecommers1.data.ProductModelData;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/Ecommers/")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }
    //creat product
    @PostMapping("/all")
    public ProductModel creatProduct(@RequestBody ProductModel product){
        return productService.creatProduct(product);
    }

    @PostMapping("/all1")
    public ProductModel creatProduct1(@RequestBody ProductModelData product){
        return productService.creatProduct1(product);
    }
    //getting product by ID
    @GetMapping("/{id}")
    public ProductModelData getProductById(@PathVariable Long id){

        ProductModel productModel = productService.getProductById(id);
        ProductModelData productModelData = new ProductModelData();

        productModelData.setName(productModel.getName());
        productModelData.setPrice(productModel.getPrice());
        productModelData.setStockQuantity(productModel.getStockQuantity());
        return productModelData;

    }

    @GetMapping("/all")
    public List<ProductModelData> getAllProducts(){

        List<ProductModel> productModels = productService.getAllProducts();
        List<ProductModelData> productModelDataList = new ArrayList<>();

        for (ProductModel productModel : productModels){

            ProductModelData productModelData = new ProductModelData();

            productModelData.setName(productModel.getName());
            productModelData.setPrice(productModel.getPrice());
            productModelData.setStockQuantity(productModel.getStockQuantity());

            productModelDataList.add(productModelData);
        }

        return productModelDataList;
    }

    @PutMapping("/{id}")
    public ProductModel updateProductByName(
            @PathVariable Long id,
            @RequestBody ProductModelData productModelData
    ){
      return productService.updateProductByName(id, productModelData);
   }

    @DeleteMapping("/{id}")
    public ProductModel deleteProductById(@PathVariable Long id ){
        return productService.deleteProductById(id);
    }
}
