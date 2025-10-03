package com.example.ProductService.controllers;

import com.example.ProductService.dtos.ProductResponseDto;
import com.example.ProductService.models.Product;
import com.example.ProductService.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    private ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/product/{id}")
    public ProductResponseDto getProductById(@PathVariable("id") Long id){
        Product product = productService.getProductById(id);
        return ProductResponseDto.from(product);
//        ProductResponseDto dummy = new ProductResponseDto();
//        dummy.setId(1L);
//        dummy.setTitle("abc");
//        dummy.setDescription("asfsadasd");
//        dummy.setPrice(10.0);
//        dummy.setImageUrl("asdasfd");
//
//        ResponseEntity<ProductResponseDto> responseEntity =
//                new ResponseEntity<>(dummy, HttpStatusCode.valueOf(202));
//        return responseEntity;
    }

    @GetMapping("/product")
    public String getAllProducts(){
        return "Hello World";
    }

    public void createProduct(){

    }

    public void deleteProduct(){

    }

    public void updateProduct(){

    }
}
