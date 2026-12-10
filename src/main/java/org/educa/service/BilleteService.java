package org.educa.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import org.educa.entity.BilleteEntity;

public class BilleteService {

  private static final BigDecimal FACTOR_DESCUENTO_INFANTIL = new BigDecimal("0.80");
  private static final BigDecimal FACTOR_DESCUENTO_RESERVAS = new BigDecimal("0.90");
  private static final int EDAD_MAXIMA_INFANTIL = 12;
  private static final int RESERVAS_PREVIAS_PARA_DESCUENTO = 3;

  private final VueloService vueloService = new VueloService();

  /**
   * Calculates the price of a ticket and stores it in the ticket. The price is the base price of
   * the flight plus the supplement of the seat. A 20% discount applies if the passenger is under 12
   * years old on the departure date; then a 10% discount applies if the customer has more than 3
   * previous reservations. The final price is rounded to 2 decimals.
   *
   * @param billete the ticket, with its passenger, flight and seat already set
   * @param numReservas the number of previous reservations of the customer
   */
  public void calculatePrecio(BilleteEntity billete, int numReservas) {
    BigDecimal precio =
        vueloService.getPrecioBase(billete.getVuelo()).add(billete.getAsiento().getSuplemento());
    if (esInfantil(billete)) {
      precio = precio.multiply(FACTOR_DESCUENTO_INFANTIL);
    }
    if (numReservas > RESERVAS_PREVIAS_PARA_DESCUENTO) {
      precio = precio.multiply(FACTOR_DESCUENTO_RESERVAS);
    }
    billete.setPrecio(precio.setScale(2, RoundingMode.HALF_UP));
  }

  private boolean esInfantil(BilleteEntity billete) {
    LocalDate fechaSalida = billete.getVuelo().getFecSalida().toLocalDate();
    LocalDate fechaNacimiento = billete.getPasajero().getFecNac();
    return ChronoUnit.YEARS.between(fechaNacimiento, fechaSalida) < EDAD_MAXIMA_INFANTIL;
  }
}
