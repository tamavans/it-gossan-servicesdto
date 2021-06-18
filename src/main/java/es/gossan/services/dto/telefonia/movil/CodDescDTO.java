package es.gossan.services.dto.telefonia.movil;

public class CodDescDTO {

    private String id;
    private String desc;

    public CodDescDTO() {
    }

    public CodDescDTO(String id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

}
