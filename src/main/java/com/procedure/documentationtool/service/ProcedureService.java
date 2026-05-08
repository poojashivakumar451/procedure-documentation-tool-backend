package com.procedure.documentationtool.service;

import com.procedure.documentationtool.dto.ProcedureDto;
import com.procedure.documentationtool.entity.Procedure;
import com.procedure.documentationtool.exception.ResourceNotFoundException;
import com.procedure.documentationtool.repository.ProcedureRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProcedureService {

    private final ProcedureRepository procedureRepository;

    public ProcedureService(ProcedureRepository procedureRepository) {
        this.procedureRepository = procedureRepository;
    }

    public Page<Procedure> getAllProcedures(Pageable pageable) {
        return procedureRepository.findAll(pageable);
    }

    public Procedure getProcedure(Long id) {
        return procedureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Procedure not found with id: " + id));
    }

    @Transactional
    public Procedure createProcedure(ProcedureDto dto) {
        Procedure procedure = new Procedure(
                dto.getTitle(),
                dto.getDescription(),
                dto.getCategory(),
                (dto.getStatus() != null ? dto.getStatus() : "DRAFT"),
                dto.getDeadline()
        );

        return procedureRepository.save(procedure);
    }

    @Transactional
    public Procedure updateProcedure(Long id, ProcedureDto dto) {
        Procedure existingProcedure = getProcedure(id);

        existingProcedure.setTitle(dto.getTitle());
        existingProcedure.setDescription(dto.getDescription());
        existingProcedure.setCategory(dto.getCategory());
        if (dto.getStatus() != null) {
            existingProcedure.setStatus(dto.getStatus());
        }
        if (dto.getDeadline() != null) {
            existingProcedure.setDeadline(dto.getDeadline());
        }

        return procedureRepository.save(existingProcedure);
    }

    @Transactional
    public void deleteProcedure(Long id) {
        Procedure procedure = getProcedure(id);
        procedureRepository.delete(procedure);
    }
}