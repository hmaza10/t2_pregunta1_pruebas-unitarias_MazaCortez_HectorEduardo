package modelo;

import java.time.LocalDate;

public class Reserva {

    private String numeroHabitación;
    private String nombreCliente;
    private LocalDate fechaReserva;

    public Reserva(String numeroHabitación, String nombreCliente, LocalDate fechaReserva) {
        this.numeroHabitación = numeroHabitación;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
    }

    public String getNumeroHabitación() {
        return numeroHabitación;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }
}
