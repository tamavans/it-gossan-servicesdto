package es.gossan.services.dto.krillws;

import java.io.Serializable;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class CPEDTO implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 7675574326420700695L;

    private Long id;
    private Long customer;
    private Long customerid;
    private String tech;
    private String mac;
    private String mtamac;
    private String model;
    private String modelid;
    private String sn;
    private String dsn;
    private String profile;
    private String profileid;
    private boolean active;
    private boolean access;
    private String line_profile;
    private String tv_profile;
    private String address_profile;
    private String latitude;
    private String longitude;
    private String notes;
    private String topology;
    private boolean external_voip;
    private boolean probe;
    private boolean enable_notifications;
    private String pppoe_username;
    private String pppoe_password;
    private String fixed_address;
    private String wifi_ssid;
    private String wifi_password;
    private String created;
    private String updated;
    private String address;
    private String city;
    private String postalcode;
    private String country;
    // -
    // @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSXXX", timezone = "Europe/Madrid")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd", timezone = "Europe/Madrid")
    private Date expiration_date;

    public CPEDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomer() {
        return customer;
    }

    public void setCustomer(Long customer) {
        this.customer = customer;
    }

    public Long getCustomerid() {
        return customerid;
    }

    public void setCustomerid(Long customerid) {
        this.customerid = customerid;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    public String getMac() {
        return mac;
    }

    public void setMac(String mac) {
        this.mac = mac;
    }

    public String getMtamac() {
        return mtamac;
    }

    public void setMtamac(String mtamac) {
        this.mtamac = mtamac;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getModelid() {
        return modelid;
    }

    public void setModelid(String modelid) {
        this.modelid = modelid;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public String getDsn() {
        return dsn;
    }

    public void setDsn(String dsn) {
        this.dsn = dsn;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public String getProfileid() {
        return profileid;
    }

    public void setProfileid(String profileid) {
        this.profileid = profileid;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isAccess() {
        return access;
    }

    public void setAccess(boolean access) {
        this.access = access;
    }

    public String getLine_profile() {
        return line_profile;
    }

    public void setLine_profile(String line_profile) {
        this.line_profile = line_profile;
    }

    public String getTv_profile() {
        return tv_profile;
    }

    public void setTv_profile(String tv_profile) {
        this.tv_profile = tv_profile;
    }

    public String getAddress_profile() {
        return address_profile;
    }

    public void setAddress_profile(String address_profile) {
        this.address_profile = address_profile;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getTopology() {
        return topology;
    }

    public void setTopology(String topology) {
        this.topology = topology;
    }

    public boolean isExternal_voip() {
        return external_voip;
    }

    public void setExternal_voip(boolean external_voip) {
        this.external_voip = external_voip;
    }

    public boolean isProbe() {
        return probe;
    }

    public void setProbe(boolean probe) {
        this.probe = probe;
    }

    public boolean isEnable_notifications() {
        return enable_notifications;
    }

    public void setEnable_notifications(boolean enable_notifications) {
        this.enable_notifications = enable_notifications;
    }

    public String getPppoe_username() {
        return pppoe_username;
    }

    public void setPppoe_username(String pppoe_username) {
        this.pppoe_username = pppoe_username;
    }

    public String getPppoe_password() {
        return pppoe_password;
    }

    public void setPppoe_password(String pppoe_password) {
        this.pppoe_password = pppoe_password;
    }

    public String getFixed_address() {
        return fixed_address;
    }

    public void setFixed_address(String fixed_address) {
        this.fixed_address = fixed_address;
    }

    public String getWifi_ssid() {
        return wifi_ssid;
    }

    public void setWifi_ssid(String wifi_ssid) {
        this.wifi_ssid = wifi_ssid;
    }

    public String getWifi_password() {
        return wifi_password;
    }

    public void setWifi_password(String wifi_password) {
        this.wifi_password = wifi_password;
    }

    public String getCreated() {
        return created;
    }

    public void setCreated(String created) {
        this.created = created;
    }

    public String getUpdated() {
        return updated;
    }

    public void setUpdated(String updated) {
        this.updated = updated;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPostalcode() {
        return postalcode;
    }

    public void setPostalcode(String postalcode) {
        this.postalcode = postalcode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Date getExpiration_date() {
        return expiration_date;
    }

    public void setExpiration_date(Date expiration_date) {
        this.expiration_date = expiration_date;
    }

}
