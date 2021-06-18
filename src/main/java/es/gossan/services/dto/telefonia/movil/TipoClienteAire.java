package es.gossan.services.dto.telefonia.movil;

public enum TipoClienteAire {
    RESIDENCIAL(0), EMPRESA(1), AUTONOMO(5), EXTRANJERO(2);

    private int value;

    private TipoClienteAire(int v) {
        value = v;
    }

    public int getValue() {
        return value;
    }

    public static TipoClienteAire inverse(int v) {
        for (TipoClienteAire t : TipoClienteAire.values()) {
            if (t.getValue() == v)
                return t;
        }
        return TipoClienteAire.RESIDENCIAL;
    }
}
