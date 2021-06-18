package es.gossan.services.dto.scancom;

public class EditarReservaParamDTO {
    private Long id;
    private EditarReferenciaParamReservationDTO reservation;

    public EditarReservaParamDTO() {

    }

    public final Long getId() {
        return id;
    }

    public final void setId(Long id) {
        this.id = id;
    }

    public final EditarReferenciaParamReservationDTO getReservation() {
        return reservation;
    }

    public final void setReservation(EditarReferenciaParamReservationDTO reservation) {
        this.reservation = reservation;
    }

}
