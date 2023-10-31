package es.gossan.services.dto.paymefy;

/**
 * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
 */
@Deprecated
public class TokenDTO {
    private String token_type;
    private Integer expires_in;
    private String access_token;

    public TokenDTO() {

    }

    public final String getToken_type() {
        return token_type;
    }

    public final void setToken_type(String token_type) {
        this.token_type = token_type;
    }

    public final Integer getExpires_in() {
        return expires_in;
    }

    public final void setExpires_in(Integer expires_in) {
        this.expires_in = expires_in;
    }

    public final String getAccess_token() {
        return access_token;
    }

    public final void setAccess_token(String access_token) {
        this.access_token = access_token;
    }
}
