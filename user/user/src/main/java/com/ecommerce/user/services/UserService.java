package com.ecommerce.user.services;



import com.ecommerce.user.dto.UserRequest;
import com.ecommerce.user.dto.UserResponse;
import com.ecommerce.user.models.Users;

import java.util.List;
import java.util.Optional;

public interface UserService {

    public List<UserResponse> fetchAllUsers() ;
    public Users addUser(UserRequest userRequest) ;

    public Optional<UserResponse> fetchUser(String id);
    public Users  updateUser(String id , UserRequest userRequest );
}
