package com.gateway.user;

import lombok.*;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class User {

    private String userId;
    
    private String keycloakId;
   
    private String name;


    private String email;
    private String about;
    

    private List<Rating> ratings;
}
