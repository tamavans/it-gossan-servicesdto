package es.gossan.services.dto.telefonia.fijo;

public enum EstadoPortabilidadEnum {

    abierta("Estado de la línea ABIERTA"),

    en_curso("Estado de la línea EN CURSO"),

    finalizada("Estado de la línea FINALIZADA"),

    solicitud_anulacion("Estado de la línea SOLICITUD DE ANULACIÓN"),

    anulada("Estado de la línea ANULADA"),

    solicitud_baja("Estado de la línea SOLICITUD DE BAJA"),

    baja("Estado de la línea BAJA"),

    suspension("Estado de la línea SUSPENDIDA");

    private String valor = "";

    private EstadoPortabilidadEnum(String texto) {
        this.valor = texto;
    }

    public String getValor() {
        return valor;
    }
}
