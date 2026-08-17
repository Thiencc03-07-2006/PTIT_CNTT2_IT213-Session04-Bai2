package com.example.incident;

import com.example.incident.dto.IncidentExtraction;
import com.example.incident.entity.IncidentReport;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class IncidentApplication {

    public static void main(String[] args) {
        SpringApplication.run(IncidentApplication.class, args);
    }

    @Bean
    CommandLineRunner demo() {
        return args -> {
            IncidentExtraction extraction = new IncidentExtraction(
                    "Nguyễn Văn A",
                    "29A-12345",
                    "ACCIDENT",
                    "Va chạm nhẹ với xe phía trước",
                    "Hà Nội",
                    "2026-08-17T20:30:00"
            );

            IncidentReport report = new IncidentReport(
                    extraction.driverName(),
                    extraction.vehicleNumber(),
                    extraction.incidentType(),
                    extraction.description(),
                    extraction.location(),
                    LocalDateTime.parse(extraction.incidentTime())
            );

            System.out.println("=== INCIDENT EXTRACTION DEMO ===");
            System.out.println("DTO: " + extraction);
            System.out.println("Entity driver: " + report.getDriverName());
            System.out.println("Entity vehicle: " + report.getVehicleNumber());
            System.out.println("Entity type: " + report.getIncidentType());
            System.out.println("Class initialization successful!");
        };
    }
}