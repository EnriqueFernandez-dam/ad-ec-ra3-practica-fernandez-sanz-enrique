package org.educa.service;

import java.math.BigDecimal;
import java.util.List;
import org.educa.dao.AsientoDAO;
import org.educa.dao.AsientoDAOImpl;
import org.educa.entity.AsientoEntity;
import org.educa.entity.ClaseAsiento;
import org.educa.entity.VueloEntity;

public class AsientoService {

  private final AsientoDAO asientoDAO = new AsientoDAOImpl();

  /**
   * Returns the seats of the aircraft of a flight that have no ticket sold for that flight. Each
   * seat gets its class supplement set, because that value is not stored in the database.
   *
   * @param vuelo the flight whose free seats are requested
   * @return the free seats ordered by seat code, empty if the flight is full
   */
  public List<AsientoEntity> findDisponibles(VueloEntity vuelo) {
    List<AsientoEntity> asientos = asientoDAO.findDisponibles(vuelo);
    for (AsientoEntity asiento : asientos) {
      asiento.setSuplemento(calcularSuplemento(asiento.getClase()));
    }
    return asientos;
  }

  private BigDecimal calcularSuplemento(ClaseAsiento clase) {
    // Revisar
    return switch (clase) {
      case TURISTA -> new BigDecimal("0.00");
      case PREMIUM_ECONOMY -> new BigDecimal("35.00");
      case BUSINESS -> new BigDecimal("120.00");
      case FIRST -> new BigDecimal("250.00");
    };
  }
}
