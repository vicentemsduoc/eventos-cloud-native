package com.cloudnative.eventos.repository;

import com.cloudnative.eventos.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findByEventoId(Long eventoId);

    List<Ticket> findByUsuarioId(Long usuarioId);

    Optional<Ticket> findByTicketId(String ticketId);

    Optional<Ticket> findByS3Key(String s3Key);
}