package com.hotel.services;

import com.hotel.entities.Hotel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface HotelService {
    // create
    Hotel save(Hotel hotel);

    // get all hotel
    List<Hotel> getAllHotels();

    // get single hotel
    Hotel getHotelById(String hotelId);

}
