package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ReservaEntity;
import org.hibernate.Session;

public class ReservaDAOImpl implements ReservaDAO {

  @Override
  public boolean existsByCodReserva(String codReserva) {
    String hql = "SELECT COUNT(r.idReserva) FROM ReservaEntity r WHERE r.codReserva = :codReserva";
    try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
      Long total =
          session
              .createQuery(hql, Long.class)
              .setParameter("codReserva", codReserva)
              .uniqueResult();
      return total > 0;
    }
  }

  @Override
  public void save(ReservaEntity reserva) {
    try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
      session.beginTransaction();
      try {
        session.persist(reserva);
        session.getTransaction().commit();
      } catch (Exception e) {
        session.getTransaction().rollback();
        throw e;
      }
    }
  }
}
