package com.example.warehouse.service;
import com.example.warehouse.dto.ProductDto;
import com.example.warehouse.entity.CafeProduct;

public interface ProductService {
    CafeProduct addProduct(ProductDto productDto);
    void deleteProduct(Long id);
}