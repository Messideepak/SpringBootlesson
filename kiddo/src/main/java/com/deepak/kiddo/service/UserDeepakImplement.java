//package com.deepak.kiddo.service;
//import com.deepak.kiddo.core.dto.ApiResponse;
//import com.deepak.kiddo.dto.ListUserResponse;
//import com.deepak.kiddo.entity.User;
//import com.deepak.kiddo.repo.UserRepo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//@Service
//public class UserDeepakImplement implements UserDeepak {
//    @Autowired
//    private UserRepo userRepo;
//
//
//
//
//    @Override
//    public ResponseEntity<ApiResponse<?>> listUserResponse() {
//        List<User> user = userRepo.findAll();
//        List<ListUserResponse> listUserResponse = new ArrayList<>();
//        for (User user1 : user) {
//            ListUserResponse listUserResponse1 = new ListUserResponse();
//            listUserResponse1.setEmail(user1.getEmail());
//            listUserResponse1.setFirstName(user1.getFirstName());
//            listUserResponse1.setLastName(user1.getLastName());
//            listUserResponse.add(listUserResponse1);
//
//        }
//        ApiResponse<?> apiResponse = new ApiResponse<>(true, "user listed sucessfully", 200, LocalDateTime.now(), listUserResponse);
//        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
//
//    }
//
//}
//
