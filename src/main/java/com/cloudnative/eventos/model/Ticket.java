package com.cloudnative.eventos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long eventoId;

    @Column(nullable = false)
    private Long usuarioId;

    @Column(nullable = false)
    private String ticketId;

    @Column(nullable = false)
    private String s3Key;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    private String nombreArchivo;

    private String contentType;

    private String estado;
}