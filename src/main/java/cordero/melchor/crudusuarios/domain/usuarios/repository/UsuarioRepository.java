package cordero.melchor.crudusuarios.domain.usuarios.repository;

import cordero.melchor.crudusuarios.domain.usuarios.dto.DatosListaUsuarios;
import cordero.melchor.crudusuarios.domain.usuarios.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, String> {
    Boolean existsByLogin(String login);

    Optional<Usuario> findByLogin(String login);

    Optional<Usuario> findByEmail(String email);

    List<Usuario> findByStatus(Character status);

    List<DatosListaUsuarios> findByNombreOrFechaaltaOrFechabaja(String nombre, LocalDateTime fechaalta, LocalDate fechabaja);
}
