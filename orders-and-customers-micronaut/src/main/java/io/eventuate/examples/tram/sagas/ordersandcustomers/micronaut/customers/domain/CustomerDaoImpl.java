package io.eventuate.examples.tram.sagas.ordersandcustomers.micronaut.customers.domain;

import io.eventuate.examples.tram.sagas.ordersandcustomers.customers.domain.Customer;
import io.eventuate.examples.tram.sagas.ordersandcustomers.customers.domain.CustomerDao;
import io.micronaut.transaction.annotation.Transactional;

import jakarta.inject.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Singleton
public class CustomerDaoImpl implements CustomerDao {

  @PersistenceContext
  private EntityManager entityManager;

  @Override
  public Customer findById(long id) {
    return entityManager.find(Customer.class, id);
  }

  @Override
  @Transactional
  public Customer save(Customer customer) {
    entityManager.persist(customer);
    return customer;
  }
}
