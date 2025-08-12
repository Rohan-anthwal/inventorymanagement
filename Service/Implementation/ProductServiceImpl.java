package com.inventoryManagement.inventoryManagement.Service.Implementation;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.inventoryManagement.inventoryManagement.DTO.ProductDTO;
import com.inventoryManagement.inventoryManagement.Entity.Product;
import com.inventoryManagement.inventoryManagement.Repository.ProductRepository;
import com.inventoryManagement.inventoryManagement.Service.ProductService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService{
    private ProductRepository productRepository;

    private ModelMapper modelmapper;

    // Create New Prod
    @Override
    public ProductDTO createProduct(ProductDTO productdto){
        
        Product product = modelmapper.map(productdto, Product.class);
        
        Product saveProduct = productRepository.save(product);
        
        ProductDTO savedProduct = modelmapper.map(saveProduct,ProductDTO.class);

        return savedProduct;
    }

    // Update existing prod
    @Override
    public ProductDTO updateProduct(Long id, ProductDTO productdto){
        
        Product updated = productRepository.findById(id).orElseThrow();
        updated.setName(productdto.getName());
        updated.setCost(productdto.getCost());

        Product updatedProd = productRepository.save(updated);

        return modelmapper.map(updatedProd, ProductDTO.class);
    }

    // Get Prod with ID
    @Override
    public ProductDTO getProductById(Long id){
        Product fetchedProduct = productRepository.getReferenceById(id);
        return modelmapper.map(fetchedProduct,ProductDTO.class);
    }

    // Get All Prod
    @Override
    public List<ProductDTO> getAllProducts(){
        List<Product> ls = productRepository.findAll();
        List<ProductDTO> nls = new ArrayList<>();

        for(Product i : ls){
            nls.add(modelmapper.map(i,ProductDTO.class));
        }
        return nls;
    }

    // Delete Product
    @Override
    public void deleteProduct(Long productId){
        productRepository.deleteById(productId);
    }

}
