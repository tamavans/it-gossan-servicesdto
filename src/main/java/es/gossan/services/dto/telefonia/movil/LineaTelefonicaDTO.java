package es.gossan.services.dto.telefonia.movil;

import java.util.Date;
import java.util.List;

public class LineaTelefonicaDTO {
    // código de la línea
    private String cod;
    // tipo de línea
    private String tipo;
    // Teléfono de la línea.
    private String telefono;
    // NIF del cliente.
    private String nif;
    // ICC de la tarjeta SIM (Sin digito de control).
    private String icc;
    // Dígito de control de la tarjeta SIM.
    private Integer digitoControl;
    // Teléfono asociado a la nueva línea.
    private String telefonoAsociado;
    // Código de reserva devuelto por getPoolMsisdn.
    private Integer codigoReserva;
    // MM: identificador del cliente
    private String referenciaCliente;
    // cliente_final Nombre del cliente de la línea.
    private String clienteFinal;
    // Dni/Cif/Nie del cliente propietario de la línea.
    private String fiscalId;
    // Tipo de cliente propietario de la línea.
    private String suscriberType;
    // MM: puk
    private String puk;
    // Listado(Array) de todas las tarifas que ha tenido la línea.
    private List<TarifaTelefoniaDTO> tarifas;
    // fecha_alta Fecha de alta de la línea.
    private String fechaAlta;
    // alerta_facturacion Alerta de facturación de la línea.
    private List<String> alertaFacturacion;
    // Línea activa o no activa.
    private String activo;
    // Listado(Array) de los bonos asociados a la línea
    private List<BonoDTO> bonos;
    // Con este parámetro a ‘S’, la función devolverá como resultado el número de solicitud insertado.
    private String responseNsolicitud;

    private Date fecIntro;

    private String siglaTarifa;

    private String estado;
    // MM: subestado portabilidades
    private String subEstado;
    // MM: id estado portabilidad
    private String idEstado;
    // MM: id sub estado portabilidad
    private String idSubEstado;

    private List<String> observaciones;
    private String fechaVentanaCambio;

    private String modalidadActual;
    private String icc_origen;
    private String typeIccid;
    private String dc_origen;

    // extras modificacion alta.
    private List<DocumentoTelefoniaDTO> documentos;

    private Boolean solicitud = null;

    private List<BonoDTO> bonosVoz = null;
    private List<BonoDTO> bonosDatos = null;

    // MM: Operador donante
    private String operadorDonante;
    // MM: titular de la línea
    private ClienteTelfoniaDTO titular;

    // MM: fechas para filtrar
    private Date fecDesde;
    // MM: fechas para filtrar ∫
    private Date fecHasta;

    public enum TIPO_ALTA {
        ALTA, PORTABILIDAD, CAMBIO_TITULAR
    }

    private TIPO_ALTA tipoAlta;

    public LineaTelefonicaDTO() {
    }

    public LineaTelefonicaDTO(String nif) {
        this(nif, null);
    }

