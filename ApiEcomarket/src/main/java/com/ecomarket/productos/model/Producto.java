package com.ecomarket.productos.model;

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

    @NotBlank(message = "El código es obligatorio")
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    private String marca;

    @PositiveOrZero(message = "El precio no puede ser negativo")
    private int precio;

    private String categoria;
}
