package es.gossan.services.dto.calix.cms;

public class ConfigPortGPON {

    private boolean rgfb;// true rg / false bridge
    private String wanProtocol; // dhcp / pppoE
    private Integer port;
    private Integer mgmtProf;
    private Integer dscpMap;
    private Integer tr69OutTag;
    private Integer tr69InTag;
    private String pppoeUser;
    private String pppoePassword;
    private Integer ethsecprof;

    public ConfigPortGPON() {
    }

    public boolean isRgfb() {
        return rgfb;
    }

    public void setRgfb(boolean rgfb) {
        this.rgfb = rgfb;
    }

    public String getWanProtocol() {
        return wanProtocol;
    }

    public void setWanProtocol(String wanProtocol) {
        this.wanProtocol = wanProtocol;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Integer getMgmtProf() {
        return mgmtProf;
    }

    public void setMgmtProf(Integer mgmtProf) {
        this.mgmtProf = mgmtProf;
    }

    public Integer getDscpMap() {
        return dscpMap;
    }

    public void setDscpMap(Integer dscpMap) {
        this.dscpMap = dscpMap;
    }

    public Integer getTr69OutTag() {
        return tr69OutTag;
    }

    public void setTr69OutTag(Integer tr69OutTag) {
        this.tr69OutTag = tr69OutTag;
    }

    public Integer getTr69InTag() {
        return tr69InTag;
    }

    public void setTr69InTag(Integer tr69InTag) {
        this.tr69InTag = tr69InTag;
    }

    public String getPppoeUser() {
        return pppoeUser;
    }

    public void setPppoeUser(String pppoeUser) {
        this.pppoeUser = pppoeUser;
    }

    public String getPppoePassword() {
        return pppoePassword;
    }

    public void setPppoePassword(String pppoePassword) {
        this.pppoePassword = pppoePassword;
    }

    public Integer getEthsecprof() {
        return ethsecprof;
    }

    public void setEthsecprof(Integer ethsecprof) {
        this.ethsecprof = ethsecprof;
    }

}
