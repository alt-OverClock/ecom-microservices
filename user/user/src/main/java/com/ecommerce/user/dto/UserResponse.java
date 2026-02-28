package com.ecommerce.user.dto;


import com.ecommerce.user.models.UserRole;
import lombok.Data;


@Data
public class UserResponse {

    private  String userid ;
    private  String firstname ;
    private String lastname ;
    private String email;
    private String phone ;
    private UserRole role = UserRole.CUSTOMER ;
    private AddressDTO address ;
}
