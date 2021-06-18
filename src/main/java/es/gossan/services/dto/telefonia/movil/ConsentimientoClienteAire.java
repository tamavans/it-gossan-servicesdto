package es.gossan.services.dto.telefonia.movil;

public enum ConsentimientoClienteAire {

    NINGUNO(0, "NINGUNO"), TOTAL(1, "TOTAL"), SOLO_SMS(2, "SOLO SMS"), SOLO_EMAIL(3, "SOLO EMAIL");

    private int value;
    private String label;

    private ConsentimientoClienteAire(int v, String label) {
        value = v;
        this.label = label;
    }

    public int getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }

    public ConsentimientoClienteAire inverse(int i) {
        for (ConsentimientoClienteAire it : ConsentimientoClienteAire.values()) {
            if (it.getValue() == i)
                return it;
        }
        return NINGUNO;
    }
}
