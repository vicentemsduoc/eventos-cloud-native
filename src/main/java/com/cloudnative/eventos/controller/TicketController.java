package com.cloudnative.eventos.controller;

import com.cloudnative.eventos.model.Ticket;
import com.cloudnative.eventos.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.cloudnative.eventos.model.TicketProcesado;
import com.cloudnative.eventos.repository.TicketProcesadoRepository;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;
    private final TicketProcesadoRepository ticketProcesadoRepository;

    @PostMapping
    public ResponseEntity<Ticket> crearTicket(
            @RequestParam Long eventoId,
            @RequestParam Long usuarioId,
            @RequestParam String ticketId,
            @RequestParam MultipartFile file) throws IOException {
        Ticket ticket = ticketService.crearTicket(eventoId, usuarioId, ticketId, file);
        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    @GetMapping("/evento/{eventoId}")
    public ResponseEntity<List<Ticket>> listarPorEvento(@PathVariable Long eventoId) {
        return ResponseEntity.ok(ticketService.listarPorEvento(eventoId));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Ticket>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(ticketService.listarPorUsuario(usuarioId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTicket(@PathVariable Long id) {
        ticketService.eliminarTicket(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/procesados")
    public ResponseEntity<List<TicketProcesado>> listarProcesados() {
        return ResponseEntity.ok(ticketProcesadoRepository.findAll());
    }
}