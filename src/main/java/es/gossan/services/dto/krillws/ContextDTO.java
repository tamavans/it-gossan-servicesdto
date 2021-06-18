package es.gossan.services.dto.krillws;

import java.io.Serializable;

public class ContextDTO implements Serializable {

    /**
     * serial uid
     */
    private static final long serialVersionUID = -1962122846955133184L;

    private Long id;
    private String name;

    public ContextDTO() {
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

}
