package es.gossan.services.dto.paymefy;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
 */
@Deprecated
public class InvoiceConceptDTO {
    private String name;
    private Double amount;

    public InvoiceConceptDTO() {

    }

    @JsonProperty("Name")
    public final String getName() {
        return name;
    }

    @JsonProperty("Name")
    public final void setName(String name) {
        this.name = name;
    }

    @JsonProperty("Amount")
    public final Double getAmount() {
        return amount;
    }

    @JsonProperty("Amount")
    public final void setAmount(Double amount) {
        this.amount = amount;
    }
}
