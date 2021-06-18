package es.gossan.services.dto.krillws;

import java.io.Serializable;

public class CPEModelDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -2562422296253286745L;

    private boolean tr069;
    private String vendor;
    private boolean is_router;
    private String tech;
    private Integer pots;
    private String id;
    private Integer docsis_version;
    private String label;
    private Integer catv;

    public CPEModelDTO() {
    }

    public boolean isTr069() {
        return tr069;
    }

    public void setTr069(boolean tr069) {
        this.tr069 = tr069;
    }

    public String getVendor() {
        return vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public boolean isIs_router() {
        return is_router;
    }

    public void setIs_router(boolean is_router) {
        this.is_router = is_router;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    public Integer getPots() {
        return pots;
    }

    public void setPots(Integer pots) {
        this.pots = pots;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getDocsis_version() {
        return docsis_version;
    }

    public void setDocsis_version(Integer docsis_version) {
        this.docsis_version = docsis_version;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Integer getCatv() {
        return catv;
    }

    public void setCatv(Integer catv) {
        this.catv = catv;
    }

}
