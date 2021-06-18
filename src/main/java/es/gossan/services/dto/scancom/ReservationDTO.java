package es.gossan.services.dto.scancom;

public class ReservationDTO {
    private String reference;
    private Long subscriberId;
    private String subscriber;
    private String address;
    private Long resId;
    private Long serviceId;
    private String service;
    private Long cpeId;
    private String cpe;
    private String snMac;
    private Integer firmware;
    private Boolean ontRf;
    private Boolean ontIptv;
    // private LineDTO line1;
    // private LineDTO line2;
    private Integer headerId;
    private Integer ontCard;
    private Integer ontPon;
    private Integer ontPort;
    private Boolean status;

    public ReservationDTO() {
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Long getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(Long subscriberId) {
        this.subscriberId = subscriberId;
    }

    public String getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(String subscriber) {
        this.subscriber = subscriber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getResId() {
        return resId;
    }

    public void setResId(Long resId) {
        this.resId = resId;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public Long getCpeId() {
        return cpeId;
    }

    public void setCpeId(Long cpeId) {
        this.cpeId = cpeId;
    }

    public String getCpe() {
        return cpe;
    }

    public void setCpe(String cpe) {
        this.cpe = cpe;
    }

    public String getSnMac() {
        return snMac;
    }

    public void setSnMac(String snMac) {
        this.snMac = snMac;
    }

    public Integer getFirmware() {
        return firmware;
    }

    public void setFirmware(Integer firmware) {
        this.firmware = firmware;
    }

    public Boolean getOntRf() {
        return ontRf;
    }

    public void setOntRf(Boolean ontRf) {
        this.ontRf = ontRf;
    }

    public Boolean getOntIptv() {
        return ontIptv;
    }

    public void setOntIptv(Boolean ontIptv) {
        this.ontIptv = ontIptv;
    }

    public Integer getHeaderId() {
        return headerId;
    }

    public void setHeaderId(Integer headerId) {
        this.headerId = headerId;
    }

    public Integer getOntCard() {
        return ontCard;
    }

    public void setOntCard(Integer ontCard) {
        this.ontCard = ontCard;
    }

    public Integer getOntPon() {
        return ontPon;
    }

    public void setOntPon(Integer ontPon) {
        this.ontPon = ontPon;
    }

    public Integer getOntPort() {
        return ontPort;
    }

    public void setOntPort(Integer ontPort) {
        this.ontPort = ontPort;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    // public LineDTO getLine1() {
    // return line1;
    // }

    // public void setLine1(LineDTO line1) {
    // this.line1 = line1;
    // }

    // public LineDTO getLine2() {
    // return line2;
    // }

    // public void setLine2(LineDTO line2) {
    // this.line2 = line2;
    // }
}
