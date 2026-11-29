package apiMarket.apiMarket.controller;

import apiMarket.apiMarket.model.Usuario;
import apiMarket.apiMarket.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioService.getUsuarios();
    }

    // 200 si existe, 404 si no
    @GetMapping("/{rut}")
    public ResponseEntity<Usuario> buscarUsuario(@PathVariable String rut) {
        return ResponseEntity.of(usuarioService.getUsuario(rut));
    }

    // GET /api/v1/usuarios/nombre/Juan
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<Usuario> buscarPorNombre(@PathVariable String nombre) {
        return ResponseEntity.of(usuarioService.getUsuarioPorNombre(nombre));
    }

    // 201 si se creó, 409 si el RUT ya existe, 400 si los datos no son válidos
    @PostMapping
    public ResponseEntity<Usuario> agregarUsuario(@Valid @RequestBody Usuario usuario) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.saveUsuario(usuario));
    }

    // El RUT se toma de la URL (antes se ignoraba y se usaba el del body)
    @PutMapping("/{rut}")
    public ResponseEntity<Usuario> actualizarUsuario(@PathVariable String rut,
                                                     @Valid @RequestBody Usuario usuario) {
        usuario.setRut(rut);
        return ResponseEntity.of(usuarioService.updateUsuario(usuario));
    }

    // 204 si se eliminó, 404 si no existía
    @DeleteMapping("/{rut}")
    public ResponseEntity<Void> eliminarUsuario(@PathVariable String rut) {
        return usuarioService.deleteUsuario(rut)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
