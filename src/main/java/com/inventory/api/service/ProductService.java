package com.inventory.api.service;

import com.inventory.api.model.dto.ProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    ProductDTO createProduct(ProductDTO productDTO);
    
    Page<ProductDTO> getAllProducts(Pageable pageable);
    
    ProductDTO getProductById(Long id);
    
    ProductDTO updateProduct(Long id, ProductDTO productDTO);
    
    void deleteProduct(Long id);
    
    ProductDTO updateStock(Long id, Integer quantity);
}
