package com.ecomarket.productos.repository;

import com.ecomarket.productos.model.Producto;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class ProductoRepository {

    // Lista segura para peticiones concurrentes
    private final List<Producto> listaProductos = new CopyOnWriteArrayList<>();

    public List<Producto> obtenerProductos() {
        return listaProductos;
    }

    public Optional<Producto> buscarPorId(int id) {
        return listaProductos.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    public Optional<Producto> buscarPorCodigo(String codigo) {
        return listaProductos.stream()
                .filter(p -> codigo.equalsIgnoreCase(p.getCodigo()))
                .findFirst();
    }

    public Producto guardar(Producto producto) {
        listaProductos.add(producto);
        return producto;
    }

    // Devuelve vacío si el producto no existe
    public synchronized Optional<Producto> actualizar(Producto producto) {
        Optional<Producto> existente = buscarPorId(producto.getId());
        existente.ifPresent(p -> {
            p.setCodigo(producto.getCodigo());
            p.setNombre(producto.getNombre());
            p.setMarca(producto.getMarca());
            p.setPrecio(producto.getPrecio());
            p.setCategoria(producto.getCategoria());
        });
        return existente;
    }

    // Devuelve true si se eliminó
    public boolean eliminar(int id) {
        return listaProductos.removeIf(p -> p.getId() == id);
    }
}
