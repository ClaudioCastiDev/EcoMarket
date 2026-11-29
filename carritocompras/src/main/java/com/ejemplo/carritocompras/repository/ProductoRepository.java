package com.ejemplo.carritocompras.repository;

import com.ejemplo.carritocompras.model.Producto;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class ProductoRepository {

    private final List<Producto> listaProductos = new CopyOnWriteArrayList<>();

    public List<Producto> obtenerProductos() {
        return listaProductos;
    }

    public Optional<Producto> buscarPorId(int id) {
        return listaProductos.stream().filter(p -> p.getId() == id).findFirst();
    }

    public Producto guardar(Producto producto) {
        listaProductos.add(producto);
        return producto;
    }

    public synchronized Optional<Producto> actualizar(int id, Producto productoActualizado) {
        Optional<Producto> existente = buscarPorId(id);
        existente.ifPresent(p -> {
            p.setNombre(productoActualizado.getNombre());
            p.setDescripcion(productoActualizado.getDescripcion());
            p.setPrecio(productoActualizado.getPrecio());
            p.setCantidad(productoActualizado.getCantidad());
        });
        return existente;
    }

    public boolean eliminar(int id) {
        return listaProductos.removeIf(p -> p.getId() == id);
    }
}
