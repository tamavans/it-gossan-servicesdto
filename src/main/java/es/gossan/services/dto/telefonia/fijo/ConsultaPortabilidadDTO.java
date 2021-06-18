package es.gossan.services.dto.telefonia.fijo;

public class ConsultaPortabilidadDTO {
    // Cod Código de solicitud de la AMLT
    private String id;

    // Fecha_inserccion Fecha insercción AMLT
    private String fecha;

    // Nombre_titular Nombre del titular de la línea
    private String titular;

    // Dirección Dirección
    private String direccion;

    // Provincia Provincia
    private String provincia;

    // Poblacion Población
    private String poblacion;

    // Codigo_postal Código Postal
    private String codigoPostal;

    // Teléfono Teléfono
    private String telefono;

    // Operador_donante Operador donante
    private String operadorDonante;

    // Operador_receptor Operador receptor
    private String operadorReceptor;

    // Pbx PBX a la que pertenece la portabilidad
    private String PBX;

    // Tarifa Tarifa que tiene asignada la portabilidad, si la hubiera.
    private String tarifa;

    public ConsultaPortabilidadDTO() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getPoblacion() {
        return poblacion;
    }

    public void setPoblacion(String poblacion) {
        this.poblacion = poblacion;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getOperadorDonante() {
        return operadorDonante;
    }

    public void setOperadorDonante(String operadorDonante) {
        this.operadorDonante = operadorDonante;
    }

    public String getOperadorReceptor() {
        return operadorReceptor;
    }

    public void setOperadorReceptor(String operadorReceptor) {
        this.operadorReceptor = operadorReceptor;
    }

    public String getPBX() {
        return PBX;
    }

    public void setPBX(String pBX) {
        PBX = pBX;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

}
