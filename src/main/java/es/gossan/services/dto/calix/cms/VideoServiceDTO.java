package es.gossan.services.dto.calix.cms;

public class VideoServiceDTO {
    private Integer port = 1;
    private Integer ethService = 1;
    private Integer tagAction;
    private Integer bwProfile;
    private Integer multicastProfile;
    // Class of Service applied to the service
    private String ponCos = "derived";
    private String outVlan;
    private String inVlan = "none";
    /*
     * 3—Gigabit Ethernet port 4—HPNA Ethernet port 5—Fast Ethernet port. 8—RG port. 9—FB port.
     */
    private Integer slot = 3;

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Integer getTagAction() {
        return tagAction;
    }

    public void setTagAction(Integer tagAction) {
        this.tagAction = tagAction;
    }

    public Integer getBwProfile() {
        return bwProfile;
    }

    public void setBwProfile(Integer bwProfile) {
        this.bwProfile = bwProfile;
    }

    public Integer getMulticastProfile() {
        return multicastProfile;
    }

    public void setMulticastProfile(Integer multicastProfile) {
        this.multicastProfile = multicastProfile;
    }

    public String getPonCos() {
        return ponCos;
    }

    public void setPonCos(String ponCos) {
        this.ponCos = ponCos;
    }

    public String getOutVlan() {
        return outVlan;
    }

    public void setOutVlan(String outVlan) {
        this.outVlan = outVlan;
    }

    public String getInVlan() {
        return inVlan;
    }

    public void setInVlan(String inVlan) {
        this.inVlan = inVlan;
    }

    public Integer getEthService() {
        return ethService;
    }

    public void setEthService(Integer ethService) {
        this.ethService = ethService;
    }

    public Integer getSlot() {
        return slot;
    }

    public void setSlot(Integer slot) {
        this.slot = slot;
    }

}
