package es.gossan.services.dto.paymefy;

/**
 * @deprecated Cuando Parlem deje de usar la versión legacy de Paymefy se puede eliminar
 */
@Deprecated
public class AutenticacionRequestDTO {
    private String grant_type;
    private String client_id;
    private String client_secret;
    private String scope;

    public AutenticacionRequestDTO() {
        this.grant_type = "client_credentials";
        this.scope = "integration";
    }

    public final String getGrant_type() {
        return grant_type;
    }

    public final void setGrant_type(String grant_type) {
        this.grant_type = grant_type;
    }

    public final String getClient_id() {
        return client_id;
    }

    public final void setClient_id(String client_id) {
        this.client_id = client_id;
    }

    public final String getClient_secret() {
        return client_secret;
    }

    public final void setCliente_secret(String client_secret) {
        this.client_secret = client_secret;
    }

    public final String getScope() {
        return scope;
    }

    public final void setScope(String scope) {
        this.scope = scope;
    }
}
