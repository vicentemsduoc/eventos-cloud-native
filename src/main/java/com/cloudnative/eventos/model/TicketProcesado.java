package com.cloudnative.eventos.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tickets_procesados")
@Data
@NoArgsConstructor
public class TicketProcesado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventoId;
    private Long usuarioId;
    private String ticketId;
    private String s3Key;
    private String nombreArchivo;
    private String estado;
    private LocalDateTime fechaProcesamiento;

    public TicketProcesado(Ticket ticket) {
        this.eventoId = ticket.getEventoId();
        this.usuarioId = ticket.getUsuarioId();
        this.ticketId = ticket.getTicketId();
        this.s3Key = ticket.getS3Key();
        this.nombreArchivo = ticket.getNombreArchivo();
        this.estado = "PROCESADO";
        this.fechaProcesamiento = LocalDateTime.now();
    }
}