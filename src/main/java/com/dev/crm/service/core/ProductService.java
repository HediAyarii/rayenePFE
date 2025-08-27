package com.dev.crm.service.core;

import com.dev.crm.domain.provider.Product;
import com.dev.crm.domain.provider.Provider;
import com.dev.crm.exception.NotFoundException;
import com.dev.crm.mapper.ProductMapper;
import com.dev.crm.model.request.product.CreateProductRequest;
import com.dev.crm.model.request.product.UpdateProductRequest;
import com.dev.crm.repository.ProductRepository;
import com.dev.crm.repository.ProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProviderRepository providerRepository;
    private final ProductMapper productMapper;

    public Product createProduct(CreateProductRequest request) {
        Provider provider = providerRepository.findById(request.getProviderId())
                .orElseThrow(() -> new NotFoundException("Provider not found with id: " + request.getProviderId()));
        Product product = productMapper.createProductRequestToProduct(request);
        product.setProvider(provider);
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, UpdateProductRequest request) {
        Product product = getProductById(id);
        productMapper.updateProductRequestToProduct(request, product);
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found with id: " + id));
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProductsByProviderId(Long providerId) {
        return productRepository.findAllByProviderId(providerId);
    }

} 