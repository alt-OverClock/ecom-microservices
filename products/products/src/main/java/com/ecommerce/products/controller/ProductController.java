package com.ecommerce.products.controller;



import com.ecommerce.products.dto.ProductRequest;
import com.ecommerce.products.dto.ProductResponse;
import com.ecommerce.products.models.Product;
import com.ecommerce.products.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    ProductService productService ;
    @PostMapping
    public ResponseEntity<ProductResponse> addProduct(@RequestBody ProductRequest productrequest){
        return new ResponseEntity<ProductResponse>(productService.createProduct(productrequest),HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id , @RequestBody ProductRequest productRequest){
        Product updated_product = productService.updateProduct( id , productRequest);
        return new ResponseEntity<>("Product is updated"+updated_product+"!!" , HttpStatus.OK);
    }
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts(){
        List<ProductResponse> productList = productService.getAllproducts();
        return  new ResponseEntity<>(productList  , HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable String id){
        return productService.getProductById(id).map(ResponseEntity::ok).
        orElseGet(()->ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        boolean deleted = productService.deleteProduct(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> SearchProducts(@RequestParam String keyword){
       List<ProductResponse> products =  productService.searchProducts(keyword);
       return new ResponseEntity<>(products,HttpStatus.OK);
    }
}
