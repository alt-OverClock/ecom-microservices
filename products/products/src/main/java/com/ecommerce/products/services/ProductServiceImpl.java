package com.ecommerce.products.services;


import com.ecommerce.products.dto.ProductRequest;
import com.ecommerce.products.dto.ProductResponse;
import com.ecommerce.products.models.Product;
import com.ecommerce.products.resopsitory.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository productRepository ;
    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product new_product = new Product() ;
        updateFromProductRequest(new_product , productRequest);
        Product saved_product = productRepository.save(new_product);
        return mapToProductResponse(saved_product);
    }

    @Override
    public Product updateProduct(Long id, ProductRequest productRequest) {
        return productRepository.findById(id).filter(u->u.getId()!=null).map(
                existing_product-> {
                    updateFromProductRequest(existing_product, productRequest);
                    return productRepository.save(existing_product);
                }).orElseThrow(()-> new NullPointerException("No product found"));
    }

    @Override
    public List<ProductResponse> getAllproducts() {
        return productRepository.findByActiveTrue().stream().map(this::mapToProductResponse).collect(Collectors.toList());
    }

    @Override
    public boolean deleteProduct(Long id) {
        return productRepository.findById(id).map(
                product1 -> {
                    product1.setActive(false);
                    productRepository.save(product1);
                    return true ;
                })
        .orElse(false );
    }

    @Override
    public List<ProductResponse> searchProducts(String keyword) {
       return  productRepository.searchProducts(keyword).stream().
               map(this::mapToProductResponse).collect(Collectors.toList());
    }

    @Override
    public Optional<ProductResponse> getProductById(String id) {
        return productRepository.findByIdAndActiveTrue(Long.valueOf(id)).map(this::mapToProductResponse);
    }

    private  void updateFromProductRequest(Product product , ProductRequest productRequest){
        product.setProduct_name(productRequest.getProduct_name());
        product.setDescription((productRequest.getDescription()));
        product.setProduct_quantity(productRequest.getProduct_quantity());
        product.setCategory((productRequest.getCategory()));
        product.setPrice(productRequest.getPrice());
        product.setImageURL(productRequest.getImageURL());
    }
    private ProductResponse mapToProductResponse(Product saved_product){
        ProductResponse response = new ProductResponse() ;
        response.setId(String.valueOf(saved_product.getId()));
        response.setProduct_name(saved_product.getProduct_name());
        response.setProduct_quantity(saved_product.getProduct_quantity());
        response.setDescription(saved_product.getDescription());
        response.setCategory(saved_product.getCategory());
        response.setPrice(saved_product.getPrice());
        response.setImageURL(saved_product.getImageURL());
        return response ;
    }
}
