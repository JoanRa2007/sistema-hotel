package com.hotel.habitacion.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "hoteles")
@Data
public class Hotel {
    @Id
    private String codigoHotel;
    private String nombre;
    private String direccion;
    private String telefono;
}