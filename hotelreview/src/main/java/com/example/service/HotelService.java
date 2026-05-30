package com.example.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class HotelService {

    @Value("${google.api.key}")
    private String apiKey;

    public String getPlaceId(String hotelName) {
        String url = "https://maps.googleapis.com/maps/api/place/autocomplete/json"
                + "?input=" + hotelName
                + "&types=lodging"
                + "&key=" + apiKey;

        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(url, String.class);
    }
}