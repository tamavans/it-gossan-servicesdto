package es.gossan.services.dto.telefonia.movil;

public enum ErrorAltaLineaEnumDTO {
    COD_ERR_2(2, "Usuario está vacío o es superior a 20 caracteres."),

    COD_ERR_3(3, "Contraseña está vacía o es superior a 20 caracteres."),

    COD_ERR_4(4, "El usuario no existe."),

    COD_ERR_5(5, "Contraseña no válida."),

    COD_ERR_6(6, "Error en la validación con el usuario."),

    COD_ERR_7(7, "No se ha introducido la tarifa a la que asociar la línea."),

    COD_ERR_8(8, "Error al obtener sus datos como agente."),

    COD_ERR_9(9, "Error al obtener sus datos como agente."),

    COD_ERR_10(10, "Error al obtener la tarifa."),

    COD_ERR_11(11, "No existe ninguna tarifa para el tipo de cliente que ha insertado."),

    COD_ERR_12(12, "Error al obtener los datos del cliente."),

    COD_ERR_13(13, "No existe ningún cliente asociado con el NIF indicado."),

    COD_ERR_14(14, "ICC o Dígito de control no deben de estar vacíos."),

    COD_ERR_15(15, "Teléfono no puede estar vacío."),

    COD_ERR_16(16, "ICC no es numérico."),

    COD_ERR_17(17, "El número de la tarjeta SIM introducido no es correcto."),

    COD_ERR_18(18, "El número introducido de la tarjeta SIM no está aprovisionado."),

    COD_ERR_19(19, "El número introducido de la tarjeta SIM no corresponde al rango que usted tiene asignado."),

    COD_ERR_20(20, "La tarjeta SIM introducida ya está en uso en otra línea."),

    COD_ERR_21(21, "Para la tarifa seleccionada, debe introducir el teléfono asociado."),

    COD_ERR_22(22, "El teléfono asociado que ha introducido no pertenece a un teléfono suyo."),

    COD_ERR_23(23, "El teléfono asociado, ya tiene asociada una tarifa."),

    COD_ERR_24(24, "El formato del teléfono introducido no es correcto."),

    COD_ERR_25(25, "El número de teléfono introducido no está aprovisionado."),

    COD_ERR_26(26, "El teléfono introducido no corresponde a su rango."),

    COD_ERR_27(27, "El teléfono introducido ya está en uso por otra línea."),

    COD_ERR_28(28, "El teléfono introducido está en cuarentena."),

    COD_ERR_29(29, "No se encuentra el cliente en el sistema."),

    COD_ERR_30(30, "Error al insertar la solicitud de línea."),

    COD_ERR_31(31, "Error al insertar la solicitud de línea."),

    COD_ERR_32(32, "No se ha podido aprovisionar la SIM."),

    COD_ERR_33(33, "No se ha podido aprovisionar el número de teléfono."),

    COD_ERR_34(34, "El número seleccionado ha caducado su reserva de número."),

    COD_ERR_35(35, "El conjunto de bonos de Voz/Datos contiene más de un elemento."),

    COD_ERR_36(36, "El/Los bono/s no son compatibles con la tarifa seleccionada."),

    COD_ERR_37(37, "El bono de datos no asignado correctamente."),

    COD_ERR_38(38, "El bono de voz no asignado correctamente.");

    private int codigo;
    private String message;

    private ErrorAltaLineaEnumDTO(int codigo, String sms) {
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
                for (ErrorAltaLineaEnumDTO e : ErrorAltaLineaEnumDTO.values())
                    if (e.codigo == codigo) {
                        return "AIRE [" + code + "]: " + e.getMessage();
                    }
            } catch (Exception ex) {
            }
        }
        return message;
    }

}
