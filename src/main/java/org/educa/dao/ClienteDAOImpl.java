package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ClienteEntity;
import org.educa.entity.ReservaEntity;
import org.hibernate.Hibernate;
import org.hibernate.Session;

public class ClienteDAOImpl implements ClienteDAO {

  @Override
  public ClienteEntity findByDni(String dni) {
    String hql = "FROM ClienteEntity c WHERE c.dni = :dni";
    try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
      ClienteEntity cliente =
          session
              .createQuery(hql, ClienteEntity.class)
              .setParameter("dni", dni)
              .setReadOnly(true)
              .uniqueResult();
      if (cliente != null) {
        Hibernate.initialize(cliente.getReservas());
        for (ReservaEntity reserva : cliente.getReservas()) {
          Hibernate.initialize(reserva.getPasajeros());
        }
      }
      return cliente;
    }
  }

  @Override
  public void save(ClienteEntity cliente) {
    try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
      session.beginTransaction();
      try {
        session.persist(cliente);
        session.getTransaction().commit();
      } catch (Exception e) {
        session.getTransaction().rollback();
        throw e;
      }
    }
  }
}
