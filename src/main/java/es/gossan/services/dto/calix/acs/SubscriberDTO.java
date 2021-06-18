package es.gossan.services.dto.calix.acs;

import java.util.List;

public class SubscriberDTO {

    private String _id;
    private String customId;
    private String susbcriber; // 'Residential' or 'Business'
    private String name;
    private List<LocationsDTO> locations;
    private String createTime;

    public SubscriberDTO() {
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getCustomId() {
        return customId;
    }

    public void setCustomId(String customId) {
        this.customId = customId;
    }

    public String getSusbcriber() {
        return susbcriber;
    }

    public void setSusbcriber(String susbcriber) {
        this.susbcriber = susbcriber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<LocationsDTO> getLocations() {
        return locations;
    }

    public void setLocations(List<LocationsDTO> locations) {
        this.locations = locations;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

}
