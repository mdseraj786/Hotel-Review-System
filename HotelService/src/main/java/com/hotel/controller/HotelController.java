package com.hotel.controller;

import com.hotel.entities.Hotel;
import com.hotel.services.HotelService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
@AllArgsConstructor
public class HotelController {

    private HotelService hotelService;

    // create
    @PostMapping
    public ResponseEntity<Hotel> saveHotel(@RequestBody Hotel hotel){
        Hotel saveHotel = hotelService.save(hotel);
        System.out.println(saveHotel);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveHotel);
    }

     // get all hotel
    @GetMapping
    public ResponseEntity<List<Hotel>> getAllHotels(){
        List<Hotel> allHotels = hotelService.getAllHotels();
        System.out.println(allHotels);
        return ResponseEntity.ok(allHotels);
    }
    // get hotel by hotel id
    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getHotelById(@PathVariable String hotelId){
        Hotel hotelById = hotelService.getHotelById(hotelId);
        System.out.println(hotelById);
        return ResponseEntity.ok(hotelById);
    }


}
