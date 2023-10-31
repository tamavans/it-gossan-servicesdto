package es.gossan.services.dto.paymefy;

/**
 * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
 */
@Deprecated
public final class PaymefyConstantes {

    /**
     * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
     */
    @Deprecated
    public enum InvoiceLanguage {
        ES, CA, EN, FR;
    }

    /**
     * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
     */
    @Deprecated
    public enum InvoiceStatus {
        PAID, // marcar factura como pagada

        STOP_CLAIM, // detener proceso de reclamación de deuda

        RESTART_CLAIM, // reiniciar/continuar proceso de reclamación de deuda

        DELETED; // eliminar factura por completo
    }

    /**
     * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
     */
    @Deprecated
    public enum InvoicePaymentMethod {
        CREDIT_CARD, // tarjeta de crédito o débito

        BANK_TRANSFER, // transferencia bancaria

        DIRECT_DEBIT, // domiciliación bancaria

        CASH, // efectivo

        OTHER; // otros métodos
    }
}
