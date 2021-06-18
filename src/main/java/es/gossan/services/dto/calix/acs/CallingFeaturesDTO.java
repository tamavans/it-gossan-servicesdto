package es.gossan.services.dto.calix.acs;

public class CallingFeaturesDTO {

    // Enable/Disable Caller ID
    private Boolean CallerIDEnable;
    // Enable/Disable Call Waiting.
    private Boolean CallWaitingEnable;
    // Enable/Disable Three-Way Calling.
    private Boolean X_000631_ThreewayCallingEnable;
    // Enable/disable Message Waiting Indicator
    private Boolean MWIEnable;
    // Enables/Disables direct connect such as hot/warm line feature.
    private Boolean X_000631_DirectConnectEnable;

    /*
     * Stores the Hot/Warm line number to be used if the direct connect feature is enabled. If “X_000631_DirectConnectEnable” is set to true, this
     * field must contain a valid phone number.
     */
    private String X_000631_DirectConnectNumber;
    /*
     * Direct connect timer in seconds, 0 indicates hotline, none-zero indicates warm line. Valid Value Range: 0-35
     */
    private Integer X_000631_DirectConnectTimer;

    public CallingFeaturesDTO() {
    }

    public Boolean getCallerIDEnable() {
        return CallerIDEnable;
    }

    public void setCallerIDEnable(Boolean callerIDEnable) {
        CallerIDEnable = callerIDEnable;
    }

    public Boolean getCallWaitingEnable() {
        return CallWaitingEnable;
    }

    public void setCallWaitingEnable(Boolean callWaitingEnable) {
        CallWaitingEnable = callWaitingEnable;
    }

    public Boolean getX_000631_ThreewayCallingEnable() {
        return X_000631_ThreewayCallingEnable;
    }

    public void setX_000631_ThreewayCallingEnable(Boolean x_000631_ThreewayCallingEnable) {
        X_000631_ThreewayCallingEnable = x_000631_ThreewayCallingEnable;
    }

    public Boolean getMWIEnable() {
        return MWIEnable;
    }

    public void setMWIEnable(Boolean mWIEnable) {
        MWIEnable = mWIEnable;
    }

    public Boolean getX_000631_DirectConnectEnable() {
        return X_000631_DirectConnectEnable;
    }

    public void setX_000631_DirectConnectEnable(Boolean x_000631_DirectConnectEnable) {
        X_000631_DirectConnectEnable = x_000631_DirectConnectEnable;
    }

    public String getX_000631_DirectConnectNumber() {
        return X_000631_DirectConnectNumber;
    }

    public void setX_000631_DirectConnectNumber(String x_000631_DirectConnectNumber) {
        X_000631_DirectConnectNumber = x_000631_DirectConnectNumber;
    }

    public Integer getX_000631_DirectConnectTimer() {
        return X_000631_DirectConnectTimer;
    }

    public void setX_000631_DirectConnectTimer(Integer x_000631_DirectConnectTimer) {
        X_000631_DirectConnectTimer = x_000631_DirectConnectTimer;
    }

}
