package es.gossan.services.dto.paymefy;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
 */
@Deprecated
public class PayerHistoryDTO {
    private Integer paidInvoices;
    private Float paidAmount;
    private Integer unpaidInvoices;
    private Float unpaidAmount;

    public PayerHistoryDTO() {

    }

    @JsonProperty("PaidInvoices")
    public final Integer getPaidInvoices() {
        return paidInvoices;
    }

    @JsonProperty("PaidInvoices")
    public final void setPaidInvoices(Integer paidInvoices) {
        this.paidInvoices = paidInvoices;
    }

    @JsonProperty("PaidAmount")
    public final Float getPaidAmount() {
        return paidAmount;
    }

    @JsonProperty("PaidAmount")
    public final void setPaidAmount(Float paidAmount) {
        this.paidAmount = paidAmount;
    }

    @JsonProperty("UnpaidInvoices")
    public final Integer getUnpaidInvoices() {
        return unpaidInvoices;
    }

    @JsonProperty("UnpaidInvoices")
    public final void setUnpaidInvoices(Integer unpaidInvoices) {
        this.unpaidInvoices = unpaidInvoices;
    }

    @JsonProperty("UnpaidAmount")
    public final Float getUnpaidAmount() {
        return unpaidAmount;
    }

    @JsonProperty("UnpaidAmount")
    public final void setUnpaidAmount(Float unpaidAmount) {
        this.unpaidAmount = unpaidAmount;
    }
}
