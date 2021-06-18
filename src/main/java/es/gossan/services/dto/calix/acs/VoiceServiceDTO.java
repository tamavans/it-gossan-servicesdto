package es.gossan.services.dto.calix.acs;

public class VoiceServiceDTO {

    // SIP H.248 MGCP X_000631_TDMGW
    private String ServiceType;
    // Only applicable when ServiceType is SIP.
    private EnableServiceDTO FaxT38;
    /*
     * Internal id string of a common dial plan, or "system-default". Only applicable when ServiceType is SIP.
     */
    private String DialPlan;

    public String getServiceType() {
        return ServiceType;
    }

    public void setServiceType(String serviceType) {
        ServiceType = serviceType;
    }

    public EnableServiceDTO getFaxT38() {
        return FaxT38;
    }

    public void setFaxT38(EnableServiceDTO faxT38) {
        FaxT38 = faxT38;
    }

    public String getDialPlan() {
        return DialPlan;
    }

    public void setDialPlan(String dialPlan) {
        DialPlan = dialPlan;
    }

}
