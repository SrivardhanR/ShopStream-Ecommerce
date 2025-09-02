package com.ecommerce.ecommerce_platform.service;

import com.ecommerce.ecommerce_platform.exception.ProductException;
import com.ecommerce.ecommerce_platform.model.Product;
import com.ecommerce.ecommerce_platform.request.CreateProductRequest;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    public Product createProduct(CreateProductRequest req);

    public String deleteProduct(Long productId) throws ProductException;

    public Product updateProduct(Long productId , Product req) throws ProductException;

    public Product findProductById(Long productId) throws ProductException;

    public List<Product> findProductByCategory(String category);

    public Page<Product> getAllProduct(String category , List<String> colors , List<String> sizes , Integer minPrice ,
                                       Integer maxPrice , Integer minDiscount , String sort , String stock ,
                                       Integer pageNumber , Integer pageSize);


}
