package cordero.melchor.crudusuarios.domain.usuarios.dto;

import cordero.melchor.crudusuarios.domain.usuarios.entity.Usuario;

import java.time.LocalDateTime;

public record DatosListaUsuarios(
    String nombre,
    String login,
    LocalDateTime fechaalta,
    char status
) {
    public DatosListaUsuarios(Usuario usuario){
        this(usuario.getNombre(), usuario.getLogin(), usuario.getFechaalta(), usuario.getStatus());
    }
}
