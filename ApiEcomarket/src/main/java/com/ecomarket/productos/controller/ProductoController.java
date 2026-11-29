package com.ecomarket.productos.controller;

import com.ecomarket.productos.model.Producto;
import com.ecomarket.productos.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public List<Producto> getProductos() {
        return productoService.getProductos();
    }

    // 200 si existe, 404 si no
    @GetMapping("/{id}")
    public ResponseEntity<Producto> getProductoId(@PathVariable int id) {
        return ResponseEntity.of(productoService.getProductoId(id));
    }

    // GET /api/v1/productos/codigo/ABC123
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<Producto> getProductoCodigo(@PathVariable String codigo) {
        return ResponseEntity.of(productoService.getProductoCodigo(codigo));
    }

    // 201 si se creó; 400 datos inválidos; 409 id o código duplicado
    @PostMapping
    public ResponseEntity<Producto> saveProducto(@Valid @RequestBody Producto producto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.saveProducto(producto));
    }

    // 200 si se actualizó, 404 si no existe
    @PutMapping("/{id}")
    public ResponseEntity<Producto> updateProducto(@PathVariable int id, @Valid @RequestBody Producto producto) {
        producto.setId(id);
        return ResponseEntity.of(productoService.updateProducto(producto));
    }

    // 204 si se eliminó, 404 si no existía
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProducto(@PathVariable int id) {
        return productoService.deleteProducto(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
