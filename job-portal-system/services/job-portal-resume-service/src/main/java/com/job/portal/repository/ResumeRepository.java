package com.job.portal.repository;

import com.job.portal.modal.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    List<Resume> findByCandidateIdAndIsActiveTrue(Long candidateId);
    Optional<Resume> findByCandidateIdAndIsDefaultTrue(Long resumeId);
}
