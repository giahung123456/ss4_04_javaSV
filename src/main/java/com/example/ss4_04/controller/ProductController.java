package com.example.ss4_04.controller;

import com.example.ss4_04.entity.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
  List<Product> productDatabase = new ArrayList<>(List.of(
            new Product("P001", "iPhone 15 Pro", 1200.0, 50),
            new Product("P002", "MacBook Air M3", 1500.0, 30),
            new Product("P003", "AirPods Pro 2", 250.0, 100)
    ));
    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable("productId") String productId,
            @RequestBody Product updatedProductInfo) {

        Optional<Product> existingProductOpt = productDatabase.stream()
                .filter(p -> p.getProductId().equalsIgnoreCase(productId))
                .findFirst();

        if (existingProductOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không tìm thấy sản phẩm với ID: " + productId + " để cập nhật.");
        }

        Product currentProduct = existingProductOpt.get();
        currentProduct.setProductName(updatedProductInfo.getProductName());
        currentProduct.setPrice(updatedProductInfo.getPrice());
        currentProduct.setQuantity(updatedProductInfo.getQuantity());

        return ResponseEntity.ok(currentProduct);
    }


    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable("productId") String productId) {

        Optional<Product> productToDeleteOpt = productDatabase.stream()
                .filter(p -> p.getProductId().equalsIgnoreCase(productId))
                .findFirst();

        if (productToDeleteOpt.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không thể xóa dữ liệu. Sản phẩm có ID: " + productId + " không tồn tại.");
        }

        productDatabase.remove(productToDeleteOpt.get());

        return ResponseEntity.ok("Xác nhận: Đã xóa thành công sản phẩm có ID: " + productId);
    }
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productDatabase);
    }
}
