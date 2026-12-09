package org.educa.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;
import org.educa.dao.VueloDAO;
import org.educa.dao.VueloDAOImpl;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.VueloEntity;

public class VueloService {

  private static final BigDecimal PRECIO_POR_MINUTO = new BigDecimal("0.75");

  private final VueloDAO vueloDAO = new VueloDAOImpl();

  /**
   * Returns the flights departing from an airport that are not cancelled, ordered by departure
   * date.
   *
   * @param origen the departure airport
   * @return the departing flights, empty if there are none
   */
  public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {
    return vueloDAO.findByOrigen(origen);
  }

  /**
   * Calculates the base price of a flight: 0.75 euros for each minute between departure and
   * arrival.
   *
   * @param vuelo the flight to price
   * @return the base price, rounded to 2 decimals
   */
  public BigDecimal getPrecioBase(VueloEntity vuelo) {
    long minutos = Duration.between(vuelo.getFecSalida(), vuelo.getFecLlegada()).toMinutes();
    return PRECIO_POR_MINUTO
        .multiply(BigDecimal.valueOf(minutos))
        .setScale(2, RoundingMode.HALF_UP);
  }
}
