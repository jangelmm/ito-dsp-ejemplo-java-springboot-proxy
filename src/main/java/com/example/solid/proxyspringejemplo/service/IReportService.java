package com.example.solid.proxyspringejemplo.service;

public interface IReportService {
    String generatePublicReport();
    String generateAdminReport(); // Método sensible
}