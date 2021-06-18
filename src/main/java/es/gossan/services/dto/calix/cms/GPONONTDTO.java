package es.gossan.services.dto.calix.cms;

public class GPONONTDTO {
    private Integer id;
    private String admin = "enable";
    private String profileName;
    private String profileId;
    private String serial;
    private String regId;
    private String subscrId;
    private String description;
    private String profilePWE3;
    private String profilePWE3Id;
    private String tr069Profile;
    private String configFileInstant = "19";

    private DataServiceDTO dataServiceDTO;
    // private VideoServiceDTO videoServiceDTO;
    private VoIpDTO lineaUno;
    private VoIpDTO lineaDos;
    private String estado;

    private Boolean dataServiceActive;
    private Boolean videoService;
    private Boolean lineaUnoActive;
    private Boolean lineaDosActive;
    private Boolean rgConfigFile;

    // infos
    private String warn;
    private String info;
    private String crit;
    private String maj;
    private String min;
    private String dssdberrate;
    private String currentDSsdberRate;
    private String currentUSsdberRate;
    private String uptime;
    private String responseTime;
    private String optSigLvl;
    private String txtOptLvl;
    private String rangeLength;
    private String feOptLvl;
    private String onuMAC;
    private String mtaMAC;

    public GPONONTDTO() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAdmin() {
        return admin;
    }

    public void setAdmin(String admin) {
        this.admin = admin;
    }

    public String getProfileName() {
        return profileName;
    }

    public void setProfileName(String profileName) {
        this.profileName = profileName;
    }

    public String getProfileId() {
        return profileId;
    }

    public void setProfileId(String profileId) {
        this.profileId = profileId;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public String getRegId() {
        return regId;
    }

    public void setRegId(String regId) {
        this.regId = regId;
    }

    public String getSubscrId() {
        return subscrId;
    }

    public void setSubscrId(String subscrId) {
        this.subscrId = subscrId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProfilePWE3() {
        return profilePWE3;
    }

    public void setProfilePWE3(String profilePWE3) {
        this.profilePWE3 = profilePWE3;
    }

    public String getProfilePWE3Id() {
        return profilePWE3Id;
    }

    public void setProfilePWE3Id(String profilePWE3Id) {
        this.profilePWE3Id = profilePWE3Id;
    }

    public DataServiceDTO getDataServiceDTO() {
        return dataServiceDTO;
    }

    public void setDataServiceDTO(DataServiceDTO dataServiceDTO) {
        this.dataServiceDTO = dataServiceDTO;
    }

    public Boolean getVideoService() {
        return videoService;
    }

    public void setVideoService(Boolean videoService) {
        this.videoService = videoService;
    }

    public VoIpDTO getLineaUno() {
        return lineaUno;
    }

    public void setLineaUno(VoIpDTO lineaUno) {
        this.lineaUno = lineaUno;
    }

    public VoIpDTO getLineaDos() {
        return lineaDos;
    }

    public void setLineaDos(VoIpDTO lineaDos) {
        this.lineaDos = lineaDos;
    }

    public Boolean getDataServiceActive() {
        return dataServiceActive;
    }

    public void setDataServiceActive(Boolean dataServiceActive) {
        this.dataServiceActive = dataServiceActive;
    }

    public Boolean getLineaUnoActive() {
        return lineaUnoActive;
    }

    public void setLineaUnoActive(Boolean lineaUnoActive) {
        this.lineaUnoActive = lineaUnoActive;
    }

    public Boolean getLineaDosActive() {
        return lineaDosActive;
    }

    public void setLineaDosActive(Boolean lineaDosActive) {
        this.lineaDosActive = lineaDosActive;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTr069Profile() {
        return tr069Profile;
    }

    public void setTr069Profile(String tr069Profile) {
        this.tr069Profile = tr069Profile;
    }

    public Boolean getRgConfigFile() {
        return rgConfigFile;
    }

    public void setRgConfigFile(Boolean rgConfigFile) {
        this.rgConfigFile = rgConfigFile;
    }

    public String getConfigFileInstant() {
        return configFileInstant;
    }

    public void setConfigFileInstant(String configFileInstant) {
        this.configFileInstant = configFileInstant;
    }

    public String getCrit() {
        return crit;
    }

    public void setCrit(String crit) {
        this.crit = crit;
    }

    public String getMaj() {
        return maj;
    }

    public void setMaj(String maj) {
        this.maj = maj;
    }

    public String getMin() {
        return min;
    }

    public void setMin(String min) {
        this.min = min;
    }

    public String getWarn() {
        return warn;
    }

    public void setWarn(String warn) {
        this.warn = warn;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public String getDssdberrate() {
        return dssdberrate;
    }

    public void setDssdberrate(String dssdberrate) {
        this.dssdberrate = dssdberrate;
    }

    public String getUptime() {
        return uptime;
    }

    public void setUptime(String uptime) {
        this.uptime = uptime;
    }

    public String getOptSigLvl() {
        return optSigLvl;
    }

    public void setOptSigLvl(String optSigLvl) {
        this.optSigLvl = optSigLvl;
    }

    public String getTxtOptLvl() {
        return txtOptLvl;
    }

    public void setTxtOptLvl(String txtOptLvl) {
        this.txtOptLvl = txtOptLvl;
    }

    public String getRangeLength() {
        return rangeLength;
    }

    public void setRangeLength(String rangeLength) {
        this.rangeLength = rangeLength;
    }

    public String getFeOptLvl() {
        return feOptLvl;
    }

    public void setFeOptLvl(String feOptLvl) {
        this.feOptLvl = feOptLvl;
    }

    public String getCurrentDSsdberRate() {
        return currentDSsdberRate;
    }

    public void setCurrentDSsdberRate(String currentDSsdberRate) {
        this.currentDSsdberRate = currentDSsdberRate;
    }

    public String getCurrentUSsdberRate() {
        return currentUSsdberRate;
    }

    public void setCurrentUSsdberRate(String currentUSsdberRate) {
        this.currentUSsdberRate = currentUSsdberRate;
    }

    public String getOnuMAC() {
        return onuMAC;
    }

    public void setOnuMAC(String onuMAC) {
        this.onuMAC = onuMAC;
    }

    public String getMtaMAC() {
        return mtaMAC;
    }

    public void setMtaMAC(String mtaMAC) {
        this.mtaMAC = mtaMAC;
    }

    public String getResponseTime() {
        return responseTime;
    }

    public void setResponseTime(String responseTime) {
        this.responseTime = responseTime;
    }

}
