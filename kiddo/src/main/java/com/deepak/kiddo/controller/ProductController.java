//package com.deepak.kiddo.controller;
//
//import com.deepak.kiddo.core.dto.ApiResponse;
//import com.deepak.kiddo.core.dto.PaginationDto;
//import com.deepak.kiddo.dto.RequestProduct;
//import com.deepak.kiddo.entity.Product;
//import com.deepak.kiddo.service.ProductDeepak;
//import com.deepak.kiddo.service.ProductService;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/product")
//
//public class ProductController {
//    @Autowired
//    private ProductDeepak productService;
//
//    @PostMapping("/save")
//    public ResponseEntity<?> saveProduct(@RequestBody @Valid RequestProduct  requestProduct){
//        productService.saveProduct(requestProduct);
//        return ResponseEntity.ok("product created successfully");
//    }
//    @PostMapping("/list")
//    public ResponseEntity<ApiResponse<?>> getAllProducts(@RequestBody @Valid PaginationDto paginationDto){
//        return productService.listProduct(paginationDto);
//    }
//    @DeleteMapping("/delete/{id}")
//    public ResponseEntity<ApiResponse<?>> deleteProduct(@PathVariable("id") Integer id){
//        return productService.deleteUser(id);
//    }
//
////    @PutMapping("/update/{id}")
////    public ResponseEntity<ApiResponse<?>> getProductById(@RequestBody @Valid RequestProduct requestProduct, @PathVariable int id){
////        return productService.listProduct();
////    }
//
//
//
//
//
//
//
//
//}
