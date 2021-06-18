package es.gossan.services.dto.calix.acs;

public class LineSettingDTO {

    private String Enable; // Disabled Enabled
    private SIPSettingDTO SIP;
    private CallingFeaturesDTO CallingFeatures;
    private VoiceProcessingDTO VoiceProcessing;
    private H248SettingDTO X_000631_H248;
    private MGCPDTO MGCP;
    private TdmGwDTO X_000631_TdmGw;

    public LineSettingDTO() {
    }

    public String getEnable() {
        return Enable;
    }

    public void setEnable(String enable) {
        Enable = enable;
    }

    public SIPSettingDTO getSIP() {
        return SIP;
    }

    public void setSIP(SIPSettingDTO sIP) {
        SIP = sIP;
    }

    public CallingFeaturesDTO getCallingFeatures() {
        return CallingFeatures;
    }

    public void setCallingFeatures(CallingFeaturesDTO callingFeatures) {
        CallingFeatures = callingFeatures;
    }

    public VoiceProcessingDTO getVoiceProcessing() {
        return VoiceProcessing;
    }

    public void setVoiceProcessing(VoiceProcessingDTO voiceProcessing) {
        VoiceProcessing = voiceProcessing;
    }

    public H248SettingDTO getX_000631_H248() {
        return X_000631_H248;
    }

    public void setX_000631_H248(H248SettingDTO x_000631_H248) {
        X_000631_H248 = x_000631_H248;
    }

    public MGCPDTO getMGCP() {
        return MGCP;
    }

    public void setMGCP(MGCPDTO mGCP) {
        MGCP = mGCP;
    }

    public TdmGwDTO getX_000631_TdmGw() {
        return X_000631_TdmGw;
    }

    public void setX_000631_TdmGw(TdmGwDTO x_000631_TdmGw) {
        X_000631_TdmGw = x_000631_TdmGw;
    }

}
