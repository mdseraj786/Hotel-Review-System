package com.hotel.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Data
@Table(name = "hotels")
@ToString
public class Hotel {
    @Id
    private String id;
    private String name;
    private String location;
    private String about;
}
