package es.gossan.services.dto.paymefy;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
 */
@Deprecated
public class InvoiceUpdateRequestDTO {
    private Long customerId;
    private Long invoiceId;
    private String status;
    private String paymentMethod;
    private Double amount;
    private List<InvoiceConceptDTO> concepts;
    private String comments;

    public InvoiceUpdateRequestDTO() {

    }

    @JsonProperty("InvoiceId")
    public final Long getInvoiceId() {
        return invoiceId;
    }

    @JsonProperty("InvoiceId")
    public final void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    @JsonProperty("Status")
    public final String getStatus() {
        return status;
    }

    @JsonProperty("Status")
    public final void setStatus(String status) {
        this.status = status;
    }

    @JsonProperty("PaymentMethod")
    public final String getPaymentMethod() {
        return paymentMethod;
    }

    @JsonProperty("PaymentMethod")
    public final void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @JsonProperty("Amount")
    public final Double getAmount() {
        return amount;
    }

    @JsonProperty("Amount")
    public final void setAmount(Double amount) {
        this.amount = amount;
    }

    @JsonProperty("Concepts")
    public final List<InvoiceConceptDTO> getConcepts() {
        return concepts;
    }

    @JsonProperty("Concepts")
    public final void setConcepts(List<InvoiceConceptDTO> concepts) {
        this.concepts = concepts;
    }

    @JsonProperty("Comments")
    public final String getComments() {
        return comments;
    }

    @JsonProperty("Comments")
    public final void setComments(String comments) {
        this.comments = comments;
    }

    @JsonProperty("CustomerId")
    public Long getCustomerId() {
        return customerId;
    }

    @JsonProperty("CustomerId")
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}
