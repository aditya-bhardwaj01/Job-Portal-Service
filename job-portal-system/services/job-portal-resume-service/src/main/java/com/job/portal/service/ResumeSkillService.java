package com.job.portal.service;

import com.job.portal.dto.ResumeSkillResponse;
import com.job.portal.payload.AddResumeSkillRequest;

import java.util.List;

public interface ResumeSkillService {

    ResumeSkillResponse addSkill(Long resumeId, Long candidateId, AddResumeSkillRequest req) throws Exception;

    List<ResumeSkillResponse> getSkills(Long resumeId);

    ResumeSkillResponse updateSkill(
            Long skillId, Long resumeId, Long candidateId, AddResumeSkillRequest req
    );

    void deleteSkill(Long skillId, Long resumeId, Long candidateId);

}
