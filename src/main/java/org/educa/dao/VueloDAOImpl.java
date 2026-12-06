package org.educa.dao;

import java.util.List;
import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.EstadoVuelo;
import org.educa.entity.VueloEntity;
import org.hibernate.Hibernate;
import org.hibernate.Session;

public class VueloDAOImpl implements VueloDAO {

  @Override
  public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {
    StringBuilder hql = new StringBuilder();
    hql.append("FROM VueloEntity v ")
        .append("WHERE v.origen = :origen ")
        .append("AND v.estado <> :cancelado ")
        .append("ORDER BY v.fecSalida");
    try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
      List<VueloEntity> vuelos =
          session
              .createQuery(hql.toString(), VueloEntity.class)
              .setParameter("origen", origen)
              .setParameter("cancelado", EstadoVuelo.CANCELADO)
              .setReadOnly(true)
              .list();
      for (VueloEntity vuelo : vuelos) {
        Hibernate.initialize(vuelo.getDestino());
        Hibernate.initialize(vuelo.getTripulacion());
      }
      return vuelos;
    }
  }
}
