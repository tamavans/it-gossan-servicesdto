package es.gossan.services.dto.scancom;

public class EditarReferenciaParamReservationDTO {
    private Long subscriber;
    private String address;
    private Long service;
    private Long cpe;
    private Integer firmware;
    private String snMac;
    private String ontFibercode;
    private Integer header;
    private Integer ontCard;
    private Integer ontPon;
    private Integer ontPort;

    public EditarReferenciaParamReservationDTO() {

    }

    public final Long getSubscriber() {
        return subscriber;
    }

    public final void setSubscriber(Long subscriber) {
        this.subscriber = subscriber;
    }

    public final String getAddress() {
        return address;
    }

    public final void setAddress(String address) {
        this.address = address;
    }

    public final Long getService() {
        return service;
    }

    public final void setService(Long service) {
        this.service = service;
    }

    public final Long getCpe() {
        return cpe;
    }

    public final void setCpe(Long cpe) {
        this.cpe = cpe;
    }

    public final Integer getFirmware() {
        return firmware;
    }

    public final void setFirmware(Integer firmware) {
        this.firmware = firmware;
    }

    public final String getSnMac() {
        return snMac;
    }

    public final void setSnMac(String snMac) {
        this.snMac = snMac;
    }

    public final String getOntFibercode() {
        return ontFibercode;
    }

    public final void setOntFibercode(String ontFibercode) {
        this.ontFibercode = ontFibercode;
    }

    public final Integer getHeader() {
        return header;
    }

    public final void setHeader(Integer header) {
        this.header = header;
    }

    public final Integer getOntCard() {
        return ontCard;
    }

    public final void setOntCard(Integer ontCard) {
        this.ontCard = ontCard;
    }

    public final Integer getOntPon() {
        return ontPon;
    }

    public final void setOntPon(Integer ontPon) {
        this.ontPon = ontPon;
    }

    public final Integer getOntPort() {
        return ontPort;
    }

    public final void setOntPort(Integer ontPort) {
        this.ontPort = ontPort;
    }
}
