//package com.deepak.kiddo.service;
//
//import com.deepak.kiddo.core.dto.ApiResponse;
//import com.deepak.kiddo.core.dto.PaginationDto;
//import com.deepak.kiddo.dto.ListProductResponse;
//import com.deepak.kiddo.dto.RequestProduct;
////import com.deepak.kiddo.dto.UpdateUser;
//import com.deepak.kiddo.entity.Product;
//import com.deepak.kiddo.exception.DuplicateException;
//import com.deepak.kiddo.repo.ProductRepo;
//import org.slf4j.LoggerFactory;
//import org.slf4j.Logger;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.domain.Sort;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//
//@Service
//public class ProductDeepakImplement implements ProductDeepak{
//    private static final Logger logger=LoggerFactory.getLogger(ProductDeepakImplement.class);
//
//    @Autowired
//    private ProductRepo productRepo;
//    public void saveProduct(RequestProduct requestProduct){
//        Product product = new Product();
//        product.setFirstName(requestProduct.getFirstName());
//        product.setLastName(requestProduct.getLastName());
//        product.setPrice(requestProduct.getPrice());
//        product.setCategory(requestProduct.getCategory());
//        product.setDescription(requestProduct.getDescription());
//        boolean existsByEmail=productRepo.existsByEmail(requestProduct.getEmail());
//        if(existsByEmail){
//            logger.error("Failed to save user due to email already exist");
//            throw new DuplicateException("user of this email aleardy exists");
//        }
//        product.setEmail(requestProduct.getEmail());
//        productRepo.save(product);
//    }
//
//    @Override
//    public ResponseEntity<ApiResponse<?>> listProduct(PaginationDto paginationDto) {
//        Pageable pageable = PageRequest.of(paginationDto.getPage(), paginationDto.getSize(), Sort.by(Sort.Direction.DESC, "id"));
//        //Page<Product> product = productRepo.findAll(pageable);
//        Page<Product>product;
//        if (paginationDto.getKeyword()!=null&&!paginationDto.getKeyword().trim().isEmpty()){
//            product=productRepo.searchUsers(paginationDto.getKeyword().trim(),pageable);
//        }
//        else {
//             product = productRepo.findAll(pageable);
//        }
//        List<ListProductResponse> listProductResponse = new ArrayList<>();
//       for (Product p : product) {
//           ListProductResponse listProductResponse1 = new ListProductResponse();
//           listProductResponse1.setEmail(p.getEmail());
//           listProductResponse1.setFirstName(p.getFirstName());
//           listProductResponse1.setLastName(p.getLastName());
//           listProductResponse1.setPrice(p.getPrice());
//           listProductResponse1.setCategory(p.getCategory());
//           listProductResponse.add(listProductResponse1);
//       }
//       ApiResponse<?> apiResponse = new ApiResponse<>(true,"userlisted sucessfully",200, LocalDateTime.now(),listProductResponse);
//        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
//    }
//    @Override
//    public ResponseEntity<ApiResponse<?>>deleteUser(Integer id)
//    {
//        Optional<Product> product = productRepo.findById(id);
//        if (product.isEmpty())
//        {
//            throw new RuntimeException("User not found with id:"+id);
//        }
//        Product product1=product.get();
//        product1.setDeleted(true);
//        productRepo.save(product1);
//        ApiResponse<?>response = new ApiResponse<>(true,"user deleted successfully",200, LocalDateTime.now(),product1);
//        return ResponseEntity.ok(response);
//    }
//
////    @Override
////    public ResponseEntity<ApiResponse<?>>updateProductById(UpdateUser updateUser)
////    {
////
////    }
//
//}
