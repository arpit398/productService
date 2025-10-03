package com.example.ProductService.services;

import com.example.ProductService.dtos.FakeStoreProductResponseDto;
import com.example.ProductService.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class FakeStoreProductService implements ProductService{

    private RestTemplate restTemplate;

    @Autowired
    public FakeStoreProductService(RestTemplate restTemplate){
        this.restTemplate = new RestTemplate();
    }
    @Override
    public Product getProductById(Long id) {
        FakeStoreProductResponseDto responseDto = restTemplate.getForObject("" +
                "https://fakestoreapi.com/products/" + id,
                FakeStoreProductResponseDto.class);
        return responseDto.toProduct();
    }
}
