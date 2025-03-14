package com.svk.AirBnb.AirBnb.Service.Interfaces;

import com.svk.AirBnb.AirBnb.Entities.RoomEntity;

public interface InventoryService {
    void initializeRoomForAYear(RoomEntity room);

    void deleteFutureInventories(RoomEntity room);
}
