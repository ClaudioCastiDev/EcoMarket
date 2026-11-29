package com.ejemplo.carritocompras.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {

    // El id se valida en el servicio al crear (en el PUT viene en la URL)
    private int id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String descripcion;

    // Precio en pesos chilenos: int evita errores de redondeo de double
    @PositiveOrZero(message = "El precio no puede ser negativo")
    private int precio;

    // Stock disponible
    @PositiveOrZero(message = "El stock no puede ser negativo")
    private int cantidad;
}
