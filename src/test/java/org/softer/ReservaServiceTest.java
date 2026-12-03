package org.softer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.softer.reservas.ReservaHabitacion;
import org.softer.reservas.ReservaRepository;
import org.softer.reservas.ReservaService;

import java.time.LocalDate;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {

    @Mock
    private ReservaRepository repository;

    @InjectMocks
    private ReservaService service;

    @Test
    void test1_debeRetornarErrorCuandoHayCamposVacios() {
        String resultado = service.registrarHabitacion("101", "   ", LocalDate.now().plusDays(2));
        assertEquals("Debe ingresar los datos requeridos", resultado);
    }
    @Test
    void test2_debeRetornarErrorCuandoNumeroHabitacionEsInvalido() {
        String resultado = service.registrarHabitacion("401", "Carlos Perez", LocalDate.now().plusDays(2));
        assertEquals("Ingrese una habitación valida", resultado);
    }
    @Test
    void test3_debeRetornarErrorCuandoNombreClienteTieneMenosDeCuatroLetras() {
        String resultado = service.registrarHabitacion("205", "Ana", LocalDate.now().plusDays(2));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
    }
    @Test
    void test4_debeRetornarErrorCuandoFechaReservaNoEsPosteriorAHoy() {
        String resultado = service.registrarHabitacion("205", "Carlos Perez", LocalDate.now());
        assertEquals("La fecha de reserva debe ser posterior a la fecha actual", resultado);
    }
    @Test
    void test5_debeRegistrarHabitacionCuandoDatosSonValidos() {
        LocalDate fechaFutura = LocalDate.now().plusDays(2);
        String resultado = service.registrarHabitacion("205", "Carlos Perez", fechaFutura);

        assertEquals("Reserva registrada exitosamente", resultado);
        verify(repository).guardar(any(ReservaHabitacion.class));
    }

}
