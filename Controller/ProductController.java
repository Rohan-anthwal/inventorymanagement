package com.inventoryManagement.inventoryManagement.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventoryManagement.inventoryManagement.DTO.ProductDTO;
import com.inventoryManagement.inventoryManagement.Service.ProductService;

import lombok.AllArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@AllArgsConstructor
@RequestMapping("inventory/product")
public class ProductController {

    private ProductService productservice;

    @GetMapping("/allproducts")
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        List<ProductDTO> ls = productservice.getAllProducts();
        return new ResponseEntity<>(ls,HttpStatus.OK);
    }

    @GetMapping("id")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable("id") Long productId) {
        ProductDTO productdto = productservice.getProductById(productId);
        return new ResponseEntity<>(productdto,HttpStatus.OK);
    }

    @PostMapping("create")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productdto) {

        ProductDTO savedProduct = productservice.createProduct(productdto);
 
        return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
    }

    @DeleteMapping("id")
    public ResponseEntity<String> deleteProduct(@PathVariable("id") Long productid){
        productservice.deleteProduct(productid);
        return new ResponseEntity<>("Deleted",HttpStatus.OK);
    }
    
}
