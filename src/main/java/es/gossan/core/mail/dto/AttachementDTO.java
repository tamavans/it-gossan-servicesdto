package es.gossan.core.mail.dto;

import java.io.InputStream;

public class AttachementDTO {

    private String name;
    private InputStream stream;

    public AttachementDTO() {
        this(null, null);
    }

    public AttachementDTO(String name, InputStream is) {
        this.name = name;
        this.stream = is;
    }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name
     *            the name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return the stream
     */
    public InputStream getStream() {
        return stream;
    }

    /**
     * @param stream
     *            the stream to set
     */
    public void setStream(InputStream stream) {
        this.stream = stream;
    }

}
