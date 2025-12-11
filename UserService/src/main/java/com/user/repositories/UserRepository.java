package com.user.repositories;

import com.user.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,String> {
   
   
    boolean existsByEmail(String email);

    boolean existsByKeycloakId(String userId);

    // if you want to implement any other method or query

}
