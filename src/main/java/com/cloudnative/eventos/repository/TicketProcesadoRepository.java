package com.cloudnative.eventos.repository;

import com.cloudnative.eventos.model.TicketProcesado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketProcesadoRepository extends JpaRepository<TicketProcesado, Long> {
}