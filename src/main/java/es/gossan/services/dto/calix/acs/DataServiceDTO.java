package es.gossan.services.dto.calix.acs;

public class DataServiceDTO {
    private Boolean Enable;
    private PPPoEDTO pppoe;

    public DataServiceDTO() {
    }

    public Boolean getEnable() {
        return Enable;
    }

    public void setEnable(Boolean enable) {
        Enable = enable;
    }

    public PPPoEDTO getPppoe() {
        return pppoe;
    }

    public void setPppoe(PPPoEDTO pppoe) {
        this.pppoe = pppoe;
    }

}
