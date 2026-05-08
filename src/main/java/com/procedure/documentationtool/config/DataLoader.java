package com.procedure.documentationtool.config;

import com.procedure.documentationtool.entity.Procedure;
import com.procedure.documentationtool.repository.ProcedureRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProcedureRepository procedureRepository;

    // Standard Constructor Injection (Fixes @RequiredArgsConstructor error)
    public DataLoader(ProcedureRepository procedureRepository) {
        this.procedureRepository = procedureRepository;
    }

    @Override
    public void run(String... args) {
        if (procedureRepository.count() == 0) {
            for (int i = 1; i <= 30; i++) {
                // Using standard constructor instead of .builder()
                Procedure procedure = new Procedure(
                    "Standard Operating Procedure " + i,
                    "Detailed guidelines and steps for procedure " + i + ". This document ensures compliance and safety across all departments.",
                    (i % 2 == 0 ? "Safety" : "Operations"),
                    (i % 3 == 0 ? "DRAFT" : "ACTIVE"),
                    LocalDateTime.now().plusDays(i)
                );

                procedureRepository.save(procedure);
            }
        }
    }
}