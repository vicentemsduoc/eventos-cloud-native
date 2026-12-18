package com.cloudnative.eventos.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface S3Service {

    String uploadFile(String folder, MultipartFile file) throws IOException;

    byte[] downloadFile(String key);

    void deleteFile(String key);

    List<String> listFiles(String prefix);

    String moveOrRenameFile(String sourceKey, String destinationKey);

    String uploadTicket(Long eventoId, Long usuarioId, String ticketId, MultipartFile file) throws IOException;

    List<String> listTicketsByEvento(Long eventoId);

    List<String> listTicketsByUsuario(Long usuarioId);

    void deleteTicketFile(String key);

    String uploadReporte(String nombreArchivo, String contenido);
}