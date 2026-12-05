package service;

import modelo.Reserva;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.ReservaRepository;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {

    @Mock
    ReservaRepository reservaRepository;

    @InjectMocks
    ReservaService reservaService;

    private Reserva reservaValida;

    @BeforeEach
    void setUp() {
        reservaValida = new Reserva("101", "Carlos", LocalDate.now().plusDays(1));
    }

    @Test
    void shouldRegisterReservaWhenDataIsValid() {
        String resultado = reservaService.registrar(reservaValida);

        assertEquals("El registro ha sido exitoso", resultado);
        verify(reservaRepository).save(reservaValida);
    }

    @Test
    void shouldReturnErrorMessageWhenRoomNumberIsInvalid() {
        Reserva resultadoInvalida = new Reserva("401", "Carlos", LocalDate.now().plusDays(1));

        String resultado = reservaService.registrar(resultadoInvalida);

        assertEquals("Ingrese una habitación valida", resultado);
        verify(reservaRepository, never()).save(any());
    }

    @Test
    void shouldReturnErrorMessageWhenClientNameIsTooShort() {
        Reserva reservaInvalida = new Reserva("101", "Ana", LocalDate.now().plusDays(1));

        String resultado = reservaService.registrar(reservaInvalida);

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verify(reservaRepository, never()).save(any());
    }

    @Test
    void shouldReturnErrorMessageWhenReservationDateIsNotAfterToday() {
        Reserva reservaInvalida = new Reserva("101", "Carlos", LocalDate.now());

        String resultado = reservaService.registrar(reservaInvalida);

        assertEquals("Debe ingresar una fecha valida", resultado);
        verify(reservaRepository, never()).save(any());
    }

    @Test
    void shouldReturnErrorMessageWhenAnyFieldIsBlank() {
        Reserva reservaEnBlanco = new Reserva("101", "", LocalDate.now().plusDays(1));

        String resultado = reservaService.registrar(reservaEnBlanco);

        assertEquals("Debe ingresar los datos requeridos", resultado);
        verify(reservaRepository, never()).save(any());
    }
}
