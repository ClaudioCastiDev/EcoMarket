package com.ejemplo.carritocompras.repository;

import com.ejemplo.carritocompras.model.ItemCarrito;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class CarritoRepository {

    private final List<ItemCarrito> carrito = new CopyOnWriteArrayList<>();

    public List<ItemCarrito> obtenerCarrito() {
        return carrito;
    }

    public Optional<ItemCarrito> buscarItem(int idProducto) {
        return carrito.stream()
                .filter(item -> item.getIdProducto() == idProducto)
                .findFirst();
    }

    public void agregarItem(ItemCarrito item) {
        carrito.add(item);
    }

    public void eliminarItem(ItemCarrito item) {
        carrito.remove(item);
    }

    public int calcularTotal() {
        return carrito.stream().mapToInt(ItemCarrito::getSubtotal).sum();
    }

    // Vacía el carrito y devuelve los ítems que tenía
    public List<ItemCarrito> vaciarCarrito() {
        List<ItemCarrito> items = new ArrayList<>(carrito);
        carrito.clear();
        return items;
    }
}
