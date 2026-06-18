package com.hotel.habitacion.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "ocupaciones")
@Data
public class Ocupacion {
    @Id
    private String codigoOcupacion;
    private String codigoHabitacion;
    private LocalDateTime fechaIngreso;
    private LocalDateTime fechaSalida;
    private String estado;
}