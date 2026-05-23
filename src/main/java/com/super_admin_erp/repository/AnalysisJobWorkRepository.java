package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.AnalysisJobWork;

@Repository
public interface AnalysisJobWorkRepository extends JpaRepository<AnalysisJobWork, String> {

    @Query(value = "SELECT job_work_id FROM analysis_job_work ORDER BY job_work_id DESC LIMIT 1", nativeQuery = true)
    String findLastAnalysisJobWorkId();

    @Query("SELECT j FROM AnalysisJobWork j WHERE j.analysisPO.analysisId = :analysisId ORDER BY j.Sno ASC")
    List<AnalysisJobWork> findByAnalysisId(@Param("analysisId") String analysisId);
    
    List<AnalysisJobWork> findByJobWorkIdIn(List<String> jobWorkIds);
    
    boolean existsByPoJobWork_PoJobWorkId(String poJobWorkId);


    Optional<AnalysisJobWork> findByAnalysisPO_AnalysisIdAndPoJobWork_PoJobWorkId(
            String analysisId,
            String poJobWorkId
    );

    List<AnalysisJobWork> findByAnalysisPO_AnalysisId(String analysisId);
    
}