    public LineaTelefonicaDTO(String nif, String telefono) {
        this.nif = nif;
        this.telefono = telefono;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getClienteFinal() {
        return clienteFinal;
    }

    public void setClienteFinal(String clienteFinal) {
        this.clienteFinal = clienteFinal;
    }

    public String getFiscalId() {
        return fiscalId;
    }

    public void setFiscalId(String fiscalId) {
        this.fiscalId = fiscalId;
    }

    public String getSuscriberType() {
        return suscriberType;
    }

    public void setSuscriberType(String suscriberType) {
        this.suscriberType = suscriberType;
    }

    public String getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(String fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public List<String> getAlertaFacturacion() {
        return alertaFacturacion;
    }

    public void setAlertaFacturacion(List<String> alertaFacturacion) {
        this.alertaFacturacion = alertaFacturacion;
    }

    public String getActivo() {
        return activo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getIcc() {
        return icc;
    }

    public void setIcc(String icc) {
        this.icc = icc;
    }

    public Integer getDigitoControl() {
        return digitoControl;
    }

    public void setDigitoControl(Integer digitoControl) {
        this.digitoControl = digitoControl;
    }

    public String getTelefonoAsociado() {
        return telefonoAsociado;
    }

    public void setTelefonoAsociado(String telefonoAsociado) {
        this.telefonoAsociado = telefonoAsociado;
    }

    public Integer getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(Integer codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public String getResponseNsolicitud() {
        return responseNsolicitud;
    }

    public void setResponseNsolicitud(String responseNsolicitud) {
        this.responseNsolicitud = responseNsolicitud;
    }

    public TIPO_ALTA getTipoAlta() {
        return tipoAlta;
    }

    public void setTipoAlta(TIPO_ALTA tipoAlta) {
        this.tipoAlta = tipoAlta;
    }

    public List<DocumentoTelefoniaDTO> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<DocumentoTelefoniaDTO> documentos) {
        this.documentos = documentos;
    }

    public String getCod() {
        return cod;
    }

    public void setCod(String cod) {
        this.cod = cod;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<String> getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(List<String> observaciones) {
        this.observaciones = observaciones;
    }

    public String getFechaVentanaCambio() {
        return fechaVentanaCambio;
    }

    public void setFechaVentanaCambio(String fechaVentanaCambio) {
        this.fechaVentanaCambio = fechaVentanaCambio;
    }

    public String getSiglaTarifa() {
        return siglaTarifa;
    }

    public void setSiglaTarifa(String siglaTarifa) {
        this.siglaTarifa = siglaTarifa;
    }

    public String getModalidadActual() {
        return modalidadActual;
    }

    public void setModalidadActual(String modalidadActual) {
        this.modalidadActual = modalidadActual;
    }

    public String getIcc_origen() {
        return icc_origen;
    }

    public void setIcc_origen(String icc_origen) {
        this.icc_origen = icc_origen;
    }

    public String getDc_origen() {
        return dc_origen;
    }

    public void setDc_origen(String dc_origen) {
        this.dc_origen = dc_origen;
    }

    public Boolean getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(Boolean solicitud) {
        this.solicitud = solicitud;
    }

    public Date getFecIntro() {
        return fecIntro;
    }

    public void setFecIntro(Date fecIntro) {
        this.fecIntro = fecIntro;
    }

    public List<TarifaTelefoniaDTO> getTarifas() {
        return tarifas;
    }

    public void setTarifas(List<TarifaTelefoniaDTO> tarifas) {
        this.tarifas = tarifas;
    }

    public List<BonoDTO> getBonos() {
        return bonos;
    }

    public void setBonos(List<BonoDTO> bonos) {
        this.bonos = bonos;
    }

    public List<BonoDTO> getBonosVoz() {
        return bonosVoz;
    }

    public void setBonosVoz(List<BonoDTO> bonosVoz) {
        this.bonosVoz = bonosVoz;
    }

    public List<BonoDTO> getBonosDatos() {
        return bonosDatos;
    }

    public void setBonosDatos(List<BonoDTO> bonosDatos) {
        this.bonosDatos = bonosDatos;
    }

    public String getReferenciaCliente() {
        return referenciaCliente;
    }

    public void setReferenciaCliente(String referenciaCliente) {
        this.referenciaCliente = referenciaCliente;
    }

    public String getPuk() {
        return puk;
    }

    public void setPuk(String puk) {
        this.puk = puk;
    }

    public String getTypeIccid() {
        return typeIccid;
    }

    public void setTypeIccid(String typeIccid) {
        this.typeIccid = typeIccid;
    }

    public ClienteTelfoniaDTO getTitular() {
        return titular;
    }

    public void setTitular(ClienteTelfoniaDTO titular) {
        this.titular = titular;
    }

    public String getOperadorDonante() {
        return operadorDonante;
    }

    public void setOperadorDonante(String operadorDonante) {
        this.operadorDonante = operadorDonante;
    }

    public Date getFecDesde() {
        return fecDesde;
    }

    public void setFecDesde(Date fecDesde) {
        this.fecDesde = fecDesde;
    }

    public Date getFecHasta() {
        return fecHasta;
    }

    public void setFecHasta(Date fecHasta) {
        this.fecHasta = fecHasta;
    }

    public String getSubEstado() {
        return subEstado;
    }

    public void setSubEstado(String subEstado) {
        this.subEstado = subEstado;
    }

    public String getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(String idEstado) {
        this.idEstado = idEstado;
    }

    public String getIdSubEstado() {
        return idSubEstado;
    }

    public void setIdSubEstado(String idSubEstado) {
        this.idSubEstado = idSubEstado;
    }

}
