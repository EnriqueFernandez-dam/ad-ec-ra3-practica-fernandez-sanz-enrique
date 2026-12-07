package org.educa.dao;

import java.util.List;
import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;
import org.hibernate.Session;

public class AsientoDAOImpl implements AsientoDAO {

  @Override
  public List<AsientoEntity> findDisponibles(VueloEntity vuelo) {
    StringBuilder hql = new StringBuilder();
    hql.append("FROM AsientoEntity a ")
        .append("WHERE a.avion = :avion ")
        .append("AND a.idAsiento NOT IN (")
        .append("SELECT b.asiento.idAsiento FROM BilleteEntity b WHERE b.vuelo = :vuelo")
        .append(") ")
        .append("ORDER BY a.codAsiento");
    try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
      return session
          .createQuery(hql.toString(), AsientoEntity.class)
          .setParameter("avion", vuelo.getAvion())
          .setParameter("vuelo", vuelo)
          .setReadOnly(true)
          .list();
    }
  }
}
