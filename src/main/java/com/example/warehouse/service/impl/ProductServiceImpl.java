package com.example.warehouse.service.impl;

import com.example.warehouse.dto.ProductDto;
import com.example.warehouse.entity.CafeProduct;
import com.example.warehouse.repository.CafeProductRepository;
import com.example.warehouse.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {
    
    @Autowired private CafeProductRepository repository;

    @Override
    @Transactional
    public CafeProduct addProduct(ProductDto dto) {
        CafeProduct product = new CafeProduct();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setOutletName(dto.getOutletName());
        return repository.save(product);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}