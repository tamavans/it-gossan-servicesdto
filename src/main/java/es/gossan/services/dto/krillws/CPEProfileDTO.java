package es.gossan.services.dto.krillws;

import java.io.Serializable;

public class CPEProfileDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = 8921875870170143481L;

    private Long id;
    private String name;
    private String tech;
    private boolean access;
    private String downstream;
    private String upstream;
    private String label;

    public CPEProfileDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    public boolean isAccess() {
        return access;
    }

    public void setAccess(boolean access) {
        this.access = access;
    }

    public String getDownstream() {
        return downstream;
    }

    public void setDownstream(String downstream) {
        this.downstream = downstream;
    }

    public String getUpstream() {
        return upstream;
    }

    public void setUpstream(String upstream) {
        this.upstream = upstream;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

}
