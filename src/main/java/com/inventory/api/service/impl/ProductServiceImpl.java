package com.inventory.api.service.impl;

import com.inventory.api.exception.ResourceNotFoundException;
import com.inventory.api.model.domain.Product;
import com.inventory.api.model.dto.ProductDTO;
import com.inventory.api.repository.ProductRepository;
import com.inventory.api.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ModelMapper mapper;

    @Override
    @Transactional
    public ProductDTO createProduct(ProductDTO productDTO) {
        Product product = mapper.map(productDTO, Product.class);
        Product savedProduct = repository.save(product);
        return mapper.map(savedProduct, ProductDTO.class);
    }

    @Override
    public Page<ProductDTO> getAllProducts(Pageable pageable) {
        return repository.findAll(pageable)
                .map(product -> mapper.map(product, ProductDTO.class));
    }

    @Override
    public ProductDTO getProductById(Long id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        return mapper.map(product, ProductDTO.class);
    }

    @Override
    @Transactional
    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        Product existingProduct = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));

        existingProduct.setName(productDTO.getName());
        existingProduct.setDescription(productDTO.getDescription());
        existingProduct.setCategory(productDTO.getCategory());
        existingProduct.setPrice(productDTO.getPrice());
        existingProduct.setQuantityInStock(productDTO.getQuantityInStock());
        existingProduct.setSupplier(productDTO.getSupplier());

        Product updatedProduct = repository.save(existingProduct);
        return mapper.map(updatedProduct, ProductDTO.class);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    @Transactional
    public ProductDTO updateStock(Long id, Integer quantity) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
        
        product.setQuantityInStock(quantity);
        Product updatedProduct = repository.save(product);
        return mapper.map(updatedProduct, ProductDTO.class);
    }
}
