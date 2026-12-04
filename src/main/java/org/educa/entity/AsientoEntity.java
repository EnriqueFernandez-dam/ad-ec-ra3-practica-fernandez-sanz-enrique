package org.educa.entity;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "asientos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AsientoEntity implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_asiento")
  private Integer idAsiento;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "id_avion")
  private AvionEntity avion;

  @Column(name = "cod_asiento")
  private String codAsiento;

  @Enumerated(EnumType.STRING)
  @Column(name = "clase")
  private ClaseAsiento clase;

  @Transient private BigDecimal suplemento;
}
