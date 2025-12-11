package com.rating.controller;

import com.rating.entiites.Rating;
import com.rating.services.RatingService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
@AllArgsConstructor
public class RatingController {
    private final RatingService ratingService;

    // create
    @PostMapping
    public ResponseEntity<Rating> createRating(@RequestBody Rating rating){
        Rating createdRating = ratingService.create(rating);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdRating);
    }

    // get all
    @GetMapping
    public ResponseEntity<List<Rating> >getAllRating(){
        return ResponseEntity.ok(ratingService.getAllRating());
    }

// get all rating by userId
    @GetMapping("/users/{userId}")
    public ResponseEntity<List<Rating> > getRatingByUserId(@PathVariable String userId){
        return ResponseEntity.ok(ratingService.getRatingByUserId(userId));
    }

// get all rating by hotelId
    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating> >getRatingByHotelId(@PathVariable String hotelId){
        return ResponseEntity.ok(ratingService.getRatingByHotelId(hotelId));
    }



}
