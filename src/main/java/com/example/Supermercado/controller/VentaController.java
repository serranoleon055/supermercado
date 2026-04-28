package com.example.Supermercado.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Supermercado.dto.VentaDTO;
import com.example.Supermercado.model.Venta;
import com.example.Supermercado.service.VentaService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaDTO>> traerVentas() {
        return ResponseEntity.ok(ventaService.traerVentas());
    }

    @PostMapping
    public ResponseEntity<VentaDTO> crearVenta(@RequestBody VentaDTO ventaDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.crearVenta(ventaDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VentaDTO> modificarVenta(@PathVariable Long id, @RequestBody VentaDTO ventaDTO) {

        Optional<Venta> venta = ventaService.buscarVentaId(id);
        if (!venta.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(ventaService.modificarVenta(id, ventaDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarVenta(@PathVariable Long id) {

        Optional<Venta> venta = ventaService.buscarVentaId(id);
        if (!venta.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();
    }
}
