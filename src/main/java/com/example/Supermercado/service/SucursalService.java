package com.example.Supermercado.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Supermercado.dto.SucursalDTO;
import com.example.Supermercado.model.Sucursal;
import com.example.Supermercado.repository.SucursalRepository;

@Service
public class SucursalService {

    @Autowired
    private SucursalRepository sucursalRepository;

    // GET
    public List<SucursalDTO> treSucursales() {

        List<Sucursal> listaSucursales = sucursalRepository.findAll();
        List<SucursalDTO> listaSucursalesDTO = new ArrayList<>();
        SucursalDTO sucursalDTO;

        for (Sucursal sucu : listaSucursales) {
            sucursalDTO = new SucursalDTO();
            sucursalDTO.setId(sucu.getId());
            sucursalDTO.setNombre(sucu.getNombre());
            sucursalDTO.setDireccion(sucu.getDireccion());
            listaSucursalesDTO.add(sucursalDTO);
        }

        return listaSucursalesDTO;
    }

    // POST
    public SucursalDTO crearSucursal(SucursalDTO sucursalDTO) {

        Sucursal sucursal = new Sucursal();
        sucursal.setId(sucursalDTO.getId());
        sucursal.setNombre(sucursalDTO.getNombre());
        sucursal.setDireccion(sucursalDTO.getDireccion());

        sucursalRepository.save(sucursal);
        return sucursalDTO;
    }

    // PUT
    public SucursalDTO modificarSucursal(Long id, SucursalDTO sucursalDTO) {

        Optional<Sucursal> sucursal = sucursalRepository.findById(id);
        if (sucursal.isPresent()) {

            sucursal.get().setNombre(sucursalDTO.getNombre());
            sucursal.get().setDireccion(sucursalDTO.getDireccion());
            ;

            sucursalRepository.save(sucursal.get());
            return sucursalDTO;
        }

        return null;
    }

    // DELETE
    public void eliminarSucursal(Long id) {
        Optional<Sucursal> sucursal = sucursalRepository.findById(id);
        if (sucursal.isPresent()) {
            sucursalRepository.delete(sucursal.get());
        }
    }

    public Optional<Sucursal> buscarSucursalId(Long id) {
        return sucursalRepository.findById(id);
    }

}
