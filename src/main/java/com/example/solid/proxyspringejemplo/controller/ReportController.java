package com.example.solid.proxyspringejemplo.controller;

import com.example.solid.proxyspringejemplo.service.IReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    // El cliente (Controlador) depende de la interfaz (Subject)
    private final IReportService reportService;

    // Spring inyecta el PROXY aquí, no la implementación real
    public ReportController(IReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/public")
    public ResponseEntity<String> getPublicReport() {
        // El proxy siempre permite esta llamada
        return ResponseEntity.ok(reportService.generatePublicReport());
    }

    @GetMapping("/admin")
    public ResponseEntity<String> getAdminReport() {
        // El proxy comprobará los permisos ANTES de llamar al método real
        try {
            return ResponseEntity.ok(reportService.generateAdminReport());
        } catch (Exception e) {
            // Si el proxy deniega el acceso, lanzará AccessDeniedException
            return ResponseEntity.status(403).body("Acceso Denegado: " + e.getMessage());
        }
    }
}