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
@Table(name = "vuelos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VueloEntity implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_vuelo")
  private Integer idVuelo;

  @Column(name = "num_vuelo")
  private String numVuelo;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "id_origen")
  private AeropuertoEntity origen;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "id_destino")
  private AeropuertoEntity destino;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "id_avion")
  private AvionEntity avion;

  @Column(name = "fec_salida")
  private LocalDateTime fecSalida;

  @Column(name = "fec_llegada")
  private LocalDateTime fecLlegada;

  @Enumerated(EnumType.STRING)
  @Column(name = "estado")
  private EstadoVuelo estado;

  @ToString.Exclude
  @EqualsAndHashCode.Exclude
  @ManyToMany
  @JoinTable(
      name = "asignacion_tripulacion",
      joinColumns = @JoinColumn(name = "id_vuelo"),
      inverseJoinColumns = @JoinColumn(name = "id_empleado"))
  @OrderBy("rol")
  private List<TripulanteEntity> tripulacion = new ArrayList<>();
}
