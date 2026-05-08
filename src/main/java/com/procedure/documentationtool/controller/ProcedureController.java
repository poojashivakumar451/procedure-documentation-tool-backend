package com.procedure.documentationtool.controller;

import com.procedure.documentationtool.dto.ProcedureDto;
import com.procedure.documentationtool.entity.Procedure;
import com.procedure.documentationtool.service.ProcedureService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/procedures")
public class ProcedureController {

    private final ProcedureService procedureService;

    public ProcedureController(ProcedureService procedureService) {
        this.procedureService = procedureService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<Procedure>> getAll(
            @PageableDefault(size = 100) Pageable pageable) {
        // Converting Page to List to resolve Swagger 500 definition error
        return ResponseEntity.ok(procedureService.getAllProcedures(pageable).getContent());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Procedure> getById(@PathVariable Long id) {
        return ResponseEntity.ok(procedureService.getProcedure(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Procedure> create(@Valid @RequestBody ProcedureDto dto) {
        return new ResponseEntity<>(procedureService.createProcedure(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Procedure> update(
            @PathVariable Long id, 
            @Valid @RequestBody ProcedureDto dto) {
        return ResponseEntity.ok(procedureService.updateProcedure(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        procedureService.deleteProcedure(id);
        return ResponseEntity.noContent().build();
    }
}