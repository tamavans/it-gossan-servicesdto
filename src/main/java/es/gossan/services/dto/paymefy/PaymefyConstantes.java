package es.gossan.services.dto.paymefy;

public final class PaymefyConstantes {

    public enum InvoiceLanguage {
        ES, CA, EN, FR;
    }

    public enum InvoiceStatus {
        PAID, // marcar factura como pagada

        STOP_CLAIM, // detener proceso de reclamación de deuda

        RESTART_CLAIM, // reiniciar/continuar proceso de reclamación de deuda

        DELETED; // eliminar factura por completo
    }

    public enum InvoicePaymentMethod {
        CREDIT_CARD, // tarjeta de crédito o débito

        BANK_TRANSFER, // transferencia bancaria

        DIRECT_DEBIT, // domiciliación bancaria

        CASH, // efectivo

        OTHER; // otros métodos
    }
}
