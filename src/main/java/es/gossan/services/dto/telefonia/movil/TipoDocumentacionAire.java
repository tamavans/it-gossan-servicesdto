package es.gossan.services.dto.telefonia.movil;

public enum TipoDocumentacionAire {
    DNI(0), NIE(1), CIF(4), PASAPORTE(2);

    private int value;

    private TipoDocumentacionAire(int v) {
        value = v;
    }

    public int getValue() {
        return value;
    }
}
