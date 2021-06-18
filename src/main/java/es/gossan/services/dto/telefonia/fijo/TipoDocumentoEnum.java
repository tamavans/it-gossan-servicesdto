package es.gossan.services.dto.telefonia.fijo;

public enum TipoDocumentoEnum {
    DNI(1), CIF(2), PASAPORTE(3), TARJETA_RESIDENCIA(4);

    private int valor;

    private TipoDocumentoEnum(int val) {
        this.valor = val;
    }

    public int getValor() {
        return valor;
    }
}
