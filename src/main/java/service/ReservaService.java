package service;

import modelo.Reserva;
import repository.ReservaRepository;

public class ReservaService {

    public static final String MSG_REGISTRO_EXITOSO = "El registro ha sido exitoso";

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrar(Reserva reserva) {
        reservaRepository.save(reserva);
        return MSG_REGISTRO_EXITOSO;
    }
}
