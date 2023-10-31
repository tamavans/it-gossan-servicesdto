package es.gossan.services.dto.paymefy;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
 */
@Deprecated
public class InvoiceRequestDTO {
    private String status;
    private Long customerId;
    private InvoiceDTO invoice;
    private PayerDTO payer;

    public InvoiceRequestDTO() {

    }

    @JsonProperty("Status")
    public final String getStatus() {
        return status;
    }

    @JsonProperty("Status")
    public final void setStatus(String status) {
        this.status = status;
    }

    @JsonProperty("CustomerId")
    public final Long getCustomerId() {
        return customerId;
    }

    @JsonProperty("CustomerId")
    public final void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    @JsonProperty("Invoice")
    public final InvoiceDTO getInvoice() {
        return invoice;
    }

    @JsonProperty("Invoice")
    public final void setInvoice(InvoiceDTO invoice) {
        this.invoice = invoice;
    }

    @JsonProperty("Payer")
    public final PayerDTO getPayer() {
        return payer;
    }

    @JsonProperty("Payer")
    public final void setPayer(PayerDTO payer) {
        this.payer = payer;
    }
}
