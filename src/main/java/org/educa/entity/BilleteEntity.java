package org.educa.entity;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "billetes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BilleteEntity implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_billete")
  private Integer idBillete;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "id_pasajero")
  private PasajeroEntity pasajero;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "id_vuelo")
  private VueloEntity vuelo;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "id_asiento")
  private AsientoEntity asiento;

  @Column(name = "precio")
  private BigDecimal precio;
}
