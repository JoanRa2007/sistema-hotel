package com.hotel.habitacion.repository;

import com.hotel.habitacion.entity.Ocupacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OcupacionRepository extends JpaRepository<Ocupacion, String> {
}