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
}
