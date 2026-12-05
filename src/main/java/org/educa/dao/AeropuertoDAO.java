package org.educa.dao;

import java.util.List;
import org.educa.entity.AeropuertoEntity;

public interface AeropuertoDAO {

  /**
   * Returns every airport stored in the database, ordered by its identifier.
   *
   * @return the list of airports, empty if there are none
   */
  List<AeropuertoEntity> findAll();
}
