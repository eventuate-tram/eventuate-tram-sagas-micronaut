package io.eventuate.examples.tram.sagas.ordersandcustomers.micronaut;

import io.eventuate.examples.tram.sagas.ordersandcustomers.customers.domain.Customer;
import io.eventuate.examples.tram.sagas.ordersandcustomers.orders.domain.Order;
import io.micronaut.core.annotation.Introspected;

// Micronaut finds JPA entities through their introspections. Customer and Order are in eventuate-tram-sagas,
// which doesn't depend on Micronaut.
@Introspected(classes = {Customer.class, Order.class})
public class OrdersAndCustomersEntityIntrospection {
}
