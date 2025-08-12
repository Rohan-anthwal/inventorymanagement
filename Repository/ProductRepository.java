package com.inventoryManagement.inventoryManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventoryManagement.inventoryManagement.Entity.Product;

public interface ProductRepository extends JpaRepository<Product,Long>{
    
}
