package com.ejemplo.carritocompras.controller;

import com.ejemplo.carritocompras.model.ItemCarrito;
import com.ejemplo.carritocompras.service.CarritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/carrito")
@RequiredArgsConstructor
public class CarritoController {

    private final CarritoService carritoService;

    @GetMapping
    public List<ItemCarrito> obtenerCarrito() {
        return carritoService.obtenerCarrito();
    }

    // POST /api/v1/carrito/agregar?idProducto=1&cantidad=2
    // 200 con el carrito; 400 cantidad inválida; 404 producto no existe; 409 sin stock
    @PostMapping("/agregar")
    public List<ItemCarrito> agregarProducto(@RequestParam int idProducto, @RequestParam int cantidad) {
        return carritoService.agregarProducto(idProducto, cantidad);
    }

    // DELETE /api/v1/carrito/1 -> quita ese producto del carrito
    @DeleteMapping("/{idProducto}")
    public List<ItemCarrito> quitarProducto(@PathVariable int idProducto) {
        return carritoService.quitarProducto(idProducto);
    }

    @GetMapping("/total")
    public Map<String, Integer> obtenerTotal() {
        return Map.of("total", carritoService.calcularTotal());
    }

    @DeleteMapping("/vaciar")
    public ResponseEntity<Void> vaciarCarrito() {
        carritoService.vaciarCarrito();
        return ResponseEntity.noContent().build();
    }
}
