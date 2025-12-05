package com.Sistemaheladeria.Sistemaheladeria; // Revisa que este sea tu paquete real

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Asegúrate de que tu clase principal implemente WebMvcConfigurer
@SpringBootApplication
public class SistemaheladeriaApplication implements WebMvcConfigurer {

    public static void main(String[] args) {
        SpringApplication.run(SistemaheladeriaApplication.class, args);
    }

    // SOBREESCRIBE ESTE MÉTODO
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Mapea la URL /productos/imagen/ a la carpeta absoluta en tu sistema.
        // El "file:///" es crucial para rutas absolutas en Windows.
        registry.addResourceHandler("/productos/imagen/")
                .addResourceLocations("file:///C:/heladeria-uploads/");
    }
}
