package cordero.melchor.crudusuarios.domain.usuarios.service;

import cordero.melchor.crudusuarios.domain.usuarios.dto.DatosAutenticacion;
import cordero.melchor.crudusuarios.domain.usuarios.entity.Usuario;
import cordero.melchor.crudusuarios.domain.usuarios.repository.UsuarioRepository;
import cordero.melchor.crudusuarios.infra.Encriptacion.EncriptacionSha;
import cordero.melchor.crudusuarios.infra.Exceptions.RecursoNoEncontradoException;
import cordero.melchor.crudusuarios.infra.Exceptions.ValidacionException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AutenticacionService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EncriptacionSha encriptacionSha;

    @Transactional(noRollbackFor = {RecursoNoEncontradoException.class})
    public void autenticacion(@Valid DatosAutenticacion datos) throws NoSuchAlgorithmException {
        Optional<Usuario> usuarioExistente = usuarioRepository.findByLogin(datos.login());

        if(!usuarioExistente.isPresent()){
            throw new RecursoNoEncontradoException("Login y/o Password incorrecto");
        }
        Usuario usuario = usuarioExistente.get();
        if(usuario.getNo_acceso()  == 1  ||  usuario.getFecha_vigencia().isBefore(LocalDate.now())){
            throw new ValidacionException("Su cuenta se encuentra bloqueada, inactiva o ha caducado.");
        }
        var password = encriptacionSha.encriptacion(datos.password());
        if(usuario.getPassword().equals(password)){
            usuario.setIntentos(0.0f);
            usuarioRepository.save(usuario);
        } else {
            float nuevosIntentos = usuario.getIntentos() + 1.0f;
            if(nuevosIntentos >= 3) {
                usuario.setNo_acceso(1);
                usuario.setStatus('R');
                usuario.setFecharevocado(LocalDate.now());
                usuarioRepository.save(usuario);
            }else {
                System.out.println(nuevosIntentos);
                usuario.setIntentos(nuevosIntentos);
                usuarioRepository.save(usuario);
            }
            throw new RecursoNoEncontradoException("Login y/o Password incorrecto");
        }
    }
}
