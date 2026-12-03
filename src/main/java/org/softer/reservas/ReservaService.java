package org.softer.reservas;

import java.time.LocalDate;

public class ReservaService {
    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }
    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (numeroHabitacion == null || numeroHabitacion.isBlank()
                || nombreCliente == null || nombreCliente.isBlank()
                || fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        if (!numeroHabitacion.matches("^[1-3][0-9]{2}$")) {
            return "Ingrese una habitación valida";
        }
        long cantidadLetras = nombreCliente.chars().filter(Character::isLetter).count();
        if (cantidadLetras < 4 || !nombreCliente.matches("^[\\p{L} ]+$")) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
        }
        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "La fecha de reserva debe ser posterior a la fecha actual";
        }
        ReservaHabitacion reserva = new ReservaHabitacion(
                numeroHabitacion.trim(),
                nombreCliente.trim(),
                fechaReserva
        );
        repository.guardar(reserva);
        return "Reserva registrada exitosamente";


    }


}
