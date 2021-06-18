package es.gossan.services.dto.calix.cms;

import java.util.List;

public class DataServiceDTO {

    private int status = 1; // 1 = new , 0 = delete, 2 = sync
    private Integer tagAction;
    private Integer bwProfile;
    private String bwProfileName;
    private Integer mcastProf;
    private String mcastProfName;

    private Integer port = 1;
    private Integer ethService = 1; // por defecto intentamos no enviarlo.... si falla a 1.
    /*
     * 3—Gigabit Ethernet port 4—HPNA Ethernet port 5—Fast Ethernet port. 8—RG port. 9—FB port.
     */
    private Integer slot = 3;

    private List<DataServiceDTO> configuracionesEspecificas;

    public Integer getEthService() {
        return ethService;
    }

    public void setEthService(Integer ethService) {
        this.ethService = ethService;
    }

    public DataServiceDTO() {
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

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Integer getSlot() {
        return slot;
    }

    public void setSlot(Integer slot) {
        this.slot = slot;
    }

    public List<DataServiceDTO> getConfiguracionesEspecificas() {
        return configuracionesEspecificas;
    }

    public void setConfiguracionesEspecificas(List<DataServiceDTO> configuracionesEspecificas) {
        this.configuracionesEspecificas = configuracionesEspecificas;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getBwProfileName() {
        return bwProfileName;
    }

    public void setBwProfileName(String bwProfileName) {
        this.bwProfileName = bwProfileName;
    }

    public Integer getMcastProf() {
        return mcastProf;
    }

    public void setMcastProf(Integer mcastProf) {
        this.mcastProf = mcastProf;
    }

    public String getMcastProfName() {
        return mcastProfName;
    }

    public void setMcastProfName(String mcastProfName) {
        this.mcastProfName = mcastProfName;
    }

}
