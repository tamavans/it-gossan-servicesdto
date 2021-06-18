package es.gossan.services.dto.calix.acs;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineConfigDTO {

    @JsonProperty(value = "1")
    private LineSettingDTO uno;
    @JsonProperty(value = "2")
    private LineSettingDTO dos;

    public LineSettingDTO getUno() {
        return uno;
    }

    public void setUno(LineSettingDTO uno) {
        this.uno = uno;
    }

    public LineSettingDTO getDos() {
        return dos;
    }

    public void setDos(LineSettingDTO dos) {
        this.dos = dos;
    }
}
