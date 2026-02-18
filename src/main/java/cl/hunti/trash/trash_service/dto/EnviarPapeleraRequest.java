package cl.hunti.trash.trash_service.dto;

public class EnviarPapeleraRequest {
    public String recursoId;
    public String tipo;
    public String nombre;
    public String ruta;
    public String usuarioId;
    public String tenantId;
    public Integer diasRetencion;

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

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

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

    public Integer getDiasRetencion() {
        return diasRetencion;
    }

    public void setDiasRetencion(Integer diasRetencion) {
        this.diasRetencion = diasRetencion;
    }

}
