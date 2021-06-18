package es.gossan.services.dto.telefonia.movil;

public enum ModalidadPagoAire {
    prepago("Línea origen Prepago"), postpago("Línea origen Contrato");

    private String label;

    private ModalidadPagoAire(String name) {
        this.label = name;
    }

    public String getLabel() {
        return label;
    }
}
