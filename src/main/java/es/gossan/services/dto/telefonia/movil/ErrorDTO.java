package es.gossan.services.dto.telefonia.movil;

public class ErrorDTO {

    private Boolean error;
    private String message = "";

    public ErrorDTO() {
        error = Boolean.FALSE;
    }

    public Boolean getError() {
        return error;
    }

    public void setError(Boolean error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
