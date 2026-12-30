package com.job.portal.service.impl;

import com.job.portal.dto.ResumeSkillResponse;
import com.job.portal.modal.Resume;
import com.job.portal.payload.AddResumeSkillRequest;
import com.job.portal.repository.ResumeSkillRepository;
import com.job.portal.service.ResumeService;
import com.job.portal.service.ResumeSkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResumeSkillServiceImpl implements ResumeSkillService {
    private final ResumeSkillRepository resumeSkillRepository;
    private final ResumeService resumeService;
    @Override
    public ResumeSkillResponse addSkill(Long resumeId, Long candidateId, AddResumeSkillRequest req) throws Exception {
        Resume resume = resumeService.getResumeEntity(resumeId);

        assertOwner(resume, candidateId);
//        11:00
        return null;
    }

    @Override
    public List<ResumeSkillResponse> getSkills(Long resumeId) {
        return List.of();
    }

    @Override
    public ResumeSkillResponse updateSkill(Long skillId, Long resumeId, Long candidateId, AddResumeSkillRequest req) {
        return null;
    }

    @Override
    public void deleteSkill(Long skillId, Long resumeId, Long candidateId) {

    }

    private void assertOwner(Resume resume, Long candidateId) throws Exception {
        if (!resume.getCandidateId().equals(candidateId)) {
            throw new Exception("resume not found");
        }
    }
}
