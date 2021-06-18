package es.gossan.services.dto.telefonia.movil;

import java.util.List;

public class TarifaTelefoniaDTO {

    // AN: MM: Nombre de la tarifa.
    private String nombreTarifa;
    // MM: descripción
    private String descripcion;
    // AN: Siglas de la tarifa.
    private String siglas;
    // AN: importe_tarifa Importe de la tarifa.
    private String importeTarifa;
    // AN: importe_sms Importe de los sms de la tarifa.
    private String importeSMS;
    // AN: importe_establecimiento Importe del establecimiento de llamada de la tarifa.
    private String importeEstablecimiento;
    // AN: Minutos que contiene la tarifa.
    private String minutos;
    // AN: Megas que contiene la tarifa.
    private String megas;
    // AN: SMS que contiene la tarifa.
    private String sms;

    // tipo_cliente_final Tarifa para quien esta disponible.
    /*
     * tipo_cliente_final DESCRIPCIÓN ; 0 PARTICULAR ; 1 EMPRESA ; 4 TODOS
     */
    private String tipoClienteFinal;
    // AN: Tipo de la tarifa (V=VOZ / D=DATOS / T=AMBOS)
    private String tipo;

    private String estado;

    private String fechaBaja;
    private String fechaAlta;

    // MM:
    private List<BonoDTO> bonosDefecto;
    // MM:
    private List<BonoDTO> bonosOpcionales;
    // MM:
    private List<BonoDTO> bonosVoz;
    // MM:
    private List<BonoDTO> bonosSMS;
    // MM:
    private List<BonoDTO> bonosDAT;
    // MM:
    private List<BonoDTO> bonosComp;

    public TarifaTelefoniaDTO() {
    }

    public TarifaTelefoniaDTO(String nombreTarifa) {
        this.nombreTarifa = nombreTarifa;
    }

    public String getNombreTarifa() {
        return nombreTarifa;
    }

    public void setNombreTarifa(String nombreTarifa) {
        this.nombreTarifa = nombreTarifa;
    }

    public String getSiglas() {
        return siglas;
    }

    public void setSiglas(String siglas) {
        this.siglas = siglas;
    }

    public String getImporteTarifa() {
        return importeTarifa;
    }

    public void setImporteTarifa(String importeTarifa) {
        this.importeTarifa = importeTarifa;
    }

    public String getImporteSMS() {
        return importeSMS;
    }

    public void setImporteSMS(String importeSMS) {
        this.importeSMS = importeSMS;
    }

    public String getImporteEstablecimiento() {
        return importeEstablecimiento;
    }

    public void setImporteEstablecimiento(String importeEstablecimiento) {
        this.importeEstablecimiento = importeEstablecimiento;
    }

    public String getMinutos() {
        return minutos;
    }

    public void setMinutos(String minutos) {
        this.minutos = minutos;
    }

    public String getMegas() {
        return megas;
    }

    public void setMegas(String megas) {
        this.megas = megas;
    }

    public String getSms() {
        return sms;
    }

    public void setSms(String sms) {
        this.sms = sms;
    }

    public String getTipoClienteFinal() {
        return tipoClienteFinal;
    }

    public void setTipoClienteFinal(String tipoClienteFinal) {
        this.tipoClienteFinal = tipoClienteFinal;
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

    public String getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(String fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public String getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(String fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<BonoDTO> getBonosDefecto() {
        return bonosDefecto;
    }

    public void setBonosDefecto(List<BonoDTO> bonosDefecto) {
        this.bonosDefecto = bonosDefecto;
    }

    public List<BonoDTO> getBonosOpcionales() {
        return bonosOpcionales;
    }

    public void setBonosOpcionales(List<BonoDTO> bonosOpcionales) {
        this.bonosOpcionales = bonosOpcionales;
    }

    public List<BonoDTO> getBonosVoz() {
        return bonosVoz;
    }

    public void setBonosVoz(List<BonoDTO> bonosVoz) {
        this.bonosVoz = bonosVoz;
    }

    public List<BonoDTO> getBonosSMS() {
        return bonosSMS;
    }

    public void setBonosSMS(List<BonoDTO> bonosSMS) {
        this.bonosSMS = bonosSMS;
    }

    public List<BonoDTO> getBonosDAT() {
        return bonosDAT;
    }

    public void setBonosDAT(List<BonoDTO> bonosDAT) {
        this.bonosDAT = bonosDAT;
    }

    public List<BonoDTO> getBonosComp() {
        return bonosComp;
    }

    public void setBonosComp(List<BonoDTO> bonosComp) {
        this.bonosComp = bonosComp;
    }

}
