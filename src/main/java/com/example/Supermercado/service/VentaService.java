package com.example.Supermercado.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Supermercado.dto.DetalleVentaDTO;
import com.example.Supermercado.dto.VentaDTO;
import com.example.Supermercado.model.DetalleVenta;
import com.example.Supermercado.model.Producto;
import com.example.Supermercado.model.Sucursal;
import com.example.Supermercado.model.Venta;
import com.example.Supermercado.repository.ProductoRepository;
import com.example.Supermercado.repository.SucursalRepository;
import com.example.Supermercado.repository.VentaRepository;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;
    @Autowired
    private SucursalRepository sucursalRepository;
    @Autowired
    private ProductoRepository productoRepository;

    public List<VentaDTO> traerVentas() {

        List<Venta> listaVentas = ventaRepository.findAll();
        List<DetalleVentaDTO> detalle;
        List<VentaDTO> listaVentaDTO = new ArrayList<>();
        VentaDTO ventaDTO;

        for (Venta venta : listaVentas) {
            detalle = new ArrayList<>();
            for (DetalleVenta det : venta.getDetalle()) {
                DetalleVentaDTO detalleDTO = new DetalleVentaDTO();
                detalleDTO.setProductoId(det.getProducto().getId());
                detalleDTO.setCantidad(det.getCantidad());
                detalleDTO.setPrecio(det.getPrecio());
                detalleDTO.setSubtotal(det.getPrecio() * det.getCantidad());
                detalle.add(detalleDTO);
            }

            ventaDTO = new VentaDTO();
            ventaDTO.setId(venta.getId());
            ventaDTO.setFecha(venta.getFecha());
            ventaDTO.setEstado(venta.getEstado());
            ventaDTO.setIdSucursal(venta.getSucursal().getId());
            ventaDTO.setDetalle(detalle);

            Double total = 0.0;
            for (DetalleVentaDTO detaDTO : detalle) {
                total = total + detaDTO.getSubtotal();
            }

            ventaDTO.setTotal(total);
            listaVentaDTO.add(ventaDTO);
        }

        return listaVentaDTO;
    }

    public VentaDTO crearVenta(VentaDTO ventaDTO) {

        Optional<Sucursal> sucursal = sucursalRepository.findById(ventaDTO.getIdSucursal());

        if (!sucursal.isPresent()) {
            throw new RuntimeException("Sucursal no encontrada");
        }

        Venta venta = new Venta();

        venta.setFecha(ventaDTO.getFecha());
        venta.setEstado(ventaDTO.getEstado());
        venta.setSucursal(sucursal.get());
        venta.setTotal(ventaDTO.getTotal());

        List<DetalleVenta> detalle = new ArrayList<>();

        for (DetalleVentaDTO detaDTO : ventaDTO.getDetalle()) {
            Optional<Producto> producto = productoRepository.findById(detaDTO.getProductoId());

            if (!producto.isPresent()) {
                throw new RuntimeException("Produto no encontrado");
            }

            DetalleVenta detalleVenta = new DetalleVenta();
            detalleVenta.setProducto(producto.get());
            detalleVenta.setPrecio(detaDTO.getPrecio());
            detalleVenta.setCantidad(detaDTO.getCantidad());
            detalleVenta.setVenta(venta);

            detalle.add(detalleVenta);
        }

        venta.setDetalle(detalle);

        ventaRepository.save(venta);

        return ventaDTO;
    }

    public VentaDTO modificarVenta(Long id, VentaDTO ventaDTO) {

        Optional<Venta> venta = ventaRepository.findById(id);
        if (!venta.isPresent()) {
            throw new RuntimeException("Venta no encontrada");
        }

        Optional<Sucursal> sucursal = sucursalRepository.findById(ventaDTO.getIdSucursal());

        if (!sucursal.isPresent()) {
            throw new RuntimeException("Sucursal no encontrada");
        }

        venta.get().setFecha(ventaDTO.getFecha());
        venta.get().setEstado(ventaDTO.getEstado());
        venta.get().setSucursal(sucursal.get());
        venta.get().setTotal(ventaDTO.getTotal());

        List<DetalleVenta> detalle = new ArrayList<>();

        for (DetalleVentaDTO detaDTO : ventaDTO.getDetalle()) {
            Optional<Producto> producto = productoRepository.findById(detaDTO.getProductoId());

            if (!producto.isPresent()) {
                throw new RuntimeException("Produto no encontrado");
            }

            DetalleVenta detalleVenta = new DetalleVenta();
            detalleVenta.setProducto(producto.get());
            detalleVenta.setPrecio(detaDTO.getPrecio());
            detalleVenta.setCantidad(detaDTO.getCantidad());
            detalleVenta.setVenta(venta.get());

            detalle.add(detalleVenta);
        }

        venta.get().setDetalle(detalle);

        ventaRepository.save(venta.get());

        return ventaDTO;
    }

    public void eliminarVenta(Long id) {
        Optional<Venta> venta = ventaRepository.findById(id);

        if (!venta.isPresent()) {
            throw new RuntimeException("No se encontro la venta");
        }

        ventaRepository.delete(venta.get());
    }

    public Optional<Venta> buscarVentaId(Long id) {
        return ventaRepository.findById(id);
    }

}
