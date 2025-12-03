package cordero.melchor.crudusuarios.domain.usuarios.service;

import cordero.melchor.crudusuarios.domain.usuarios.dto.*;
import cordero.melchor.crudusuarios.domain.usuarios.entity.Usuario;
import cordero.melchor.crudusuarios.domain.usuarios.repository.UsuarioRepository;
import cordero.melchor.crudusuarios.infra.Encriptacion.EncriptacionSha;
import cordero.melchor.crudusuarios.infra.Exceptions.RecursoNoEncontradoException;
import cordero.melchor.crudusuarios.infra.Exceptions.ValidacionException;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private EncriptacionSha encriptacionSha;



    @Transactional
    public void guardar(DatosRegistroUsuarios datos) throws NoSuchAlgorithmException {
        var usuario  = new Usuario(datos);
        var usuarioExistente = usuarioRepository.existsByLogin(datos.login());
        if(usuarioExistente) {
            throw new ValidacionException("Ya existe un usuario registrado con ese login");
        };
        usuario.setPassword(encriptacionSha.encriptacion(usuario.getPassword()));
        usuarioRepository.save(usuario);
    }

    public Usuario obtenerUsuario(String login) {
        Usuario usuario = (Usuario) usuarioRepository.findByLogin(login).get();
        return usuario;
    }

    @Transactional
    public void actualizarUsuario(DatosActualizacionUsuarios datos, String login) throws NoSuchAlgorithmException {
        Usuario usuario = usuarioRepository.findByLogin(login)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));
        var usuarioExistente = usuarioRepository.findByEmail(datos.email());
        if (usuarioExistente.isPresent() && !usuarioExistente.get().getLogin().equals(login)) {
            throw new ValidacionException("Ya existe un usuario con ese correo electrónico");
        }
        usuario.actualizarInformacion(datos);
        usuario.setPassword(encriptacionSha.encriptacion(usuario.getPassword()));
        usuarioRepository.save(usuario);
    }

    @Transactional
    public void desactivarUsuario(String login) {
        Usuario usuario = usuarioRepository.findByLogin(login)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado"));
        usuario.desactivar();
    }
    @Transactional
    public List<DatosListaUsuarios> listarUsuarios(DatosListar datos) {
        return usuarioRepository.findByStatus(datos.status()).stream()
                    .map(DatosListaUsuarios::new)
                    .collect(Collectors.toList());

    }

    public List<Usuario> listarTodosUsuarios() {
        return usuarioRepository.findAll();
    }
}
