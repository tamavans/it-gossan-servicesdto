package es.gossan.services.dto.calix.cms;

public class VoIpDTO {

    private Integer port;
    private Integer servicioSIP;
    private Integer sipProfile; // 1 to 512
    private Integer sipGWProfile; // 1 to 512
    private String phone;
    private String user;
    private String passwd;
    private String uri;
    private boolean callWaiting;
    private boolean callerId;
    private boolean threeWayCalling;
    private boolean t38fax;
    private boolean sipRmtCfg;
    private Integer dialPlan;
    private boolean enableMSGWatingInd;

    public VoIpDTO() {
        port = 1;
        servicioSIP = 1;
        callWaiting = false;
        threeWayCalling = true;
        callerId = true;
        t38fax = false;
        sipRmtCfg = false;
        enableMSGWatingInd = false;
    }

    public Integer getPort() {
        return port;
    }

    public void setPort(Integer port) {
        this.port = port;
    }

    public Integer getServicioSIP() {
        return servicioSIP;
    }

    public void setServicioSIP(Integer servicioSIP) {
        this.servicioSIP = servicioSIP;
    }

    public Integer getSipProfile() {
        return sipProfile;
    }

    public void setSipProfile(Integer sipProfile) {
        this.sipProfile = sipProfile;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getPasswd() {
        return passwd;
    }

    public void setPasswd(String passwd) {
        this.passwd = passwd;
    }

    public String getUri() {
        return uri;
    }

    public void setUri(String uri) {
        this.uri = uri;
    }

    public boolean isCallWaiting() {
        return callWaiting;
    }

    public void setCallWaiting(boolean callWaiting) {
        this.callWaiting = callWaiting;
    }

    public boolean isCallerId() {
        return callerId;
    }

    public void setCallerId(boolean callerId) {
        this.callerId = callerId;
    }

    public boolean isThreeWayCalling() {
        return threeWayCalling;
    }

    public void setThreeWayCalling(boolean threeWayCalling) {
        this.threeWayCalling = threeWayCalling;
    }

    public boolean isT38fax() {
        return t38fax;
    }

    public void setT38fax(boolean t38fax) {
        this.t38fax = t38fax;
    }

    public boolean isSipRmtCfg() {
        return sipRmtCfg;
    }

    public void setSipRmtCfg(boolean sipRmtCfg) {
        this.sipRmtCfg = sipRmtCfg;
    }

    public Integer getDialPlan() {
        return dialPlan;
    }

    public void setDialPlan(Integer dialPlan) {
        this.dialPlan = dialPlan;
    }

    public boolean isEnableMSGWatingInd() {
        return enableMSGWatingInd;
    }

    public void setEnableMSGWatingInd(boolean enableMSGWatingInd) {
        this.enableMSGWatingInd = enableMSGWatingInd;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getSipGWProfile() {
        return sipGWProfile;
    }

    public void setSipGWProfile(Integer sipGWProfile) {
        this.sipGWProfile = sipGWProfile;
    }

}
