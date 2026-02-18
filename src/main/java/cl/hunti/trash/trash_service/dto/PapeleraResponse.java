package cl.hunti.trash.trash_service.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class PapeleraResponse {
    public UUID id;
    public String recursoId;
    public String tipo;
    public String nombre;
    public String ruta;
    public String usuarioId;
    public String tenantId;
    public LocalDateTime eliminado;
    public LocalDateTime expira;
    public String estado;

    public PapeleraResponse(UUID id, String recursoId, String tipo, String nombre, String ruta, String usuarioId, String tenantId, LocalDateTime eliminadoEn, LocalDateTime expiraEn, String estado) {
        this.id = id;
        this.recursoId = recursoId;
        this.tipo = tipo;
        this.nombre = nombre;
        this.ruta = ruta;
        this.usuarioId = usuarioId;
        this.tenantId = tenantId;
        this.eliminado = eliminadoEn;
        this.expira = expiraEn;
        this.estado = estado;
    }

    public PapeleraResponse() {

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getRecursoId() {
        return recursoId;
    }

    public void setRecursoId(String recursoId) {
        this.recursoId = recursoId;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public LocalDateTime getEliminado() {
        return eliminado;
    }

    public void setEliminado(LocalDateTime eliminado) {
        this.eliminado = eliminado;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public LocalDateTime getExpira() {
        return expira;
    }

    public void setExpira(LocalDateTime expira) {
        this.expira = expira;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
