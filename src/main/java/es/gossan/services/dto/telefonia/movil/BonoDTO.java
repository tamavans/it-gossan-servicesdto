package es.gossan.services.dto.telefonia.movil;

public class BonoDTO {

    private String id; // String Identificador del bono necesario para asignarlo a solicitudes/líneas.
    private String nombre; // String Nombre del bono.
    private Integer min; // Int Minutos incluidos en el bono.
    private Float gb; // Float Datos (en GB) incluidos en el bono.
    private Float pvp; // Float Precio del bono (SIN IVA)
    private String descripcion; // Text Descripción del bono.
    private String autorrenovable; // Char(1) Especifica si el bono se autor renueva mes a mes o no.
    private String tarifa; // tarifa a la que pertenece el bono - solo para buscar los bonos
    private String tipoBono; // tipo_bono; // String Tipo de bono. ***
    private String tarifaBasica; // tarifa_basica; // Char(1) Bonos pertenecientes a la tarifa básica. ***
    private String estado; // String Estado del bono.

    public BonoDTO() {
    }

    public BonoDTO(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getMin() {
        return min;
    }

    public void setMin(Integer min) {
        this.min = min;
    }

    public Float getGb() {
        return gb;
    }

    public void setGb(Float gb) {
        this.gb = gb;
    }

    public Float getPvp() {
        return pvp;
    }

    public void setPvp(Float pvp) {
        this.pvp = pvp;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAutorrenovable() {
        return autorrenovable;
    }

    public void setAutorrenovable(String autorrenovable) {
        this.autorrenovable = autorrenovable;
    }

    public String getTipoBono() {
        return tipoBono;
    }

    public void setTipoBono(String tipoBono) {
        this.tipoBono = tipoBono;
    }

    public String getTarifaBasica() {
        return tarifaBasica;
    }

    public void setTarifaBasica(String tarifaBasica) {
        this.tarifaBasica = tarifaBasica;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTarifa() {
        return tarifa;
    }

    public void setTarifa(String tarifa) {
        this.tarifa = tarifa;
    }

}
