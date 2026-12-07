package org.educa.dao;

import java.util.List;
import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;

public interface AsientoDAO {

  /**
   * Returns the seats of the aircraft assigned to a flight that have no ticket sold for that
   * flight, ordered by seat code.
   *
   * @param vuelo the flight whose free seats are requested
   * @return the free seats, empty if the flight is full
   */
  List<AsientoEntity> findDisponibles(VueloEntity vuelo);
}
