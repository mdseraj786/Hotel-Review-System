package com.user.external.services;

import com.user.entities.Rating;
import jakarta.ws.rs.Path;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "RATING-SERVICE")
public interface RatingService {

    // get
    @GetMapping("/ratings/users/{userId}")
    Rating[] getRating(@PathVariable String userId);

    

    // post
    @PostMapping("/ratings")
    ResponseEntity<Rating> createRating(Rating values);

    // put
    @PutMapping("/ratings/{ratingId}")
    ResponseEntity<Rating> updateRating(@PathVariable String ratingId, Rating values);

    @DeleteMapping("/ratings/{ratingId}")
    void deleteRating(@PathVariable String ratingId);
}
