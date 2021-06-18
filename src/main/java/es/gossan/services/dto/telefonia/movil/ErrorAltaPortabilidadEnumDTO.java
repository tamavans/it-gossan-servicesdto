package es.gossan.services.dto.telefonia.movil;

public enum ErrorAltaPortabilidadEnumDTO {
    COD_ERR_2(2, "Usuario está vacío o es superior a 20 caracteres."),

    COD_ERR_3(3, "Contraseña está vacía o es superior a 20 caracteres."),

    COD_ERR_4(4, "El usuario no existe."),

    COD_ERR_5(5, "Contraseña no válida."),

    COD_ERR_6(6, "Error en la validación con el usuario."),

    COD_ERR_7(7, "No se ha introducido la tarifa a la que asociar la línea."),

    COD_ERR_8(8, "Error al obtener sus datos como agente."),

    COD_ERR_9(9, "Error al obtener sus datos como agente."),

    COD_ERR_10(10, "Error al obtener los datos de la tarifa."),

    COD_ERR_11(11, "No existe ninguna tarifa asociada para el tipo de cliente insertado."),

    COD_ERR_12(12, "NIF introducido no válido."),

    COD_ERR_13(13, "Error al obtener los datos del cliente."),

    COD_ERR_14(14, "No existe ningún cliente asociado con el NIF indicado."),

    COD_ERR_15(15, "ICC o Dígito de control no deben de estar vacíos."),

    COD_ERR_16(16, "Teléfono no puede estar vacío."),

    COD_ERR_17(17, "El formato del teléfono no es válido."),

    COD_ERR_18(18, "Modalidad de pago actual no puede estar vacía."),

    COD_ERR_19(19, "Modalidad de pago actual no válida."),

    COD_ERR_20(20, "ICC no es numérico."),

    COD_ERR_21(21, "El número introducido de la tarjeta SIM no es válido."),

    COD_ERR_22(22, "El número introducido de la tarjeta SIM no está aprovisionado."),

    COD_ERR_23(23, "El número introducido de la tarjeta SIM no corresponde al rango que tiene asignado."),

    COD_ERR_24(24, "La tarjeta SIM ya está en uso en otra línea."),

    COD_ERR_25(25, "Para la tarifa seleccionada, debe introducir el teléfono asociado."),

    COD_ERR_26(26, "El teléfono asociado que ha introducido no pertenece a un teléfono suyo."),

    COD_ERR_27(27, "El teléfono asociado, ya tiene asociada una tarifa."),

    COD_ERR_28(28, "Error al obtener sus solicitudes."),

    COD_ERR_29(29, "El teléfono indicado ya está insertado en el sistema."),

    COD_ERR_30(30, "No se encuentra el cliente en el sistema."),

    COD_ERR_31(31,
            "Para introducir una portabilidad cuya línea era de prepago, debe introducir el número de la tarjeta SIM del operador que vaya a portar."),

    COD_ERR_32(32, "Número de tarjeta SIM donante no válido."),

    COD_ERR_33(33, "No se han insertado los datos de la portabilidad correctamente."),

    COD_ERR_34(34, "No se han insertado los datos de la portabilidad correctamente."),

    COD_ERR_35(35, "No se ha insertado la línea correctamente."),

    COD_ERR_36(36, "No se ha insertado la línea correctamente."),

    COD_ERR_37(37, "No se ha podido aprovisionar la SIM."),

    COD_ERR_38(38, "El conjunto de bonos de Voz/Datos contiene más de un elemento."),

    COD_ERR_39(39, "El/Los bono/s no son compatibles con la tarifa seleccionada."),

    COD_ERR_40(40, "El bono de datos no asignado correctamente."),

    COD_ERR_41(41, "El bono de voz no asignado correctamente.");

    private int codigo;
    private String message;

    private ErrorAltaPortabilidadEnumDTO(int codigo, String sms) {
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
                for (ErrorAltaPortabilidadEnumDTO e : ErrorAltaPortabilidadEnumDTO.values())
                    if (e.codigo == codigo) {
                        return "AIRE [" + code + "]: " + e.getMessage();
                    }
            } catch (Exception ex) {
            }
        }
        return message;
    }

}
