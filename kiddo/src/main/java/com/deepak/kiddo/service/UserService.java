//package com.deepak.kiddo.service;
//
//import com.deepak.kiddo.dto.RequestUserRequest;
//import com.deepak.kiddo.entity.User;
//import com.deepak.kiddo.repo.UserRepo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//
//public class UserService {
//    @Autowired
//    private UserRepo userRepo;
//    public User saveUser(RequestUserRequest requestUserRequest){
//        User user = new User();
//        user.setFirstName(requestUserRequest.getFirstName());
//        user.setLastName(requestUserRequest.getLastName());
//        user.setEmail(requestUserRequest.getEmail());
//        user.setPhone(requestUserRequest.getPhone());
//        user.setAddress(requestUserRequest.getEmail());
//        user.setPassword(requestUserRequest.getPassword());
//
//        return userRepo.save(user);
//
//    }
//}
