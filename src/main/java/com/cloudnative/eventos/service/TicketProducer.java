package com.cloudnative.eventos.service;

import com.cloudnative.eventos.model.Ticket;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketProducer {

    private final RabbitTemplate rabbitTemplate;

    public void enviarTicket(Ticket ticket) {
        try {
            rabbitTemplate.convertAndSend("cola-tickets", ticket);
        } catch (Exception e) {

            rabbitTemplate.convertAndSend("cola-errores", ticket);
        }
    }
}