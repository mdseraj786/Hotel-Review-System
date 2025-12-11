package com.rating.services;

import com.rating.entiites.Rating;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RatingService {
    // create
    Rating create(Rating rating);

    // get all by user
    List<Rating> getRatingByUserId(String userId);

    // get all by hotel
    List<Rating> getRatingByHotelId(String hotelId);

    // get all
    List<Rating> getAllRating();
}
