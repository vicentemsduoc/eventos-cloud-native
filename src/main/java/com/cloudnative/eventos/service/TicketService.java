package com.cloudnative.eventos.service;

import com.cloudnative.eventos.model.Ticket;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface TicketService {

    Ticket crearTicket(Long eventoId, Long usuarioId, String ticketId, MultipartFile file) throws IOException;

    List<Ticket> listarPorEvento(Long eventoId);

    List<Ticket> listarPorUsuario(Long usuarioId);

    void eliminarTicket(Long id);
}