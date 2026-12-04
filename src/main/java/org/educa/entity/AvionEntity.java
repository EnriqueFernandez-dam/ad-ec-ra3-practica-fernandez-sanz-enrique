package org.educa.entity;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "aviones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvionEntity implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_avion")
  private Integer idAvion;

  @Column(name = "matricula")
  private String matricula;
}
