package com.procedure.documentationtool.service;

import com.procedure.documentationtool.dto.ProcedureDto;
import com.procedure.documentationtool.entity.Procedure;
import com.procedure.documentationtool.exception.ResourceNotFoundException;
import com.procedure.documentationtool.repository.ProcedureRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProcedureServiceTest {

    @Mock
    private ProcedureRepository procedureRepository;

    @InjectMocks
    private ProcedureService procedureService;

    private Procedure procedure;
    private ProcedureDto procedureDto;

    @BeforeEach
    void setUp() {
        // Using standard setters since .builder() is removed
        procedure = new Procedure();
        procedure.setId(1L);
        procedure.setTitle("Test Procedure");
        procedure.setDescription("Test Description");
        procedure.setStatus("ACTIVE");

        procedureDto = new ProcedureDto();
        procedureDto.setTitle("Test Procedure");
        procedureDto.setDescription("Test Description");
        procedureDto.setStatus("ACTIVE");
    }

    @Test
    void getAllProcedures_Success() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Procedure> page = new PageImpl<>(Collections.singletonList(procedure));
        when(procedureRepository.findAll(pageable)).thenReturn(page);

        Page<Procedure> result = procedureService.getAllProcedures(pageable);

        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        verify(procedureRepository).findAll(pageable);
    }

    @Test
    void getAllProcedures_Empty() {
        Pageable pageable = PageRequest.of(0, 10);
        when(procedureRepository.findAll(pageable)).thenReturn(Page.empty());

        Page<Procedure> result = procedureService.getAllProcedures(pageable);

        assertTrue(result.isEmpty());
    }

    @Test
    void getProcedure_Success() {
        when(procedureRepository.findById(1L)).thenReturn(Optional.of(procedure));

        Procedure result = procedureService.getProcedure(1L);

        assertEquals("Test Procedure", result.getTitle());
    }

    @Test
    void getProcedure_NotFound() {
        when(procedureRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> procedureService.getProcedure(1L));
    }

    @Test
    void createProcedure_Success() {
        when(procedureRepository.save(any(Procedure.class))).thenReturn(procedure);

        Procedure result = procedureService.createProcedure(procedureDto);

        assertNotNull(result);
        assertEquals("Test Procedure", result.getTitle());
        verify(procedureRepository).save(any(Procedure.class));
    }

    @Test
    void updateProcedure_Success() {
        when(procedureRepository.findById(1L)).thenReturn(Optional.of(procedure));
        when(procedureRepository.save(any(Procedure.class))).thenReturn(procedure);

        Procedure result = procedureService.updateProcedure(1L, procedureDto);

        assertNotNull(result);
        verify(procedureRepository).save(any(Procedure.class));
    }

    @Test
    void updateProcedure_NotFound() {
        when(procedureRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> procedureService.updateProcedure(1L, procedureDto));
    }

    @Test
    void deleteProcedure_Success() {
        when(procedureRepository.findById(1L)).thenReturn(Optional.of(procedure));
        doNothing().when(procedureRepository).delete(procedure);

        assertDoesNotThrow(() -> procedureService.deleteProcedure(1L));
        verify(procedureRepository).delete(procedure);
    }

    @Test
    void deleteProcedure_NotFound() {
        when(procedureRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> procedureService.deleteProcedure(1L));
    }

    @Test
    void createProcedure_VerifyResult() {
        when(procedureRepository.save(any(Procedure.class))).thenAnswer(i -> i.getArguments()[0]);

        Procedure result = procedureService.createProcedure(procedureDto);

        assertEquals(procedureDto.getTitle(), result.getTitle());
        assertEquals(procedureDto.getDescription(), result.getDescription());
    }
}
