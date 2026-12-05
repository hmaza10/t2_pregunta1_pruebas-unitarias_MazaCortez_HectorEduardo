package service;

import modelo.Reserva;
import repository.ReservaRepository;

public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrar(Reserva reserva) {
        reservaRepository.save(reserva);
        return "El registro ha sido exitoso";
    }
}
