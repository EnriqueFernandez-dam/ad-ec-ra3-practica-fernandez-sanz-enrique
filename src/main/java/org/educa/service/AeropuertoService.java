package org.educa.service;

import java.util.List;
import org.educa.dao.AeropuertoDAO;
import org.educa.dao.AeropuertoDAOImpl;
import org.educa.entity.AeropuertoEntity;

public class AeropuertoService {

  private final AeropuertoDAO aeropuertoDAO = new AeropuertoDAOImpl();

  /**
   * Returns every airport in the system, ordered by identifier.
   *
   * @return the list of airports
   */
  public List<AeropuertoEntity> findAll() {
    return aeropuertoDAO.findAll();
  }
}
