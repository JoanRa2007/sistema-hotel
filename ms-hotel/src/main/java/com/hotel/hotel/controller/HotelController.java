package com.hotel.hotel.controller;

import com.hotel.hotel.entity.Hotel;
import com.hotel.hotel.repository.HotelRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/hoteles")
public class HotelController {

    private final HotelRepository repository;

    public HotelController(HotelRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(repository.findAll());
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Hotel hotel) {
        Hotel guardado = repository.save(hotel);
        return ResponseEntity.status(201).body(Map.of("mensaje", "Hotel guardado en base de datos", "data", guardado));
    }
}