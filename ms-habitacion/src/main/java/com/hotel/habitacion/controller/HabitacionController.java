package com.hotel.habitacion.controller;

import com.hotel.habitacion.entity.Habitacion;
import com.hotel.habitacion.entity.Categoria;
import com.hotel.habitacion.entity.Reserva;
import com.hotel.habitacion.entity.Ocupacion;
import com.hotel.habitacion.entity.Hotel;
import com.hotel.habitacion.repository.HabitacionRepository;
import com.hotel.habitacion.repository.CategoriaRepository;
import com.hotel.habitacion.repository.ReservaRepository;
import com.hotel.habitacion.repository.OcupacionRepository;
import com.hotel.habitacion.repository.HotelRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class HabitacionController {

    private final HabitacionRepository habRepo;
    private final CategoriaRepository catRepo;
    private final ReservaRepository resRepo;
    private final OcupacionRepository ocuRepo;
    private final HotelRepository hotelRepo;

    public HabitacionController(HabitacionRepository habRepo, CategoriaRepository catRepo,
                                ReservaRepository resRepo, OcupacionRepository ocuRepo,
                                HotelRepository hotelRepo) {
        this.habRepo = habRepo;
        this.catRepo = catRepo;
        this.resRepo = resRepo;
        this.ocuRepo = ocuRepo;
        this.hotelRepo = hotelRepo;
    }

    // =========================================================================
    // --- HABITACIONES ---
    // =========================================================================

    @PostMapping("/habitaciones")
    public ResponseEntity<?> crearHabitacion(@RequestBody Habitacion h) {
        return ResponseEntity.status(201).body(habRepo.save(h));
    }

    @GetMapping("/habitaciones")
    public ResponseEntity<List<Habitacion>> listarHabitaciones() {
        return ResponseEntity.ok(habRepo.findAll());
    }

    @PutMapping("/habitaciones/{id}")
    public ResponseEntity<?> actualizarHabitacion(@PathVariable String id, @RequestBody Habitacion h) {
        return habRepo.findById(id)
                .map(habitacionExistente -> {
                    habitacionExistente.setCodigoHotel(h.getCodigoHotel());
                    habitacionExistente.setNroHabitacion(h.getNroHabitacion());
                    habitacionExistente.setCodigoCategoria(h.getCodigoCategoria());
                    habitacionExistente.setCapacidadMaxima(h.getCapacidadMaxima());
                    return ResponseEntity.ok(habRepo.save(habitacionExistente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/habitaciones/{id}")
    public ResponseEntity<?> eliminarHabitacion(@PathVariable String id) {
        if (!habRepo.existsById(id)) {
            return ResponseEntity.status(404).body("La habitación con el código " + id + " no existe.");
        }
        habRepo.deleteById(id);
        return ResponseEntity.ok().body("Habitación " + id + " eliminada correctamente.");
    }

    // =========================================================================
    // --- CATEGORIAS ---
    // =========================================================================

    @PostMapping("/categorias")
    public ResponseEntity<?> crearCategoria(@RequestBody Categoria c) {
        return ResponseEntity.status(201).body(catRepo.save(c));
    }

    @GetMapping("/categorias")
    public ResponseEntity<List<Categoria>> listarCategorias() {
        return ResponseEntity.ok(catRepo.findAll());
    }

    @PutMapping("/categorias/{id}")
    public ResponseEntity<?> actualizarCategoria(@PathVariable String id, @RequestBody Categoria c) {
        if (!catRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(catRepo.save(c));
    }

    @DeleteMapping("/categorias/{id}")
    public ResponseEntity<?> eliminarCategoria(@PathVariable String id) {
        if (!catRepo.existsById(id)) {
            return ResponseEntity.status(404).body("La categoría con el código " + id + " no existe.");
        }
        catRepo.deleteById(id);
        return ResponseEntity.ok().body("Categoría " + id + " eliminada correctamente.");
    }

    // =========================================================================
    // --- RESERVAS ---
    // =========================================================================

    @PostMapping("/reservas")
    public ResponseEntity<?> crearReserva(@RequestBody Reserva r) {
        return ResponseEntity.status(201).body(resRepo.save(r));
    }

    @GetMapping("/reservas")
    public ResponseEntity<List<Reserva>> listarReservas() {
        return ResponseEntity.ok(resRepo.findAll());
    }

    @PutMapping("/reservas/{id}")
    public ResponseEntity<?> actualizarReserva(@PathVariable String id, @RequestBody Reserva r) {
        if (!resRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resRepo.save(r));
    }

    @DeleteMapping("/reservas/{id}")
    public ResponseEntity<?> eliminarReserva(@PathVariable String id) {
        if (!resRepo.existsById(id)) {
            return ResponseEntity.status(404).body("La reserva con el código " + id + " no existe.");
        }
        resRepo.deleteById(id);
        return ResponseEntity.ok().body("Reserva " + id + " eliminada correctamente.");
    }

    // =========================================================================
    // --- OCUPACIONES ---
    // =========================================================================

    @PostMapping("/ocupaciones")
    public ResponseEntity<?> crearOcupacion(@RequestBody Ocupacion o) {
        return ResponseEntity.status(201).body(ocuRepo.save(o));
    }

    @GetMapping("/ocupaciones")
    public ResponseEntity<List<Ocupacion>> listarOcupaciones() {
        return ResponseEntity.ok(ocuRepo.findAll());
    }

    @PutMapping("/ocupaciones/{id}")
    public ResponseEntity<?> actualizarOcupacion(@PathVariable String id, @RequestBody Ocupacion o) {
        if (!ocuRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(ocuRepo.save(o));
    }

    @DeleteMapping("/ocupaciones/{id}")
    public ResponseEntity<?> eliminarOcupacion(@PathVariable String id) {
        if (!ocuRepo.existsById(id)) {
            return ResponseEntity.status(404).body("La ocupación con el código " + id + " no existe.");
        }
        ocuRepo.deleteById(id);
        return ResponseEntity.ok().body("Ocupación " + id + " eliminada correctamente.");
    }

    // =========================================================================
    // --- HOTELES ---
    // =========================================================================

    @PostMapping("/hoteles")
    public ResponseEntity<?> crearHotel(@RequestBody Hotel hotel) {
        return ResponseEntity.status(201).body(hotelRepo.save(hotel));
    }

    @GetMapping("/hoteles")
    public ResponseEntity<List<Hotel>> listarHoteles() {
        return ResponseEntity.ok(hotelRepo.findAll());
    }

    @PutMapping("/hoteles/{id}")
    public ResponseEntity<?> actualizarHotel(@PathVariable String id, @RequestBody Hotel hotel) {
        if (!hotelRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(hotelRepo.save(hotel));
    }

    @DeleteMapping("/hoteles/{id}")
    public ResponseEntity<?> eliminarHotel(@PathVariable String id) {
        if (!hotelRepo.existsById(id)) {
            return ResponseEntity.status(404).body("El hotel con el código " + id + " no existe.");
        }
        hotelRepo.deleteById(id);
        return ResponseEntity.ok().body("Hotel " + id + " eliminado correctamente.");
    }
}