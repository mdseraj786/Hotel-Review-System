package com.rating.entiites;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Hotel_Rating")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Rating {
    @Id
    private String ratingId;
    private int rating;
    private String feedback;
    private String userId;
    private String hotelId;
}
