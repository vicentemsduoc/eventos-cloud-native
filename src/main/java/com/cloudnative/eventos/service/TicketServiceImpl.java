package com.cloudnative.eventos.service;

import com.cloudnative.eventos.model.Ticket;
import com.cloudnative.eventos.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final S3Service s3Service;
    private final RabbitTemplate rabbitTemplate;

    @Override
    public Ticket crearTicket(Long eventoId, Long usuarioId, String ticketId, MultipartFile file) throws IOException {

        String s3Key = s3Service.uploadTicket(eventoId, usuarioId, ticketId, file);

        Ticket ticket = new Ticket();
        ticket.setEventoId(eventoId);
        ticket.setUsuarioId(usuarioId);
        ticket.setTicketId(ticketId);
        ticket.setS3Key(s3Key);
        ticket.setFechaCreacion(LocalDateTime.now());
        ticket.setNombreArchivo(file.getOriginalFilename());
        ticket.setContentType(file.getContentType());
        ticket.setEstado("GENERADO");

        Ticket ticketGuardado = ticketRepository.save(ticket);

        try {
            rabbitTemplate.convertAndSend("cola-tickets", ticketGuardado);
            log.info("Ticket enviado a cola-tickets: {}", ticketId);
        } catch (Exception e) {
            log.error("Error al enviar a cola-tickets. Enviando a cola-errores: {}", e.getMessage());
            rabbitTemplate.convertAndSend("cola-errores", ticketGuardado);
        }

        return ticketGuardado;
    }

    @Override
    public List<Ticket> listarPorEvento(Long eventoId) {
        return ticketRepository.findByEventoId(eventoId);
    }

    @Override
    public List<Ticket> listarPorUsuario(Long usuarioId) {
        return ticketRepository.findByUsuarioId(usuarioId);
    }

    @Override
    public void eliminarTicket(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado"));

        s3Service.deleteTicketFile(ticket.getS3Key());
        ticketRepository.delete(ticket);
    }
}