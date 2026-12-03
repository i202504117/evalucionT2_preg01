package org.softer.reservas;

import java.time.LocalDate;

public class ReservaService {
    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }
    public String registrarHabitacion(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        return null;
    }
}
