package com.ecommerce.user.services;



import com.ecommerce.user.dto.AddressDTO;
import com.ecommerce.user.dto.UserRequest;
import com.ecommerce.user.dto.UserResponse;
import com.ecommerce.user.models.Address;
import com.ecommerce.user.models.Users;
import com.ecommerce.user.respositoies.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements  UserService {

    @Autowired
    UserRepository userRepository;


    @Override
    public List<UserResponse> fetchAllUsers() {

        return userRepository.findAll().stream().map(this::maptoUserResponse).collect(Collectors.toList());
    }


    @Override
    public Users addUser(UserRequest userRequest) {
        System.out.println("In Service");
        System.out.println(userRequest.getAddress());
        Users users = new Users();

        updatefromRequest(users , userRequest);
       System.out.println(users.getAddress());
        return userRepository.save(users);
    }

    @Override
    public Optional<UserResponse> fetchUser(String id) {
        return userRepository.findById(String.valueOf(id)).map(this::maptoUserResponse);
    }

    @Override
    public Users updateUser(String id, UserRequest u_userRequest) {
        Users users =new Users() ;
        updatefromRequest(users , u_userRequest);
        return userRepository.findById(String.valueOf(id)).map(
                e_user -> {
                    e_user.setFirstname(users.getFirstname());
                    e_user.setLastname((users.getLastname()));
                    return userRepository.save(e_user);
                }).orElseThrow(() -> new RuntimeException("No user found with id" + id));

    }

    private void  updatefromRequest(Users users, UserRequest userRequest){
        users.setFirstname(userRequest.getFirstname());
        users.setLastname((userRequest.getLastname()));
        users.setEmail(userRequest.getEmail());
        users.setPhone((userRequest.getPhone()));
        if(userRequest.getAddress() != null){
            Address address = new Address() ;
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCity(userRequest.getAddress().getCity());
            address.setState(userRequest.getAddress().getState());
            address.setCountry(userRequest.getAddress().getCountry());
            users.setAddress(address);
        }


    }
    private UserResponse maptoUserResponse(Users user){

        UserResponse response = new UserResponse();
        response.setUserid(user.getUserid());
        response.setFirstname((user.getFirstname()));
        response.setLastname((user.getLastname()));
        response.setPhone(user.getPhone());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        if(user.getAddress()!= null){
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            response.setAddress(addressDTO);
        }

        return response;
    }

}
