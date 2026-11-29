package com.ejemplo.carritocompras.service;

import com.ejemplo.carritocompras.model.Producto;
import com.ejemplo.carritocompras.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> obtenerProductos() {
        return productoRepository.obtenerProductos();
    }

    public Optional<Producto> buscarPorId(int id) {
        return productoRepository.buscarPorId(id);
    }

    // 400 si el id no es válido, 409 si ya existe
    public synchronized Producto guardar(Producto producto) {
        if (producto.getId() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id debe ser mayor que 0");
        }
        if (productoRepository.buscarPorId(producto.getId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un producto con id " + producto.getId());
        }
        return productoRepository.guardar(producto);
    }

    public Optional<Producto> actualizar(int id, Producto producto) {
        return productoRepository.actualizar(id, producto);
    }

    public boolean eliminar(int id) {
        return productoRepository.eliminar(id);
    }
}
