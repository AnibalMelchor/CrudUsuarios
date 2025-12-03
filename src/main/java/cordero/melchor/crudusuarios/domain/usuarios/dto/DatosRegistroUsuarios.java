package cordero.melchor.crudusuarios.domain.usuarios.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record DatosRegistroUsuarios(
        @NotNull String login,
        @NotNull String password,
        @NotNull String nombre,
        @NotNull float cliente,
        @Email String email,
        LocalDate fecharevocado,
        LocalDate fecha_vigencia,
        String apellido_paterno,
        String apellido_materno,
        Integer area
) {
}
