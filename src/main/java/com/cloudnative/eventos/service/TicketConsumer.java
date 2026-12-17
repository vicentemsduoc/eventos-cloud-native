package com.cloudnative.eventos.service;

import com.cloudnative.eventos.model.Ticket;
import com.cloudnative.eventos.model.TicketProcesado;
import com.cloudnative.eventos.repository.TicketProcesadoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TicketConsumer {

    private final TicketProcesadoRepository ticketProcesadoRepository;

    @RabbitListener(queues = "cola-tickets")
    public void procesarTicket(Ticket ticket) {
        try {
            TicketProcesado procesado = new TicketProcesado(ticket);
            ticketProcesadoRepository.save(procesado);
            log.info("Ticket procesado y guardado en tabla distinta: {}", ticket.getTicketId());
        } catch (Exception e) {
            log.error("Error al procesar ticket {}: {}", ticket.getTicketId(), e.getMessage());
            throw e;
        }
    }
}