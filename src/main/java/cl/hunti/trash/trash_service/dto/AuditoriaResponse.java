package cl.hunti.trash.trash_service.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class AuditoriaResponse {
    public UUID id;
    public UUID papeleraId;
    public String accion;
    public String usuarioId;
    public LocalDateTime fecha;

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
