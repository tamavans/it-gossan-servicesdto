package es.gossan.services.dto.calix.acs;

public class WIFISetting {

    private Boolean Enable;
    private String SSID;
    private String KeyPassphrase;
    // "None Basic WPA 11i WPAand11i BasicandWPAand11i
    private String BeaconType;
    // None WEPEncryption
    private String BasicEncryptionModes;
    // None EAPAuthentication
    private String BasicAuthenticationMode;
    // WEPEncryption TKIPEncryption WEPandTKIPEncryption AESEncryption WEPandAESEncryption TKIPandAESEncryption WEPandTKIPandAESEncryption
    private String WPAEncryptionModes;
    // PSKAuthentication EAPAuthentication
    private String WPAAuthenticationMode;
    // WEPEncryption TKIPEncryption WEPandTKIPEncryption AESEncryption WEPandAESEncryption TKIPandAESEncryption WEPandTKIPandAESEncryption
    private String IEEE11iEncryptionModes;

    private String IEEE11iAuthenticationMode;

    private Boolean BeaconAdvertisementEnabled;

    private Boolean RadioEnabled; // Indicates whether or not the access point radio is enabled. (this attribute is only applicable on SSID instance 1
                                  // and 9 for Calix GigaCenter/GigaHub devices.)

    public WIFISetting() {
    }

    public Boolean getBeaconAdvertisementEnabled() {
        return BeaconAdvertisementEnabled;
    }

    public void setBeaconAdvertisementEnabled(Boolean beaconAdvertisementEnabled) {
        BeaconAdvertisementEnabled = beaconAdvertisementEnabled;
    }

    public String getBeaconType() {
        return BeaconType;
    }

    public void setBeaconType(String beaconType) {
        BeaconType = beaconType;
    }

    public Boolean getEnable() {
        return Enable;
    }

    public void setEnable(Boolean enable) {
        Enable = enable;
    }

    public String getSSID() {
        return SSID;
    }

    public void setSSID(String sSID) {
        SSID = sSID;
    }

    public String getKeyPassphrase() {
        return KeyPassphrase;
    }

    public void setKeyPassphrase(String keyPassphrase) {
        KeyPassphrase = keyPassphrase;
    }

    public String getBasicEncryptionModes() {
        return BasicEncryptionModes;
    }

    public void setBasicEncryptionModes(String basicEncryptionModes) {
        BasicEncryptionModes = basicEncryptionModes;
    }

    public String getBasicAuthenticationMode() {
        return BasicAuthenticationMode;
    }

    public void setBasicAuthenticationMode(String basicAuthenticationMode) {
        BasicAuthenticationMode = basicAuthenticationMode;
    }

    public String getWPAEncryptionModes() {
        return WPAEncryptionModes;
    }

    public void setWPAEncryptionModes(String wPAEncryptionModes) {
        WPAEncryptionModes = wPAEncryptionModes;
    }

    public String getWPAAuthenticationMode() {
        return WPAAuthenticationMode;
    }

    public void setWPAAuthenticationMode(String wPAAuthenticationMode) {
        WPAAuthenticationMode = wPAAuthenticationMode;
    }

    public String getIEEE11iEncryptionModes() {
        return IEEE11iEncryptionModes;
    }

    public void setIEEE11iEncryptionModes(String iEEE11iEncryptionModes) {
        IEEE11iEncryptionModes = iEEE11iEncryptionModes;
    }

    public String getIEEE11iAuthenticationMode() {
        return IEEE11iAuthenticationMode;
    }

    public void setIEEE11iAuthenticationMode(String iEEE11iAuthenticationMode) {
        IEEE11iAuthenticationMode = iEEE11iAuthenticationMode;
    }

    public Boolean getRadioEnabled() {
        return RadioEnabled;
    }

    public void setRadioEnabled(Boolean radioEnabled) {
        RadioEnabled = radioEnabled;
    }

}
