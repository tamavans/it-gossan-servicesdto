package es.gossan.services.dto.calix.acs;

public class DeviceDTO {

    private String _id;
    private String manufacturer;
    private String manufacturerOUI;
    private String productClass;
    private String serialNumber;
    private String hardwareVersion;
    private String softwareVersion;
    private String createTime;
    private InitialProvisioningDTO initialProvisioning;

    private String modelName;
    private String registrationId;
    private String macAddress;
    private int periodicInformInterval;
    private String opMode;
    private String ipAddress;
    private int changeCounter;
    private String defaultGateway;
    private String subnetMask;
    private String wanAccessType;
    private String provRecordStatus;
    private String lastInformTime;
    private String hardwareSerialNumber;

    public DeviceDTO() {
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getManufacturerOUI() {
        return manufacturerOUI;
    }

    public void setManufacturerOUI(String manufacturerOUI) {
        this.manufacturerOUI = manufacturerOUI;
    }

    public String getProductClass() {
        return productClass;
    }

    public void setProductClass(String productClass) {
        this.productClass = productClass;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getHardwareVersion() {
        return hardwareVersion;
    }

    public void setHardwareVersion(String hardwareVersion) {
        this.hardwareVersion = hardwareVersion;
    }

    public String getSoftwareVersion() {
        return softwareVersion;
    }

    public void setSoftwareVersion(String softwareVersion) {
        this.softwareVersion = softwareVersion;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public InitialProvisioningDTO getInitialProvisioning() {
        return initialProvisioning;
    }

    public void setInitialProvisioning(InitialProvisioningDTO initialProvisioning) {
        this.initialProvisioning = initialProvisioning;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public String getMacAddress() {
        return macAddress;
    }

    public void setMacAddress(String macAddress) {
        this.macAddress = macAddress;
    }

    public int getPeriodicInformInterval() {
        return periodicInformInterval;
    }

    public void setPeriodicInformInterval(int periodicInformInterval) {
        this.periodicInformInterval = periodicInformInterval;
    }

    public String getOpMode() {
        return opMode;
    }

    public void setOpMode(String opMode) {
        this.opMode = opMode;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public int getChangeCounter() {
        return changeCounter;
    }

    public void setChangeCounter(int changeCounter) {
        this.changeCounter = changeCounter;
    }

    public String getDefaultGateway() {
        return defaultGateway;
    }

    public void setDefaultGateway(String defaultGateway) {
        this.defaultGateway = defaultGateway;
    }

    public String getSubnetMask() {
        return subnetMask;
    }

    public void setSubnetMask(String subnetMask) {
        this.subnetMask = subnetMask;
    }

    public String getWanAccessType() {
        return wanAccessType;
    }

    public void setWanAccessType(String wanAccessType) {
        this.wanAccessType = wanAccessType;
    }

    public String getProvRecordStatus() {
        return provRecordStatus;
    }

    public void setProvRecordStatus(String provRecordStatus) {
        this.provRecordStatus = provRecordStatus;
    }

    public String getLastInformTime() {
        return lastInformTime;
    }

    public void setLastInformTime(String lastInformTime) {
        this.lastInformTime = lastInformTime;
    }

    public String getHardwareSerialNumber() {
        return hardwareSerialNumber;
    }

    public void setHardwareSerialNumber(String hardwareSerialNumber) {
        this.hardwareSerialNumber = hardwareSerialNumber;
    }

}
