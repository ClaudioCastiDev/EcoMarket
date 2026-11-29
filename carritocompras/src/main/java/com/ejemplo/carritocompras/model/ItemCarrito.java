package com.ejemplo.carritocompras.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Guarda una copia de los datos del producto al momento de agregarlo,
 * para que el carrito no cambie si después se modifica o elimina el producto.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemCarrito {
    private int idProducto;
    private String nombre;
    private int precioUnitario;
    private int cantidad;

    // Jackson lo incluye en el JSON como "subtotal"
    public int getSubtotal() {
        return precioUnitario * cantidad;
    }
}
