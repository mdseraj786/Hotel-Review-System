package com.user;

import com.user.entities.Rating;
import com.user.external.services.RatingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

@SpringBootTest
class UserServiceApplicationTests {
	@Autowired
	private RatingService ratingService;

	@Test
	void contextLoads() {
	}

//	@Test
//	void createRating(){
//		Rating rating = Rating.builder().rating(4).userId("user").hotelId("hotel").feedback("this is created by feign client").build();
//		ResponseEntity<Rating> savedRating = ratingService.createRating(rating);
//
//		System.out.println("new rating created !!");
//	}

}
