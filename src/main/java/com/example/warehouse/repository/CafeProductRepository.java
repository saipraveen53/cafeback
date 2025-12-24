package com.example.warehouse.repository;

import com.example.warehouse.entity.CafeProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CafeProductRepository extends JpaRepository<CafeProduct, Long> {
    boolean existsByNameAndOutletName(String name, String outletName);
}