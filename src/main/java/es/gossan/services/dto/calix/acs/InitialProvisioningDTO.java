package es.gossan.services.dto.calix.acs;

public class InitialProvisioningDTO {

    private WANPPPConnectionDTO WANPPPConnection;
    private WLANConfiguration WLANConfiguration;

    public InitialProvisioningDTO() {
    }

    public WANPPPConnectionDTO getWANPPPConnection() {
        return WANPPPConnection;
    }

    public void setWANPPPConnection(WANPPPConnectionDTO wANPPPConnection) {
        WANPPPConnection = wANPPPConnection;
    }

    public WLANConfiguration getWLANConfiguration() {
        return WLANConfiguration;
    }

    public void setWLANConfiguration(WLANConfiguration wLANConfiguration) {
        WLANConfiguration = wLANConfiguration;
    }

}
