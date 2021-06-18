package es.gossan.services.dto.telefonia.fijo;

public enum TarifasEnum {
    TPN("Tarifa Plana Nacional"),

    TPIZA("Tarifa Plana Internacional Zona A"),

    TPM("Tarifa Plana Móviles 100 Min."),

    TPH("Tarifa Plana Hispanoamérica."),

    TPEO("Tarifa Plana Europa Oriental"),

    TPM60("Tarifa Plana Móviles 60 Min"),

    TPNL("Tarifa Plana Libre [Fijo L-D y Móvil S-D]"),

    TPNW("Tarifa Plana Nacional Wimax"),

    TPC("Tarifa Plana China [Fijos y Móviles]"),

    TPM300("Tarifa Plana Móviles 300 Min"),

    TPT("Tarifa Plana Total [Internacional+Spain+ Móvil 60 Min]"),

    TPF("Tarifa Plana Fideliza"),

    TPA("Tarifa Plana África");

    private String tarifa;

    private TarifasEnum(String t) {
        tarifa = t;
    }

    public String getLabel() {
        return tarifa;
    }

}
