package com.gateway.user;


import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class Rating {

    private String ratingId;
    private int rating;
    private String feedback;
    private String userId;
    private String hotelId;
}
