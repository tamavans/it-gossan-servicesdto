package es.gossan.services.dto.paymefy;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
 */
@Deprecated
public class ResponseDTO {
    private Integer code;
    private Integer transactionId;
    private String message;

    public ResponseDTO() {

    }

    @JsonProperty("Code")
    public final Integer getCode() {
        return code;
    }

    @JsonProperty("Code")
    public final void setCode(Integer code) {
        this.code = code;
    }

    @JsonProperty("TransactionId")
    public final Integer getTransactionId() {
        return transactionId;
    }

    @JsonProperty("TransactionId")
    public final void setTransactionId(Integer transactionId) {
        this.transactionId = transactionId;
    }

    public final String getMessage() {
        return message;
    }

    public final void setMessage(String message) {
        this.message = message;
    }
}
