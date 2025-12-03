package cordero.melchor.crudusuarios.domain.usuarios.entity;

import cordero.melchor.crudusuarios.domain.usuarios.dto.DatosActualizacionUsuarios;
import cordero.melchor.crudusuarios.domain.usuarios.dto.DatosRegistroUsuarios;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;


@Table(name = "usuario")
@Entity (name = "Usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "login")
public class Usuario implements Serializable {
    @Id
    private String login;
    private String password;
    private String nombre;
    private Float cliente;
    private String email;
    @CreationTimestamp // <-- ¡Añade esto!
    @Column(
            name = "fechaalta",
            nullable = false,
            updatable = false // Opcional, pero previene que se cambie después de la creación
    )
    private LocalDateTime fechaalta;

    private LocalDate fechabaja;
    private Character status;
    private Float intentos;
    private LocalDate fecharevocado;
    private LocalDate fecha_vigencia;
    private Integer no_acceso;
    private String apellido_paterno;
    private String apellido_materno;
    private Integer area;
    private LocalDateTime fechamodificacion;

    public Usuario(DatosRegistroUsuarios datos) {
        this.login = datos.login();
        this.password = datos.password();
        this.nombre = datos.nombre();
        this.cliente = datos.cliente();
        this.email = datos.email();
        this.intentos = 0f;
        this.status = 'A';
        this.fechamodificacion = LocalDateTime.now();
        if(datos.fecharevocado() != null){
            this.fecharevocado = datos.fecharevocado();
        }
        if(datos.fecha_vigencia() != null){
            this.fecha_vigencia = datos.fecha_vigencia();
        }
        if(datos.apellido_paterno() != null){
            this.apellido_paterno = datos.apellido_paterno();
        }
        if(datos.apellido_materno() != null){
            this.apellido_materno = datos.apellido_materno();
        }
        if(datos.area() != null){
            this.area = datos.area();
        }
    }
    public void actualizarInformacion(DatosActualizacionUsuarios datos) {
        if(datos.password() != null){
            this.password = datos.password();
        }
        if(datos.nombre() != null){
            this.nombre = datos.nombre();
        }
        if (datos.cliente() != null){
            this.cliente = datos.cliente();
        }
        if (datos.email() != null){
            this.email = datos.email();
        }
        this.fecharevocado = datos.fecharevocado();

        if (datos.fecha_vigencia() != null){
            this.fecha_vigencia = datos.fecha_vigencia();
        }
        if (datos.no_acceso() != null){
            this.no_acceso = datos.no_acceso();
        }
        if (datos.apellido_paterno() != null){
            this.apellido_paterno = datos.apellido_paterno();
        }
        if (datos.apellido_materno() != null){
            this.apellido_materno = datos.apellido_materno();
        }
        if (datos.area() != null){
            this.area = datos.area();
        }
        if(datos.intentos() == null){
            this.intentos = 0f;
        }else{
            this.intentos = datos.intentos();
        }
        if(datos.no_acceso() == null){
            this.no_acceso = datos.no_acceso();
        }else{
            this.status = datos.status();
        }

        this.fechamodificacion = LocalDateTime.now();
    }

    public void desactivar() {
        this.status = 'B';
        this.fechabaja = LocalDate.now();
        this.no_acceso = 1;
        this.fecha_vigencia = LocalDate.now();
    }
}
