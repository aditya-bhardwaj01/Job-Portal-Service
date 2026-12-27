package com.job.portal.mapper;

import com.job.portal.dto.JobCategoryResponse;
import com.job.portal.modal.JobCategory;

import java.util.List;
import java.util.stream.Collectors;

public class JobCategoryMapper {

    public static JobCategoryResponse toJobCategoryResponse(JobCategory jobCategory, boolean includeChildren) {

        List<JobCategoryResponse> subCategories = null;

        if (includeChildren && jobCategory.getSubCategories() != null) {
            subCategories = jobCategory.getSubCategories().stream()
                    .map(sub->toJobCategoryResponse(sub, false))
                    .collect(Collectors.toList());
        }



        return JobCategoryResponse.builder()
                .id(jobCategory.getId())
                .name(jobCategory.getName())
                .slug(jobCategory.getSlug())
                .description(jobCategory.getDescription())
                .iconUrl(jobCategory.getIconUrl())
                .active(jobCategory.getActive())
                .parentId(jobCategory.getParent() != null ? jobCategory.getParent().getId() : null)
                .parentName(jobCategory.getParent() != null ? jobCategory.getParent().getName() : null)
                .subCategories(subCategories)
                .createdAt(jobCategory.getCreatedAt())
                .build();
    }
}
