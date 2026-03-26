package com.casouno.casounoentrega.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.casouno.casounoentrega.model.Producto;

import jakarta.annotation.PostConstruct;
import lombok.Getter;

@Repository
@Getter
public class ProductoRepository {

    private final List<Producto> productos = new ArrayList<>();

    @PostConstruct
    public void init() {
        productos.add(new Producto(1, "Libro Java", 15000, "Programación"));
        productos.add(new Producto(2, "Libro Python", 12000, "Programación"));
        productos.add(new Producto(3, "Cuaderno", 3000, "Oficina"));
        productos.add(new Producto(4, "Lápiz", 500, "Oficina"));
    }

    public List<Producto> obtenerProductos() {
        return productos;
    }

    public void guardarProducto(Producto producto) {
        productos.add(producto);
    }

    public Producto buscarPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminarProducto(int id) {
        Producto producto = buscarPorId(id);
        if (producto != null) {
            productos.remove(producto);
            return true;
        }
        return false;
    }
}