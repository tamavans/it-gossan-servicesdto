package es.gossan.services.dto.telefonia.fijo;

public enum TipoClienteEnum {
    PARTICULAR(1), EMPRESA(2);

    private int valor;

    private TipoClienteEnum(int val) {
        this.valor = val;
    }

    public int getValor() {
        return valor;
    }
}
