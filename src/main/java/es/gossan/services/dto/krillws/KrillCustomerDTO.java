package es.gossan.services.dto.krillws;

import java.io.Serializable;
import java.util.List;

public class KrillCustomerDTO implements Serializable {

    /**
     * serializable
     */
    private static final long serialVersionUID = -7050247250686272482L;

    private CustomerDTO customer;
    private List<KrillCPEDTO> cpes;

    public KrillCustomerDTO() {
    }

    public CustomerDTO getCustomer() {
        return customer;
    }

    public void setCustomer(CustomerDTO customer) {
        this.customer = customer;
    }

    public List<KrillCPEDTO> getCpes() {
        return cpes;
    }

    public void setCpes(List<KrillCPEDTO> cpes) {
        this.cpes = cpes;
    }

}
