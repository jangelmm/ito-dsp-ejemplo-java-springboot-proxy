package com.example.solid.proxyspringejemplo.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class ReportServiceImpl implements IReportService {

    @Override
    public String generatePublicReport() {
        return "Éxito: Este es un reporte PÚBLICO.";
    }

    // ¡Aquí está la magia del Proxy!
    // Esta anotación le dice a Spring Security que cree un Proxy
    // y verifique los permisos ANTES de llamar a este método.
    @PreAuthorize("hasRole('ADMIN')")
    @Override
    public String generateAdminReport() {
        // Esta lógica solo se ejecuta si el proxy da permiso
        return "Éxito: Este es un reporte SECRETO de Administrador.";
    }
}