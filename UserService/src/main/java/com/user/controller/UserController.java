package com.user.controller;

import com.user.entities.User;
import com.user.services.UserService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.ws.rs.Path;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@EnableAspectJAutoProxy
@RequestMapping("/users")
@RequiredArgsConstructor
@AllArgsConstructor
public class UserController {
    @Autowired
    private UserService userService;

    // create user
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User saveUser = userService.saveUser(user);
//        new ResponseEntity<>(saveUser,);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveUser);
    }

    
    // single user get
    int retryCount = 1;
    @GetMapping("/{userId}")
//    @CircuitBreaker(name = "ratingHotelBreaker", fallbackMethod = "ratingHotelFallback")
//    @Retry(name = "ratingHotelRetry", fallbackMethod = "ratingHotelFallback")
    @RateLimiter(name = "userRateLimiter", fallbackMethod = "ratingHotelFallback")
    public ResponseEntity<User> singleUser(@PathVariable String userId) {
        log.info("retryCount : {}",retryCount++);
        
        log.info("Get Single User Handler :{}", "UserController");
        User user = userService.getUserById(userId);
        return ResponseEntity.status(HttpStatus.OK).body(user);
    }

//  creating fall back method for circuitbreaker
    public ResponseEntity<User> ratingHotelFallback(String userId, Exception ex){
        log.info("Fallback is executed because service is down : " + ex.getMessage());
        User user = User.builder()
                .email("dummy@gmail.com")
                .name("Dummy")
                .about("This is created dummy because some service is down")
                .userId("142255SS3DD")
                .build();
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(user);
    }
    
    
    
    // all user get
    @GetMapping
    public ResponseEntity<List<User>> allUser() {
        List<User> allUsers = this.userService.getAllUsers();

        return ResponseEntity.ok(allUsers);
    }
    
    @GetMapping("/validate/{userId}")
    public ResponseEntity<Boolean> validateUser(@PathVariable String userId){
        log.info("validate method in user service ");
        boolean valid = userService.existByUserId(userId);
        return ResponseEntity.ok(valid);
    }
}
