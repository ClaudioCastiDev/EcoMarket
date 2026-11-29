package apiMarket.apiMarket.service;

import apiMarket.apiMarket.model.Usuario;
import apiMarket.apiMarket.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor // inyección por constructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public List<Usuario> getUsuarios() {
        return usuarioRepository.obtenerUsuarios();
    }

    public Optional<Usuario> getUsuario(String rut) {
        return usuarioRepository.buscarPorRut(rut);
    }

    public Optional<Usuario> getUsuarioPorNombre(String nombre) {
        return usuarioRepository.buscarPorNombre(nombre);
    }

    // 400 si falta el RUT, 409 si ya existe un usuario con ese RUT
    public synchronized Usuario saveUsuario(Usuario usuario) {
        if (usuario.getRut() == null || usuario.getRut().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El RUT es obligatorio");
        }
        if (usuarioRepository.existe(usuario.getRut())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un usuario con RUT " + usuario.getRut());
        }
        return usuarioRepository.guardar(usuario);
    }

    public Optional<Usuario> updateUsuario(Usuario usuario) {
        return usuarioRepository.actualizar(usuario);
    }

    public boolean deleteUsuario(String rut) {
        return usuarioRepository.eliminar(rut);
    }
}
