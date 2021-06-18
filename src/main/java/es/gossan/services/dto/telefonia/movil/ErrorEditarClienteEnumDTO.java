package es.gossan.services.dto.telefonia.movil;

public enum ErrorEditarClienteEnumDTO {
    COD_ERR_2(2, "Usuario está vacío o es superior a 20 caracteres."),

    COD_ERR_3(3, "Contraseña está vacía o es superior a 20 caracteres."),

    COD_ERR_4(4, "El usuario no existe."),

    COD_ERR_5(5, "La contraseña no es válida."),

    COD_ERR_6(6, "Error en la validación con el usuario."),

    COD_ERR_7(7, "No se ha encontrado el cliente especificado."),

    COD_ERR_8(8, "Provincia indicada no válida."),

    COD_ERR_9(9, "Error al obtener provincia."),

    COD_ERR_10(10, "Provincia de envío no válida."),

    COD_ERR_11(11, "Error al obtener provincia de envío."),

    COD_ERR_12(12, "Si el tipo de cliente es empresa, el campo razón social y los datos del apoderado no pueden estar vacíos."),

    COD_ERR_13(13, "El documento de un cliente tipo empresa debe ser un CIF."),

    COD_ERR_14(14, "Si el tipo de cliente es residencial, autónomo o extranjero, el campo nombre y primer apellido deben de estar completados."),

    COD_ERR_15(15, "El documento de un cliente tipo residencial, autónomo o extranjero no es correcto."),

    COD_ERR_16(16, "La fecha introducida no es correcta."),

    COD_ERR_17(17, "Error al modificar el usuario."),

    COD_ERR_18(18, "Error al modificar el usuario.");

    private int codigo;
    private String message;

    private ErrorEditarClienteEnumDTO(int codigo, String sms) {
        this.codigo = codigo;
        this.message = sms;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getMessage() {
        return message;
    }

    public static final String getMessage(String code) {
        String message = "Desconocido";
        if (code != null) {
            try {

                int codigo = Integer.parseInt(code.trim());
                for (ErrorEditarClienteEnumDTO e : ErrorEditarClienteEnumDTO.values())
                    if (e.codigo == codigo) {
                        return "AIRE [" + code + "]: " + e.getMessage();
                    }
            } catch (Exception ex) {
            }
        }
        return message;
    }

}
