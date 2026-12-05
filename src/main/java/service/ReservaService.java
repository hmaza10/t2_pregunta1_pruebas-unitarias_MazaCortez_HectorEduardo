package service;

import modelo.Reserva;
import repository.ReservaRepository;

public class ReservaService {

    public static final String MSG_REGISTRO_EXITOSO = "El registro ha sido exitoso";
    public static final String MSG_HABITACION_INVALIDA = "Ingrese una habitación valida";

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrar(Reserva reserva) {
        if (!reserva.getNumeroHabitación().matches("[1-3][0-9]{2}]")) {
            return MSG_HABITACION_INVALIDA;
        }
        reservaRepository.save(reserva);
        return MSG_REGISTRO_EXITOSO;
    }
}
