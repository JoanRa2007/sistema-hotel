package com.hotel.habitacion.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "reservas")
@Data
public class Reserva {
    @Id
    private String codigoReserva;
    private String codigoHabitacion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estado;
}