package com.procedure.documentationtool.repository;

import com.procedure.documentationtool.entity.Procedure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProcedureRepository extends JpaRepository<Procedure, Long> {

    List<Procedure> findByStatus(String status);

    List<Procedure> findByCategory(String category);

    List<Procedure> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT p FROM Procedure p WHERE p.category = :category AND p.status = :status")
    List<Procedure> findByCategoryAndStatus(@Param("category") String category, @Param("status") String status);
}