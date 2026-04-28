package com.example.Supermercado.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Supermercado.dto.ProductoDTO;
import com.example.Supermercado.model.Producto;
import com.example.Supermercado.repository.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // GET
    public List<ProductoDTO> traerProductos() {

        List<Producto> listaProductos = productoRepository.findAll();
        List<ProductoDTO> listaProductoDTO = new ArrayList<>();
        ProductoDTO prodDTO;

        for (Producto prod : listaProductos) {
            prodDTO = new ProductoDTO();
            prodDTO.setId(prod.getId());
            prodDTO.setNombre(prod.getNombre());
            prodDTO.setCategoria(prod.getCategoria());
            prodDTO.setPrecio(prod.getPrecio());
            prodDTO.setCantidad(prod.getCantidad());
            listaProductoDTO.add(prodDTO);
        }

        return listaProductoDTO;
    }

    // POST
    public ProductoDTO crearProducto(ProductoDTO productoDTO) {

        Producto producto = new Producto();
        producto.setNombre(productoDTO.getNombre());
        producto.setCategoria(productoDTO.getCategoria());
        producto.setPrecio(productoDTO.getPrecio());
        producto.setCantidad(productoDTO.getCantidad());

        productoRepository.save(producto);

        return productoDTO;
    }

    // PUT
    public ProductoDTO modificarProducto(Long id, ProductoDTO productoDTO) {

        Optional<Producto> producto = productoRepository.findById(id);
        if (producto.isPresent()) {

            producto.get().setNombre(productoDTO.getNombre());
            producto.get().setCategoria(productoDTO.getCategoria());
            producto.get().setPrecio(productoDTO.getPrecio());
            producto.get().setCantidad(productoDTO.getCantidad());

            productoRepository.save(producto.get());
            return productoDTO;
        }

        return null;
    }

    // DELETE
    public void eliminarProducto(Long id) {
        Optional<Producto> producto = productoRepository.findById(id);
        if (producto.isPresent()) {
            productoRepository.delete(producto.get());
        }
    }

    public Optional<Producto> buscarProductoId(Long id) {
        return productoRepository.findById(id);
    }

}
