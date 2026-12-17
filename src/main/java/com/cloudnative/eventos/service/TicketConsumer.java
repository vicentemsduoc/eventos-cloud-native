package com.cloudnative.eventos.service;

import com.cloudnative.eventos.model.Ticket;
import com.cloudnative.eventos.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TicketConsumer {

    private final TicketRepository ticketRepository;

    @RabbitListener(queues = "cola-tickets")
    public void procesarTicket(Ticket ticket) {
        try {
            ticket.setEstado("PROCESADO");
            ticketRepository.save(ticket);
            log.info("Ticket procesado y guardado: {}", ticket.getCodigoTicket());
        } catch (Exception e) {
            log.error("Error al procesar ticket: {}", e.getMessage());
        }
    }
}