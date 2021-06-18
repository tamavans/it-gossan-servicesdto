package es.gossan.services.dto.telefonia.movil;

public enum ErrorAltaClienteEnumDTO {
    COD_ERR_2(2, "Usuario está vacío o es superior a 20 caracteres."),

    COD_ERR_3(3, "Contraseña está vacía o es superior a 20 caracteres."),

    COD_ERR_4(4, "El usuario no existe."),

    COD_ERR_5(5, "Contraseña no válida."),

    COD_ERR_6(6, "Error en la validación con el usuario."),

    COD_ERR_7(7, "Provincia indicada no válida."),

    COD_ERR_8(8, "Error al obtener la provincia."),

    COD_ERR_9(9, "Provincia de envío indicada no válida."),

    COD_ERR_10(10, "Error al obtener la provincia de envío."),

    COD_ERR_11(11, "No hay archivo para el documento de identificación."),

    COD_ERR_12(12, "Formato incorrecto para el documento de identificación."),

    COD_ERR_13(13, "Campo NIF/CIF/NIE incorrecto."),

    COD_ERR_14(14, "Si el cliente es tipo empresa, campo razón social y los datos del apoderado deben de estar rellenos."),

    COD_ERR_15(15, "Si el tipo de cliente es empresa el documento debe de ser un CIF."),

    COD_ERR_16(16, "Si el tipo de cliente es residencial, autónomo o extranjero, el campo nombre y primer apellido no pueden estar vacíos"),

    COD_ERR_17(17, "El documento para un cliente de tipo residencial/autónomo/extranjero no es correcto."),

    COD_ERR_18(18, "El documento de identificación introducido ya existe en el sistema."),

    COD_ERR_19(19, "La fecha de nacimiento introducida no es correcta."),

    COD_ERR_20(20, "Error al insertar el nuevo usuario."),

    COD_ERR_21(21, "Error al insertar el nuevo usuario."),

    COD_ERR_22(22, "Error al subir el documento."),

    COD_ERR_23(23, "No se han rellenado todos los datos personales obligatorios."),

    COD_ERR_24(24, "La cuenta bancaria no es correcta.");

    private int codigo;
    private String message;

    private ErrorAltaClienteEnumDTO(int codigo, String sms) {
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
                for (ErrorAltaClienteEnumDTO e : ErrorAltaClienteEnumDTO.values())
                    if (e.codigo == codigo) {
                        return "AIRE [" + code + "]: " + e.getMessage();
                    }
            } catch (Exception ex) {
            }
        }
        return message;
    }

}
