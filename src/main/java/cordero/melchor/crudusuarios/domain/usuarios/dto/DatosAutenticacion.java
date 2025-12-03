package cordero.melchor.crudusuarios.domain.usuarios.dto;

import jakarta.validation.constraints.NotNull;

public record DatosAutenticacion(
        @NotNull String login,
        @NotNull String password
) {
}
