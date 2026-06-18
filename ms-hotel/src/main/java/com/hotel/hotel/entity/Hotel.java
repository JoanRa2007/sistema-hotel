package com.hotel.hotel.entity;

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
    private String descripcion;
    private String codCiudad;
}