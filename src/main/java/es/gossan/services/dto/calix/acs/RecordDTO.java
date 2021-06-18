package es.gossan.services.dto.calix.acs;

public class RecordDTO {
    private String _id;
    private String subscriberId;
    private String deviceId;
    private String opMode;
    private DataServiceDTO data;
    private EnableServiceDTO video;
    private VoiceServiceDTO voice;
    private WLANConfiguration wifi;

    public RecordDTO() {
    }

    public String get_id() {
        return _id;
    }

    public void set_id(String _id) {
        this._id = _id;
    }

    public String getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getOpMode() {
        return opMode;
    }

    public void setOpMode(String opMode) {
        this.opMode = opMode;
    }

    public DataServiceDTO getData() {
        return data;
    }

    public void setData(DataServiceDTO data) {
        this.data = data;
    }

    public EnableServiceDTO getVideo() {
        return video;
    }

    public void setVideo(EnableServiceDTO video) {
        this.video = video;
    }

    public VoiceServiceDTO getVoice() {
        return voice;
    }

    public void setVoice(VoiceServiceDTO voice) {
        this.voice = voice;
    }

    public WLANConfiguration getWifi() {
        return wifi;
    }

    public void setWifi(WLANConfiguration wifi) {
        this.wifi = wifi;
    }

}
