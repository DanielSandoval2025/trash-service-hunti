package cl.hunti.trash.trash_service.dto;

public class RestaurarRequest {
    public String politica;//

    public String getPolitica() {
        return politica;
    }

    public void setPolitica(String politica) {
        this.politica = politica;
    }

    public RestaurarRequest(String politica) {
        this.politica = politica;
    }
}
