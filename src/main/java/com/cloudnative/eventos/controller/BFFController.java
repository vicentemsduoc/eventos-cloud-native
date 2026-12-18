package com.cloudnative.eventos.controller;

import com.cloudnative.eventos.model.Ticket;
import com.cloudnative.eventos.service.TicketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/bff")
@RequiredArgsConstructor
@Slf4j
public class BFFController {

    private final TicketService ticketService;
    private final RabbitTemplate rabbitTemplate;

    @PostMapping("/tickets/producir")
    public ResponseEntity<Map<String, Object>> producirTicket(
            @RequestParam Long eventoId,
            @RequestParam Long usuarioId,
            @RequestParam String ticketId) {

        Map<String, Object> response = new HashMap<>();

        try {
            Ticket ticket = new Ticket();
            ticket.setEventoId(eventoId);
            ticket.setUsuarioId(usuarioId);
            ticket.setTicketId(ticketId);
            ticket.setEstado("PENDIENTE_COLA");

            rabbitTemplate.convertAndSend("cola-tickets", ticket);

            response.put("status", "success");
            response.put("message", "Ticket enviado a la cola cola-tickets");
            response.put("ticketId", ticketId);
            response.put("cola", "cola-tickets");

            log.info("BFF: Ticket {} enviado a la cola", ticketId);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("Error al producir mensaje: {}", e.getMessage());
            response.put("status", "error");
            response.put("message", "No se pudo enviar a la cola: " + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/tickets/estado/{ticketId}")
    public ResponseEntity<Map<String, Object>> consultarEstado(@PathVariable String ticketId) {
        Map<String, Object> response = new HashMap<>();

        try {
            // Aquí podrías consultar la base de datos o el estado del ticket
            // Por ahora devolvemos una respuesta de ejemplo
            response.put("ticketId", ticketId);
            response.put("estado", "PROCESADO"); // o "EN_COLA", "ERROR", etc.
            response.put("message", "Estado consultado desde BFF");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @GetMapping("/health/cola")
    public ResponseEntity<Map<String, String>> healthCola() {
        Map<String, String> response = new HashMap<>();
        try {
            rabbitTemplate.convertAndSend("cola-tickets", "ping-bff");
            response.put("status", "OK");
            response.put("cola", "cola-tickets");
            response.put("message", "BFF puede comunicarse con RabbitMQ");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "ERROR");
            response.put("message", e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }
}