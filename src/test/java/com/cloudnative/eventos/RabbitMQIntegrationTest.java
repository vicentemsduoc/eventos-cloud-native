package com.cloudnative.eventos;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RabbitMQIntegrationTest {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Test
    public void testSendMessage() {
        rabbitTemplate.convertAndSend("myQueue", "Hello, RabbitMQ!");
        // Aquí puedes agregar validaciones si quieres
        // (por ejemplo, verificar que el mensaje llegó, consultar logs, etc.)
    }
}