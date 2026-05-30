package com.example.hotelreview.controller;

import com.example.hotelreview.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    HotelService hotelService;

    @GetMapping("/getPlaceId")
    public String getPlaceId(@RequestParam String hotelName) {
        return hotelService.getPlaceId(hotelName);
    }
}