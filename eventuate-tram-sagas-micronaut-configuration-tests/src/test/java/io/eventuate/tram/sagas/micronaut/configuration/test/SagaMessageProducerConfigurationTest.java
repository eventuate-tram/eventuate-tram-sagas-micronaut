package io.eventuate.tram.sagas.micronaut.configuration.test;

import io.eventuate.tram.messaging.producer.common.MessageProducerImplementation;
import io.eventuate.tram.messaging.producer.jdbc.MessageProducerJdbcImpl;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import jakarta.inject.Inject;

@MicronautTest(transactional = false)
public class SagaMessageProducerConfigurationTest {

  @Inject
  private MessageProducerImplementation messageProducer;

  @Test
  public void testThatJdbcProducerIsUsed() {
    Assertions.assertTrue(messageProducer instanceof MessageProducerJdbcImpl);
  }
}