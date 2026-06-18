package com.hotel.habitacion.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "habitaciones")
@Data
public class Habitacion {
    @Id
    private String codigoHabitacion;
    private String codigoHotel;
    private String nroHabitacion;
    private String codigoCategoria;
    private Integer capacidadMaxima;
}