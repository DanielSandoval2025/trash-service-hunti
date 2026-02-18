package cl.hunti.trash.trash_service.dto;

import java.time.LocalDateTime;

public class BuscarPapeleraRequest {
    public String usuarioId;
    public String tenantId;
    public String tipo;
    public LocalDateTime buscarDesde;
    public LocalDateTime BuscarHasta;

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public LocalDateTime getBuscarDesde() {
        return buscarDesde;
    }

    public void setBuscarDesde(LocalDateTime buscarDesde) {
        this.buscarDesde = buscarDesde;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getBuscarHasta() {
        return BuscarHasta;
    }

    public void setBuscarHasta(LocalDateTime buscarHasta) {
        BuscarHasta = buscarHasta;
    }
}
