package es.gossan.services.dto.scancom;

public class LineDTO {
    private String extNumber;
    private String username;
    private String password;
    private String cid;
    private Integer dialplan;
    private Boolean nat;
    private String dtmf;
    private String pbx;

    public LineDTO() {
    }

    public final String getExtNumber() {
        return extNumber;
    }

    public final void setExtNumber(String extNumber) {
        this.extNumber = extNumber;
    }

    public final String getUsername() {
        return username;
    }

    public final void setUsername(String username) {
        this.username = username;
    }

    public final String getPassword() {
        return password;
    }

    public final void setPassword(String password) {
        this.password = password;
    }

    public final String getCid() {
        return cid;
    }

    public final void setCid(String cid) {
        this.cid = cid;
    }

    public final Integer getDialplan() {
        return dialplan;
    }

    public final void setDialplan(Integer dialplan) {
        this.dialplan = dialplan;
    }

    public final Boolean getNat() {
        return nat;
    }

    public final void setNat(Boolean nat) {
        this.nat = nat;
    }

    public final String getDtmf() {
        return dtmf;
    }

    public final void setDtmf(String dtmf) {
        this.dtmf = dtmf;
    }

    public final String getPbx() {
        return pbx;
    }

    public final void setPbx(String pbx) {
        this.pbx = pbx;
    }
}
