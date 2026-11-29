package com.ecomarket.productos.service;

import com.ecomarket.productos.model.Producto;
import com.ecomarket.productos.repository.ProductoRepository;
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

    public List<Producto> getProductos() {
        return productoRepository.obtenerProductos();
    }

    public Optional<Producto> getProductoId(int id) {
        return productoRepository.buscarPorId(id);
    }

    public Optional<Producto> getProductoCodigo(String codigo) {
        return productoRepository.buscarPorCodigo(codigo);
    }

    // 400 si el id no es válido, 409 si ya existe un producto con el mismo id o código
    public synchronized Producto saveProducto(Producto producto) {
        if (producto.getId() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El id debe ser mayor que 0");
        }
        if (productoRepository.buscarPorId(producto.getId()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un producto con id " + producto.getId());
        }
        if (productoRepository.buscarPorCodigo(producto.getCodigo()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un producto con código " + producto.getCodigo());
        }
        return productoRepository.guardar(producto);
    }

    // Vacío si el producto no existe; 409 si el nuevo código ya lo usa otro producto
    public synchronized Optional<Producto> updateProducto(Producto producto) {
        Optional<Producto> mismoCodigo = productoRepository.buscarPorCodigo(producto.getCodigo());
        if (mismoCodigo.isPresent() && mismoCodigo.get().getId() != producto.getId()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El código " + producto.getCodigo() + " ya lo usa otro producto");
        }
        return productoRepository.actualizar(producto);
    }

    public boolean deleteProducto(int id) {
        return productoRepository.eliminar(id);
    }
}
