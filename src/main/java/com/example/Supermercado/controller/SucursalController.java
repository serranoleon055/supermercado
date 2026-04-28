package com.example.Supermercado.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Supermercado.dto.SucursalDTO;
import com.example.Supermercado.model.Sucursal;
import com.example.Supermercado.service.SucursalService;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    @Autowired
    private SucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<SucursalDTO>> traerSucursales() {
        return ResponseEntity.ok(sucursalService.treSucursales());
    }

    @PostMapping
    public ResponseEntity<SucursalDTO> crearSucursal(@RequestBody SucursalDTO sucursalDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sucursalService.crearSucursal(sucursalDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucursalDTO> modificarSucursal(@PathVariable Long id, @RequestBody SucursalDTO sucursalDTO) {

        Optional<Sucursal> sucursal = sucursalService.buscarSucursalId(id);
        if (!sucursal.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(sucursalService.modificarSucursal(id, sucursalDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarSucursal(@PathVariable Long id) {

        Optional<Sucursal> sucursal = sucursalService.buscarSucursalId(id);
        if (!sucursal.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        sucursalService.eliminarSucursal(id);
        return ResponseEntity.noContent().build();
    }

}
