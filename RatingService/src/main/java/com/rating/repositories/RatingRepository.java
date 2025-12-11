package com.rating.repositories;

import com.rating.entiites.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RatingRepository extends JpaRepository<Rating,String> {

    // custom finder methods
    public List<Rating> findByUserId(String userId);

    public List<Rating> findByHotelId(String hotelId);
}
