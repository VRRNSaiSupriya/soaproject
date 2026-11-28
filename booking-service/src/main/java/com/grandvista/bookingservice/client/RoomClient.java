package com.grandvista.bookingservice.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.grandvista.bookingservice.dto.RoomResponse;

@FeignClient(name = "room-service")
public interface RoomClient {

    @GetMapping("/rooms/{id}")
    RoomResponse getRoomById(@PathVariable Long id);

    @GetMapping("/rooms/available")
    List<RoomResponse> getAvailableRooms();
}