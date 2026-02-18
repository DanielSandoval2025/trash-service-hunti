package cl.hunti.trash.trash_service.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "historial_papelera", schema = "public")
public class HistorialPapeleraEntity {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "papelera_id", nullable = false)
    private UUID papeleraId;

    @Column(name = "accion", nullable = false)
    private String accion; // ELIMINADO, RESTAURADO, PURGADO

    @Column(name = "usuario_id", nullable = false)
    private String usuarioId;

    @Column(name = "fecha", nullable = false)
    private LocalDateTime fecha;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getPapeleraId() {
        return papeleraId;
    }

    public void setPapeleraId(UUID papeleraId) {
        this.papeleraId = papeleraId;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

}
