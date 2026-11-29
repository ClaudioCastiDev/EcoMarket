package com.ejemplo.carritocompras.service;

import com.ejemplo.carritocompras.model.ItemCarrito;
import com.ejemplo.carritocompras.model.Producto;
import com.ejemplo.carritocompras.repository.CarritoRepository;
import com.ejemplo.carritocompras.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

/**
 * El stock del producto se descuenta al agregarlo al carrito
 * y se devuelve al quitarlo o al vaciar el carrito.
 * Los métodos que cambian stock y carrito son synchronized para que
 * dos peticiones simultáneas no vendan el mismo stock.
 */
@Service
@RequiredArgsConstructor
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;

    public List<ItemCarrito> obtenerCarrito() {
        return carritoRepository.obtenerCarrito();
    }

    public synchronized List<ItemCarrito> agregarProducto(int idProducto, int cantidad) {
        if (cantidad <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad debe ser mayor que 0");
        }
        Producto producto = productoRepository.buscarPorId(idProducto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));

        if (producto.getCantidad() < cantidad) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Stock insuficiente: quedan " + producto.getCantidad() + " unidades");
        }
        producto.setCantidad(producto.getCantidad() - cantidad);

        Optional<ItemCarrito> existente = carritoRepository.buscarItem(idProducto);
        if (existente.isPresent()) {
            ItemCarrito item = existente.get();
            item.setCantidad(item.getCantidad() + cantidad);
        } else {
            carritoRepository.agregarItem(
                    new ItemCarrito(producto.getId(), producto.getNombre(), producto.getPrecio(), cantidad));
        }
        return carritoRepository.obtenerCarrito();
    }

    // Quita un producto del carrito y devuelve su stock
    public synchronized List<ItemCarrito> quitarProducto(int idProducto) {
        ItemCarrito item = carritoRepository.buscarItem(idProducto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "El producto no está en el carrito"));
        carritoRepository.eliminarItem(item);
        devolverStock(item);
        return carritoRepository.obtenerCarrito();
    }

    public int calcularTotal() {
        return carritoRepository.calcularTotal();
    }

    public synchronized void vaciarCarrito() {
        carritoRepository.vaciarCarrito().forEach(this::devolverStock);
    }

    // Si el producto ya fue eliminado del catálogo, no hay stock que devolver
    private void devolverStock(ItemCarrito item) {
        productoRepository.buscarPorId(item.getIdProducto())
                .ifPresent(p -> p.setCantidad(p.getCantidad() + item.getCantidad()));
    }
}
