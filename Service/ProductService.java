package com.inventoryManagement.inventoryManagement.Service;

import java.util.List;

import com.inventoryManagement.inventoryManagement.DTO.ProductDTO;

public interface ProductService {
    ProductDTO createProduct(ProductDTO product);

    ProductDTO updateProduct(Long id, ProductDTO product);
    
    ProductDTO getProductById(Long id);
    
    List<ProductDTO> getAllProducts();
    
    void deleteProduct(Long productId);
}
