package com.example.Supermercado.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Supermercado.model.Venta;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {

}
