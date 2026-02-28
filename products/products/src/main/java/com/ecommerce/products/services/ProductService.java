package com.ecommerce.products.services;



import com.ecommerce.products.dto.ProductRequest;
import com.ecommerce.products.dto.ProductResponse;
import com.ecommerce.products.models.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    public ProductResponse createProduct(ProductRequest productRequest);
    public Product updateProduct(Long id , ProductRequest productRequest );
    public List<ProductResponse> getAllproducts() ;
     public boolean deleteProduct(Long id);
     public List<ProductResponse> searchProducts(String keyword);

    Optional<ProductResponse> getProductById(String id);
}
