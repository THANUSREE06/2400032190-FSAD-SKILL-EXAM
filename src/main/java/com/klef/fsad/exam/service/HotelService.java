package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;

import java.util.Optional;

@Service
public class HotelService {

    @Autowired
    private HotelRepository hotelRepository;

    public Hotel addHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public Hotel updateHotel(int id, Hotel hotel) {

        Optional<Hotel> h = hotelRepository.findById(id);

        if(h.isPresent()) {

            Hotel existing = h.get();

            existing.setName(hotel.getName());
            existing.setDate(hotel.getDate());
            existing.setStatus(hotel.getStatus());
            existing.setLocation(hotel.getLocation());
            existing.setRating(hotel.getRating());

            return hotelRepository.save(existing);
        }

        return null;
    }
}