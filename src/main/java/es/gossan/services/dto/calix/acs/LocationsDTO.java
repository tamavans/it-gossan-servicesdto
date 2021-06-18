package es.gossan.services.dto.calix.acs;

import java.util.List;

public class LocationsDTO {
    private List<String> devices;
    private String description;
    private DireccionDTO address;
    private List<ContactsDTO> contacts;
    private Boolean primary;

    public LocationsDTO() {
    }

    public List<String> getDevices() {
        return devices;
    }

    public void setDevices(List<String> devices) {
        this.devices = devices;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public DireccionDTO getAddress() {
        return address;
    }

    public void setAddress(DireccionDTO address) {
        this.address = address;
    }

    public List<ContactsDTO> getContacts() {
        return contacts;
    }

    public void setContacts(List<ContactsDTO> contacts) {
        this.contacts = contacts;
    }

    public Boolean getPrimary() {
        return primary;
    }

    public void setPrimary(Boolean primary) {
        this.primary = primary;
    }

}
