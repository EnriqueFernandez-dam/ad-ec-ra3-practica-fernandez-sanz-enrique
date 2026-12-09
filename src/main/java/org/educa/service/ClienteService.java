package org.educa.service;

import org.educa.dao.ClienteDAO;
import org.educa.dao.ClienteDAOImpl;
import org.educa.entity.ClienteEntity;

public class ClienteService {

  private final ClienteDAO clienteDAO = new ClienteDAOImpl();

  /**
   * Looks up a customer by DNI. Its reservations and their passengers are loaded, so they can be
   * read after this method returns.
   *
   * @param dni the DNI of the customer
   * @return the customer, or {@code null} if no customer has that DNI
   */
  public ClienteEntity findByDNI(String dni) {
    return clienteDAO.findByDni(dni);
  }

  /**
   * Registers a new customer.
   *
   * @param cliente the customer to register
   */
  public void saveCliente(ClienteEntity cliente) {
    clienteDAO.save(cliente);
  }
}
