package es.gossan.services.dto.calix.acs;

public class SIPSettingDTO {

    // SIP Username
    private String AuthUserName;
    // SIP Password
    private String AuthPassword;
    // SIP URI
    private String URI;

    public SIPSettingDTO() {
    }

    public String getAuthUserName() {
        return AuthUserName;
    }

    public void setAuthUserName(String authUserName) {
        AuthUserName = authUserName;
    }

    public String getAuthPassword() {
        return AuthPassword;
    }

    public void setAuthPassword(String authPassword) {
        AuthPassword = authPassword;
    }

    public String getURI() {
        return URI;
    }

    public void setURI(String uRI) {
        URI = uRI;
    }

}
