package es.gossan.services.dto.calix.acs;

public class TdmGwDTO {

    /*
     * Identify the line when using TDM gateway signaling. For example “N1-1-IG1-1”
     */
    private String Crv;

    public TdmGwDTO() {
    }

    public String getCrv() {
        return Crv;
    }

    public void setCrv(String crv) {
        Crv = crv;
    }

}
