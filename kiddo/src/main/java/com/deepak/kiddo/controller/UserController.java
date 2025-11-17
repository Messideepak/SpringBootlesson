//package com.deepak.kiddo.controller;
//
//import com.deepak.kiddo.dto.RequestUserRequest;
//import com.deepak.kiddo.entity.User;
//import com.deepak.kiddo.repo.UserRepo;
//import com.deepak.kiddo.service.UserService;
//import jakarta.validation.Valid;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//
//@RequestMapping("/api/user")
//
//public class UserController {
//    @Autowired
//    private UserService userService;
//    @PostMapping("/save")
//    public ResponseEntity<?> saveUser(@RequestBody @Valid RequestUserRequest userRequest){
//        userService.saveUser(userRequest);
//        return ResponseEntity.ok("created");
//    }
//
//
//
//
//}
