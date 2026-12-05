package org.educa.entity;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "reservas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservaEntity implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_reserva")
  private Integer idReserva;

  @Column(name = "cod_reserva")
  private String codReserva;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "id_cliente")
  private ClienteEntity cliente;

  @Column(name = "fec_reserva")
  private LocalDateTime fecReserva;

  @Enumerated(EnumType.STRING)
  @Column(name = "estado")
  private EstadoReserva estado;

  @ToString.Exclude
  @EqualsAndHashCode.Exclude
  @OneToMany(mappedBy = "reserva", cascade = CascadeType.ALL)
  private List<PasajeroEntity> pasajeros = new ArrayList<>();
}
