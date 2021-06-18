package es.gossan.services.dto.krillws;

import java.io.Serializable;

public class TVProfileDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -1962122846955133184L;

    private String string;
    private String label;

    public TVProfileDTO() {
    }

    public String getString() {
        return string;
    }

    public void setString(String string) {
        this.string = string;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

}
