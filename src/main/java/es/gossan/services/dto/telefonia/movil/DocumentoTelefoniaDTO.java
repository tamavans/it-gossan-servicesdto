package es.gossan.services.dto.telefonia.movil;

public class DocumentoTelefoniaDTO {

    public enum TIPO_DOCUMENTO {
        DOCUMENTO, PORTABILIDAD, CONTRATO, OTROS;

        public static TIPO_DOCUMENTO inverse(String tipo) {
            if (tipo != null)
                for (TIPO_DOCUMENTO d : TIPO_DOCUMENTO.values())
                    if (d.name().equalsIgnoreCase(tipo))
                        return d;

            return null;
        }
    }

    // OBL Si ; Tipo de Cliente final.
    private Integer suscriberType;
    // OBL Si ; nif_cliente NIF del titular de la línea.
    private String nifCliente;
    // OBL SI; codigo_solicitud Código de la solicitud de línea para subir el documento.
    private String codigoSolicitud;
    // OBL SI; Documento de la línea. Se deberá de enviar el contenido del fichero codificado en base 64
    private String documento;
    // tipo_documento String Si Tipo de documento del cliente final. DOCUMENTO / PORTABILIDAD / CONTRATO / OTROS
    private TIPO_DOCUMENTO tipoDocumento;
    // Nombre del fichero codificado en base 64
    private String documentoName;

    public DocumentoTelefoniaDTO() {
    }

    public Integer getSuscriberType() {
        return suscriberType;
    }

    public void setSuscriberType(Integer suscriberType) {
        this.suscriberType = suscriberType;
    }

    public String getNifCliente() {
        return nifCliente;
    }

    public void setNifCliente(String nifCliente) {
        this.nifCliente = nifCliente;
    }

    public String getCodigoSolicitud() {
        return codigoSolicitud;
    }

    public void setCodigoSolicitud(String codigoSolicitud) {
        this.codigoSolicitud = codigoSolicitud;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public TIPO_DOCUMENTO getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TIPO_DOCUMENTO tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getDocumentoName() {
        return documentoName;
    }

    public void setDocumentoName(String documentoName) {
        this.documentoName = documentoName;
    }

}
