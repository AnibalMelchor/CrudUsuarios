package cordero.melchor.crudusuarios.controller;

import cordero.melchor.crudusuarios.domain.usuarios.dto.DatosAutenticacion;
import cordero.melchor.crudusuarios.domain.usuarios.service.AutenticacionService;
import cordero.melchor.crudusuarios.infra.Exceptions.RecursoNoEncontradoException;
import cordero.melchor.crudusuarios.infra.Exceptions.ValidacionException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.NoSuchAlgorithmException;

@RestController
@RequestMapping("/login")
public class Login {

    @Autowired
    private AutenticacionService autenticacionService;

    @PostMapping

    public ResponseEntity login(@RequestBody @Valid DatosAutenticacion datos) throws NoSuchAlgorithmException {
        try{
            autenticacionService.autenticacion(datos);
            return ResponseEntity.ok("Usuario Logeado correctamente");
        }catch(RecursoNoEncontradoException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch(ValidacionException e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}
