package cordero.melchor.crudusuarios.controller;

import cordero.melchor.crudusuarios.domain.usuarios.dto.*;
import cordero.melchor.crudusuarios.domain.usuarios.entity.Usuario;
import cordero.melchor.crudusuarios.domain.usuarios.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.NoSuchAlgorithmException;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity guardarUsuarios(@RequestBody @Valid DatosRegistroUsuarios datos) throws NoSuchAlgorithmException {
        usuarioService.guardar(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuario creado correctamente");
    }

    @GetMapping
    public List<Usuario> obtenerUsuarios(){
        return usuarioService.listarTodosUsuarios();
    }

    @GetMapping("{login}")
    public Usuario obtenerUsuario(@PathVariable String login){
        return usuarioService.obtenerUsuario(login);
    }

    @PostMapping("/filtrar")
    public List<DatosListaUsuarios> listar(@RequestBody DatosListar datos) {
        return usuarioService.listarUsuarios(datos);
    }


    @PutMapping("{login}")
    public ResponseEntity editarUsuario(@RequestBody DatosActualizacionUsuarios datos,  @PathVariable String login) throws NoSuchAlgorithmException {
        usuarioService.actualizarUsuario(datos,login);
        return ResponseEntity.status(HttpStatus.OK).body("Usuario actualizado correctamente");
    }

    @DeleteMapping("{login}")
    public ResponseEntity desactivar(@PathVariable String login){
        usuarioService.desactivarUsuario(login);
        return ResponseEntity.status(HttpStatus.OK).body("Usuario desactivado correctamente");
    }
}

