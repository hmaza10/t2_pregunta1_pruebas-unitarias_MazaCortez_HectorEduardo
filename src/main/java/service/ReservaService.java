package service;

import modelo.Reserva;
import repository.ReservaRepository;

import java.time.LocalDate;

public class ReservaService {

    public static final String MSG_REGISTRO_EXITOSO = "El registro ha sido exitoso";
    public static final String MSG_HABITACION_INVALIDA = "Ingrese una habitación valida";
    public static final String MSG_NOMBRE_INVALIDO = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    public static final String MSG_FECHA_INVALIDA = "Debe ingresar una fecha valida";
    public static final String MSG_CAMPOS_VACIOS = "Debe ingresar los datos requeridos";

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrar(Reserva reserva) {
        if (hayCamposVacios(reserva)) {
            return MSG_CAMPOS_VACIOS;
        }
        if (!reserva.getNumeroHabitacion().matches("[1-3][0-9]{2}")) {
            return MSG_HABITACION_INVALIDA;
        }
        if (!esNombreValido(reserva.getNombreCliente())) {
            return MSG_NOMBRE_INVALIDO;
        }
        if (!reserva.getFechaReserva().isAfter(LocalDate.now())) {
            return MSG_FECHA_INVALIDA;
        }
        reservaRepository.save(reserva);
        return MSG_REGISTRO_EXITOSO;
    }

    private boolean hayCamposVacios(Reserva reserva) {
        return reserva.getNumeroHabitacion() == null || reserva.getNumeroHabitacion().isBlank()
                || reserva.getNombreCliente() == null || reserva.getNombreCliente().isBlank()
                || reserva.getFechaReserva() == null;
    }

    private boolean esNombreValido(String nombreCliente) {
        return nombreCliente.chars().filter(Character::isLetter).count() >= 4;
    }
}
