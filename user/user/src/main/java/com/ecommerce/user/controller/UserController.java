package com.ecommerce.user.controller;



import com.ecommerce.user.dto.UserRequest;
import com.ecommerce.user.dto.UserResponse;
import com.ecommerce.user.models.Users;
import com.ecommerce.user.services.UserService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService ;
    private static Logger logger = LoggerFactory.getLogger(UserController.class);

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return new ResponseEntity<>(userService.fetchAllUsers() , HttpStatus.OK) ;
    }

    @PostMapping
    public ResponseEntity<Users> addUser(@RequestBody UserRequest userRequest ){
        System.out.println("In controller");
        System.out.println(userRequest.getAddress());
        Users n_user = userService.addUser(userRequest);
        System.out.println(n_user.getAddress());
        return new  ResponseEntity<>(n_user,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String id ){
        logger.info("User with id:"+id);
        return userService.fetchUser(id).stream().map(ResponseEntity::ok).findFirst().orElseGet(()-> ResponseEntity.notFound().build());
    }

    @PutMapping("{id}")
    public ResponseEntity<String > updateUser(@PathVariable String id , @RequestBody UserRequest u_user){
        Users  updated_user = userService.updateUser(id , u_user);
        return new ResponseEntity<>("Update status : "+updated_user+"!!", HttpStatus.OK) ;
    }




}
