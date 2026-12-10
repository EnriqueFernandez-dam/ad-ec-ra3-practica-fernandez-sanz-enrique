package org.educa.service;

import java.time.LocalDateTime;
import org.educa.dao.ReservaDAO;
import org.educa.dao.ReservaDAOImpl;
import org.educa.entity.EstadoReserva;
import org.educa.entity.PasajeroEntity;
import org.educa.entity.ReservaEntity;
import org.educa.util.ReservaUtils;

public class ReservaService {

  private final ReservaDAO reservaDAO = new ReservaDAOImpl();

  /**
   * Confirms and stores a reservation. It generates a reservation code that no other reservation
   * uses, sets the current date and the CONFIRMADA state, and links every passenger to the
   * reservation. The reservation, its passengers and their tickets are saved in a single
   * transaction.
   *
   * @param reserva the reservation, with its customer, passengers and tickets already set
   */
  public void save(ReservaEntity reserva) {
    reserva.setCodReserva(generarCodigoUnico());
    reserva.setFecReserva(LocalDateTime.now());
    reserva.setEstado(EstadoReserva.CONFIRMADA);
    for (PasajeroEntity pasajero : reserva.getPasajeros()) {
      pasajero.setReserva(reserva);
    }
    reservaDAO.save(reserva);
  }

  private String generarCodigoUnico() {
    String codigo;
    do {
      codigo = ReservaUtils.generarCodigoReserva();
    } while (reservaDAO.existsByCodReserva(codigo));
    return codigo;
  }
}
