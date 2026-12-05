package org.educa.dao;

import java.util.List;
import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AeropuertoEntity;
import org.hibernate.Session;

public class AeropuertoDAOImpl implements AeropuertoDAO {

  @Override
  public List<AeropuertoEntity> findAll() {
    String hql = "FROM AeropuertoEntity a ORDER BY a.idAeropuerto";
    try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
      return session.createQuery(hql, AeropuertoEntity.class).setReadOnly(true).list();
    }
  }
}
