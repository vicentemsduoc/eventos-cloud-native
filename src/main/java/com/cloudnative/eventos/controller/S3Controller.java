package com.cloudnative.eventos.controller;

import com.cloudnative.eventos.service.S3Service;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/s3")
@RequiredArgsConstructor
public class S3Controller {

    private final S3Service s3Service;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("folder") String folder,
            @RequestParam("file") MultipartFile file) throws IOException {

        String key = s3Service.uploadFile(folder, file);
        return ResponseEntity.ok("Archivo subido correctamente: " + key);
    }

    @GetMapping("/download")
    public ResponseEntity<ByteArrayResource> downloadFile(@RequestParam("key") String key) {
        byte[] data = s3Service.downloadFile(key);
        ByteArrayResource resource = new ByteArrayResource(data);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + key + "\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(data.length)
                .body(resource);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteFile(@RequestParam("key") String key) {
        s3Service.deleteFile(key);
        return ResponseEntity.ok("Archivo eliminado: " + key);
    }

    @GetMapping("/list")
    public ResponseEntity<List<String>> listFiles(@RequestParam(value = "prefix", required = false) String prefix) {
        List<String> files = s3Service.listFiles(prefix == null ? "" : prefix);
        return ResponseEntity.ok(files);
    }

    @PostMapping("/move")
    public ResponseEntity<String> moveFile(
            @RequestParam("sourceKey") String sourceKey,
            @RequestParam("destinationKey") String destinationKey) {

        String newKey = s3Service.moveOrRenameFile(sourceKey, destinationKey);
        return ResponseEntity.ok("Archivo movido/renombrado a: " + newKey);
    }

    @PostMapping("/reporte")
    public ResponseEntity<String> generarReporte() {
        String contenido = "Reporte generado automáticamente\n" +
                "Fecha: " + LocalDateTime.now() + "\n" +
                "Estado: OK\n" +
                "Descripción: Reporte de prueba del sistema de eventos Cloud Native.";

        String key = s3Service.uploadReporte("reporte_eventos", contenido);
        return ResponseEntity.ok("Reporte generado y subido a S3: " + key);
    }
}