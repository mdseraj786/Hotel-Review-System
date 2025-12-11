package com.user.services;

import com.user.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    // user operation

    // create user
    User saveUser(User user);

    // get all users
    List<User> getAllUsers();

    // get user by id
    User getUserById(String userId);

    // delete user
    void deleteUserById(String userId);

    boolean existByUserId(String userId);

    // update user
    // this is simply implemented by using saveUser methods

}
