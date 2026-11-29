package apiMarket.apiMarket.repository;

import apiMarket.apiMarket.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class UsuarioRepository {

    // Lista segura para peticiones concurrentes (el repositorio es un singleton)
    private final List<Usuario> listaUsuarios = new CopyOnWriteArrayList<>();

    public List<Usuario> obtenerUsuarios() {
        return listaUsuarios;
    }

    // Buscar usuario por su RUT (sin distinguir "k" de "K")
    public Optional<Usuario> buscarPorRut(String rut) {
        return listaUsuarios.stream()
                .filter(u -> u.getRut().equalsIgnoreCase(rut))
                .findFirst();
    }

    // Buscar usuario por su nombre
    public Optional<Usuario> buscarPorNombre(String nombre) {
        return listaUsuarios.stream()
                .filter(u -> nombre.equalsIgnoreCase(u.getNombre()))
                .findFirst();
    }

    public boolean existe(String rut) {
        return buscarPorRut(rut).isPresent();
    }

    public synchronized Usuario guardar(Usuario usuario) {
        listaUsuarios.add(usuario);
        return usuario;
    }

    // Devuelve vacío si el RUT no existe (antes sobrescribía al usuario de la posición 0)
    public synchronized Optional<Usuario> actualizar(Usuario usuario) {
        for (int i = 0; i < listaUsuarios.size(); i++) {
            if (listaUsuarios.get(i).getRut().equalsIgnoreCase(usuario.getRut())) {
                listaUsuarios.set(i, usuario);
                return Optional.of(usuario);
            }
        }
        return Optional.empty();
    }

    // Devuelve true si se eliminó algún usuario
    public boolean eliminar(String rut) {
        return listaUsuarios.removeIf(u -> u.getRut().equalsIgnoreCase(rut));
    }
}
