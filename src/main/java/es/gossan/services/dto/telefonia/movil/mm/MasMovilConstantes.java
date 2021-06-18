package es.gossan.services.dto.telefonia.movil.mm;

public final class MasMovilConstantes {

    public final class Formatos {
        public static final String FECHA_PORTABILIDAD = "yyyyMMdd";
    }

    public final class TipoTarjeta {
        public static final String PREPAGO = "1";
        public static final String POSPAGO = "0";
    }

    public final class TipoClientePortabilidad {
        public static final String EMPRESA = "0";
        public static final String PARTICULAR = "1";
    }

    public enum TipoDocumentoPortabilidadMasMovil {
        NIF, CIF, TAR, PAS, NIE;
    }

    public enum TipoDocumentoFiscal {
        // Documento nacional de Identidad
        DNI(1),
        // Numero de Identificación Fiscal
        NIF(2),
        // Numero de Identificación Fiscal Empresas RES: Tarjeta de Residencia
        CIF(3),
        // Pasaporte
        PAS(4),
        // Número de identidad de extranjero;
        NIE(5);

        private int value;

        private TipoDocumentoFiscal(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public static TipoDocumentoFiscal inverse(Integer value) {
            if (value != null) {
                for (TipoDocumentoFiscal item : TipoDocumentoFiscal.values())
                    if (item.getValue() == value.intValue())
                        return item;
            }
            return null;
        }
    }

    public enum MMStatusCustomer {

        Activo("000"),

        Bloqueado("300"),

        Baja("400");

        private String code;

        private MMStatusCustomer(String code) {
            this.code = code;
        }

        public String getCode() {
            return this.code;
        }

        public static MMStatusCustomer inverse(String code) {
            if (code != null && code.trim().length() > 0)
                for (MMStatusCustomer item : MMStatusCustomer.values())
                    if (item.getCode().equalsIgnoreCase(code))
                        return item;
            return null;
        }
    }
}
