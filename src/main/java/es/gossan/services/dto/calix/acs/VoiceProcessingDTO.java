package es.gossan.services.dto.calix.acs;

public class VoiceProcessingDTO {

    /*
     * Gain in 0.1 dB to apply to the received voice signal after decoding. Must be in the range between -120 (-12dB) and 60 (6dB).
     */
    private Integer ReceiveGain;
    /*
     * Gain in 01.dB to apply to the transmitted voice signal prior to encoding. Must be in the range between -120 (-12dB) and 60 (6dB).
     */
    private Integer TransmitGain;

    public VoiceProcessingDTO() {
    }

    public Integer getReceiveGain() {
        return ReceiveGain;
    }

    public void setReceiveGain(Integer receiveGain) {
        ReceiveGain = receiveGain;
    }

    public Integer getTransmitGain() {
        return TransmitGain;
    }

    public void setTransmitGain(Integer transmitGain) {
        TransmitGain = transmitGain;
    }

}
