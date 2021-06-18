package es.gossan.services.dto.telefonia.fijo;

public class AltaLineaFijaAireDTO {

    // PBX String Si PBX donde desea insertar la portabilidad. Ej:PBX000000
    private String pbx;

    // Tarifa String No Tarifa plana asociada a la portabilidad ***
    private String tarifa;

    // Tipo_portabilidad String Si Código del tipo portabilidad ***
    private String tipoPortabilidad;

    // Tipo_cliente String Si Código del tipo de cliente ***
    private String tipoCliente;

    // Tipo_documento String Si Código del tipo de documento ***
    private String tipoDocumento;

    // Nombre_titular String Si Nombre del titular
    private String titular;

    // Nif_cif String Si Documento del titular
    private String dni;

    // Dirección String Si Dirección
    private String direccion;

    // Provincia String Si Provincia
    private String provincia;

    // Poblacion String Si Población
    private String poblacion;

    // Codigo_postal String Si Tipo de vía
    private String cp;

    // Teléfono String Si Teléfono
    private String telefono;

    // Operador_donante String Si Operador donante
    private String operadorDonante;

    // Factura String No Contenido del fichero factura codificado.
    private String ficheroFactura;

    // Factura_name String No Nombre del fichero factura.
    private String nombreFicheroFactura;

    // DNI String No Contenido del fichero DNI codificado.
    private String ficheroDNI;

    // Dni_name String No Nombre del fichero DNI.
    private String nombreFicheroDNI;

    // Otro String No Contenido del fichero otro codificado.
    private String otroFichero;

    // Otro_name String No Nombre del fichero otro.
    private String nombreOtroFichero;

    public AltaLineaFijaAireDTO() {
    }

    public String getPbx() {
        return pbx;
    }

    public void setPbx(String pbx) {
        this.pbx = pbx;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

    public String getTipoPortabilidad() {
        return tipoPortabilidad;
    }

    public void setTipoPortabilidad(String tipoPortabilidad) {
        this.tipoPortabilidad = tipoPortabilidad;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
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

    public String getCp() {
        return cp;
    }

    public void setCp(String cp) {
        this.cp = cp;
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

    public String getFicheroFactura() {
        return ficheroFactura;
    }

    public void setFicheroFactura(String ficheroFactura) {
        this.ficheroFactura = ficheroFactura;
    }

    public String getNombreFicheroFactura() {
        return nombreFicheroFactura;
    }

    public void setNombreFicheroFactura(String nombreFicheroFactura) {
        this.nombreFicheroFactura = nombreFicheroFactura;
    }

    public String getFicheroDNI() {
        return ficheroDNI;
    }

    public void setFicheroDNI(String ficheroDNI) {
        this.ficheroDNI = ficheroDNI;
    }

    public String getNombreFicheroDNI() {
        return nombreFicheroDNI;
    }

    public void setNombreFicheroDNI(String nombreFicheroDNI) {
        this.nombreFicheroDNI = nombreFicheroDNI;
    }

    public String getOtroFichero() {
        return otroFichero;
    }

    public void setOtroFichero(String otroFichero) {
        this.otroFichero = otroFichero;
    }

    public String getNombreOtroFichero() {
        return nombreOtroFichero;
    }

    public void setNombreOtroFichero(String nombreOtroFichero) {
        this.nombreOtroFichero = nombreOtroFichero;
    }

}
