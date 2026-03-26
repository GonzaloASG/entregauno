package com.casouno.casounoentrega.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.casouno.casounoentrega.model.Producto;
import com.casouno.casounoentrega.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository repository;

    public List<Producto> listarProductos() {
        return repository.obtenerProductos();
    }

    public Producto agregarProducto(Producto producto) {
        repository.guardarProducto(producto);
        return producto;
    }

    public boolean eliminarProducto(int id) {
        return repository.eliminarProducto(id);
    }
}