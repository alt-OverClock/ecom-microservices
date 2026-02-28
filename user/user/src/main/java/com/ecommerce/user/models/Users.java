package com.ecommerce.user.models;



import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;


import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Document(collection = "users")
public class Users {
    @Id
    private String userid ;
    private  String firstname ;
    private String lastname ;
    @Indexed(unique = true)
    private String email;
    private String phone ;
    private UserRole role = UserRole.CUSTOMER ;
    private Address address ;
    @CreatedDate
    private LocalDateTime createdAt ;
    @LastModifiedDate
    private LocalDateTime updatedAt ;
}
