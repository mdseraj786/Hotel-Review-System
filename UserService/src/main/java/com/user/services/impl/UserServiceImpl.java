package com.user.services.impl;

import com.user.exceptions.ResourcesNotFoundException;
import com.user.entities.Hotel;
import com.user.entities.Rating;
import com.user.entities.User;
import com.user.external.services.HotelService;
import com.user.external.services.RatingService;
import com.user.repositories.UserRepository;
import com.user.services.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RestTemplate restTemplate;
    private final HotelService hotelService;
    private final RatingService ratingService;

    @Override
    public User saveUser(User user) {
        
        if(userRepository.existsByEmail(user.getEmail())){
            return user;
        }
        
        // generate unique user id
        String randomUserid = UUID.randomUUID().toString();
        user.setUserId(randomUserid);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        // fetch into databases
        List<User> allUsers = userRepository.findAll();

        allUsers = allUsers.stream().map(users -> users = getUserById(users.getUserId())).toList();
        return allUsers;
    }

    @Override
    public User getUserById(String userId) {
        // get users from databases
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourcesNotFoundException("user with given id is not found on server !!" + userId));

        // fetch ratings of above user form RATING-SERVICES -  http://localhost:8083/ratings/users/17381e6c-286c-4173-ac93-8d97ac818d7d

        // Rating[] ratingsOfUser = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/" + user.getUserId(), Rating[].class);
        Rating[] ratingsOfUser = ratingService.getRating(user.getUserId());

        // fetch all hotels for these corresponding rating from RATING-SERVICES
        Arrays.stream(ratingsOfUser).forEach(rating -> {
        // ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/" + rating.getHotelId(), Hotel.class);
        // rating.setHotel(forEntity.getBody());

            rating.setHotel(hotelService.getHotel(rating.getHotelId()));
        });

        user.setRatings(List.of(ratingsOfUser));
        return user;
    }

    @Override
    public void deleteUserById(String userId) {
        try {
            userRepository.deleteById(userId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean existByUserId(String userId) {
        log.info("calling user validation API for userId: {}",userId);
        return userRepository.existsByKeycloakId(userId);
    }
}
