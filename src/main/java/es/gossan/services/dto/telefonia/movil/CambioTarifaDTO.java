package es.gossan.services.dto.telefonia.movil;

public class CambioTarifaDTO {
    private String terminal;
    private String tarifa;

    public CambioTarifaDTO() {
    }

    public CambioTarifaDTO(String terminal, String tarifa) {
        this.terminal = terminal;
        this.tarifa = tarifa;
    }

    public String getTerminal() {
        return terminal;
    }

    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    @Override
    public String toString() {
        return String.format("[terminal=%s, tarifa=%s]", terminal, tarifa);
    }
}
