package com.grandvista.roomservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.grandvista.roomservice.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByAvailableTrue();
}