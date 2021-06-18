package es.gossan.services.dto.krillws;

import java.io.Serializable;
import java.util.List;

public class KrillCPEDTO implements Serializable {

    /**
     * serialuid
     */
    private static final long serialVersionUID = 35160265349026044L;
    private CPEDTO cpe;
    private List<PotsDTO> potses;

    public KrillCPEDTO() {
    }

    public CPEDTO getCpe() {
        return cpe;
    }

    public void setCpe(CPEDTO cpe) {
        this.cpe = cpe;
    }

    public List<PotsDTO> getPotses() {
        return potses;
    }

    public void setPotses(List<PotsDTO> potses) {
        this.potses = potses;
    }

}
