package es.gossan.services.dto.krillws;

import java.io.Serializable;

public class PotsDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = 2700280512465816016L;

    private Long id;
    private Long cpe;
    private Long cpeid;
    private Long order;
    private String cli;
    private String label;
    private String context;
    private Long contextid;
    private String contextname;
    private String username;
    private String password;
    private boolean voicemail;
    private boolean pbx_extension;
    private String custom_digitmap;
    private String dtmf;
    private String lineid;
    private Long customerid;
    private boolean active;
    private Long pbxid;
    private String pbx;
    private String ecid;

    public PotsDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCpe() {
        return cpe;
    }

    public void setCpe(Long cpe) {
        this.cpe = cpe;
    }

    public Long getCpeid() {
        return cpeid;
    }

    public void setCpeid(Long cpeid) {
        this.cpeid = cpeid;
    }

    public Long getOrder() {
        return order;
    }

    public void setOrder(Long order) {
        this.order = order;
    }

    public String getCli() {
        return cli;
    }

    public void setCli(String cli) {
        this.cli = cli;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }

    public Long getContextid() {
        return contextid;
    }

    public void setContextid(Long contextid) {
        this.contextid = contextid;
    }

    public String getContextname() {
        return contextname;
    }

    public void setContextname(String contextname) {
        this.contextname = contextname;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isVoicemail() {
        return voicemail;
    }

    public void setVoicemail(boolean voicemail) {
        this.voicemail = voicemail;
    }

    public boolean isPbx_extension() {
        return pbx_extension;
    }

    public void setPbx_extension(boolean pbx_extension) {
        this.pbx_extension = pbx_extension;
    }

    public String getCustom_digitmap() {
        return custom_digitmap;
    }

    public void setCustom_digitmap(String custom_digitmap) {
        this.custom_digitmap = custom_digitmap;
    }

    public String getDtmf() {
        return dtmf;
    }

    public void setDtmf(String dtmf) {
        this.dtmf = dtmf;
    }

    public String getLineid() {
        return lineid;
    }

    public void setLineid(String lineid) {
        this.lineid = lineid;
    }

    public Long getCustomerid() {
        return customerid;
    }

    public void setCustomerid(Long customerid) {
        this.customerid = customerid;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Long getPbxid() {
        return pbxid;
    }

    public void setPbxid(Long pbxid) {
        this.pbxid = pbxid;
    }

    public String getEcid() {
        return ecid;
    }

    public void setEcid(String ecid) {
        this.ecid = ecid;
    }

    public String getPbx() {
        return pbx;
    }

    public void setPbx(String pbx) {
        this.pbx = pbx;
    }

}
