package org.educa.dao;

import java.util.List;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.VueloEntity;

public interface VueloDAO {

  /**
   * Returns the flights departing from an airport that are not cancelled, ordered by departure
   * date. The destination airport and the crew of every returned flight are initialized, so they
   * can be read after the session is closed.
   *
   * @param origen the departure airport
   * @return the departing flights, empty if there are none
   */
  List<VueloEntity> findByOrigen(AeropuertoEntity origen);
}
