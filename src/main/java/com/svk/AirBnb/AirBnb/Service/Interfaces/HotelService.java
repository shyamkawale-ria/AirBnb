package com.svk.AirBnb.AirBnb.Service.Interfaces;

import com.svk.AirBnb.AirBnb.Dto.HotelDTO;

public interface HotelService {
    HotelDTO createNewHotel(HotelDTO hotelDto);
    HotelDTO getHotelById(Long id);
    HotelDTO updateHotelById(Long id, HotelDTO hotelDto);
    void deleteHotelById(Long id);
    void activateHotel(Long hotelId);
}
