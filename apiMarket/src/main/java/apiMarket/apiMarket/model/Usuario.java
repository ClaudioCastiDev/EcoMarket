package apiMarket.apiMarket.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

    // El RUT chileno lleva dígito verificador (puede ser "K"), por eso es String. Ej: "12345678-K"
    // Se valida en el servicio al crear (en el PUT viene en la URL)
    private String rut;

    @Min(value = 0, message = "La edad no puede ser negativa")
    @Max(value = 120, message = "La edad no es válida")
    private int edad;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    @Email(message = "El correo no tiene un formato válido")
    private String correo;

    private String direccion;
}
