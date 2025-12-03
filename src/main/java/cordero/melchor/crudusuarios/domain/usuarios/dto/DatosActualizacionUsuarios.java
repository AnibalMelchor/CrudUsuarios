package cordero.melchor.crudusuarios.domain.usuarios.dto;

import java.time.LocalDate;

public record DatosActualizacionUsuarios(
        String password,
        String nombre,
        Float cliente,
        String email,
        char status,
        Float intentos,
        LocalDate fecharevocado,
        LocalDate fecha_vigencia,
        Integer no_acceso,
        String apellido_paterno,
        String apellido_materno,
        Integer area
) {
}
