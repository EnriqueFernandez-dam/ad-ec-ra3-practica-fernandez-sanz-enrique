package org.educa.entity;

import jakarta.persistence.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "clientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteEntity implements Serializable {

  @Serial private static final long serialVersionUID = 1L;

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_cliente")
  private Integer idCliente;

  @Column(name = "dni")
  private String dni;

  @Column(name = "nombre")
  private String nombre;

  @Column(name = "p_apellido")
  private String primerApellido;

  @Column(name = "s_apellido")
  private String segundoApellido;

  @Column(name = "email")
  private String email;

  @Column(name = "telefono")
  private String telefono;

  @ToString.Exclude
  @EqualsAndHashCode.Exclude
  @OneToMany(mappedBy = "cliente")
  private List<ReservaEntity> reservas = new ArrayList<>();
}
