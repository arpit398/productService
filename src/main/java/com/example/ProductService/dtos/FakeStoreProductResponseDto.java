package com.example.ProductService.dtos;

import com.example.ProductService.models.Category;
import com.example.ProductService.models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductResponseDto {
    private Long id;
    private String title;
    private String price;
    private String category;
    private String description;
    private String image;

    public Product toProduct(){
        Product product = new Product();
        product.setId(this.id);
        product.setTitle(this.title);
        product.setPrice(Double.valueOf(this.price));
        product.setDescription(this.description);
        product.setImageUrl(this.image);

        Category category = new Category();
        category.setName(this.category);

        product.setCategory(category);

        return product;

    }
}
