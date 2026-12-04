package org.educa.entity;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "aeropuertos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AeropuertoEntity implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_aeropuerto")
  private Integer idAeropuerto;

  @Column(name = "cod_iata")
  private String codIata;

  @Column(name = "nombre")
  private String nombre;

  @Column(name = "ciudad")
  private String ciudad;

  @Column(name = "pais")
  private String pais;
}
