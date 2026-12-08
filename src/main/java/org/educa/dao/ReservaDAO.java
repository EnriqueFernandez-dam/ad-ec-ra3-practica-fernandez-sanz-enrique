package org.educa.dao;

import org.educa.entity.ReservaEntity;

public interface ReservaDAO {

  /**
   * Checks whether a reservation code is already in use.
   *
   * @param codReserva the reservation code to look for
   * @return {@code true} if a reservation with that code exists, {@code false} otherwise
   */
  boolean existsByCodReserva(String codReserva);

  /**
   * Saves a reservation together with its passengers and their tickets, using a single transaction.
   * Passengers and tickets are saved by cascade: if any insert fails, nothing is stored.
   *
   * @param reserva the reservation to save
   */
  void save(ReservaEntity reserva);
}
