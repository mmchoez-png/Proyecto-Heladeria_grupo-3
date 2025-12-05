package com.Sistemaheladeria.Sistemaheladeria.controller;

import org.springframework.core.io.Resource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.util.StreamUtils;

import java.io.IOException;
import java.nio.file.Path;

@Controller
public class ImagController {

   private static final String RUTA_ALMACENAMIENTO_IMAGENES = "C:/Users/Home/Desktopheladeria/heladeria-uploads-final/"; // ¡Asegúrate de agregar la barra final /!

@GetMapping("/productos/imagen/{nombreImagen}")
public ResponseEntity<byte[]> getImagenProducto(@PathVariable String nombreImagen) {
    
    Resource recurso = null;
        String tipoContenido = null;

        try {
            // --- 1. INTENTAR CARGAR DESDE LA RUTA DEL DISCO (IMÁGENES SUBIDAS) ---
            Path rutaArchivo = java.nio.file.Paths.get(RUTA_ALMACENAMIENTO_IMAGENES).resolve(nombreImagen);
            Resource recursoDisco = new org.springframework.core.io.UrlResource(rutaArchivo.toUri());

            if (recursoDisco.exists() && recursoDisco.isReadable()) {
                recurso = recursoDisco;

                // Intentamos determinar el tipo MIME dinámicamente del archivo en el disco
                try {
                    tipoContenido = java.nio.file.Files.probeContentType(rutaArchivo);
                } catch (IOException ignored) {
                }
                if (tipoContenido == null) {
                    tipoContenido = determinarTipoMime(nombreImagen);
                }

            } else {
                // --- 2. INTENTAR CARGAR DESDE RECURSOS ESTATICOS (Static/ - placeholders) ---
                String rutaBase = "Static/";
                Resource recursoEstatico = new ClassPathResource(rutaBase + nombreImagen);

                if (recursoEstatico.exists() && recursoEstatico.isReadable()) {
                    recurso = recursoEstatico;
                    tipoContenido = determinarTipoMime(nombreImagen);
                }
            }

            if (recurso != null) {
                // Leer el archivo de imagen en un array de bytes
                byte[] imagenBytes = StreamUtils.copyToByteArray(recurso.getInputStream());

                // Construir y devolver la respuesta
                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(tipoContenido))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + recurso.getFilename() + "\"")
                        .body(imagenBytes);
            } else {
                // No se encontró en ninguna de las dos ubicaciones
                System.out.println("ADVERTENCIA: Archivo de imagen NO encontrado en ninguna ruta: " + nombreImagen);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }
        } catch (IOException e) {
            System.err.println("Error al servir la imagen: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    /**
     * Función auxiliar para determinar el tipo MIME basado en la extensión del archivo.
     */
    private String determinarTipoMime(String nombreArchivo) {
        nombreArchivo = nombreArchivo.toLowerCase();
        if (nombreArchivo.endsWith(".png")) {
            return "image/png";
        } else if (nombreArchivo.endsWith(".jpg") || nombreArchivo.endsWith(".jpeg")) {
            return "image/jpeg";
        }
        return MediaType.APPLICATION_OCTET_STREAM_VALUE; // Por defecto
    }
}