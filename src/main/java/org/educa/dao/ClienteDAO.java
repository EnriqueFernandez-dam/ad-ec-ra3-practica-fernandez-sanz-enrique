package org.educa.dao;

import org.educa.entity.ClienteEntity;

public interface ClienteDAO {

  /**
   * Looks up a customer by its DNI. The reservations of the customer and the passengers of each
   * reservation are initialized, so they remain readable after the session is closed.
   *
   * @param dni the DNI of the customer
   * @return the customer, or {@code null} if no customer has that DNI
   */
  ClienteEntity findByDni(String dni);

  /**
   * Persists a new customer in its own transaction.
   *
   * @param cliente the customer to persist
   */
  void save(ClienteEntity cliente);
}
