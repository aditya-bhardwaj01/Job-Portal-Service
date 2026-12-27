package com.job.portal.dto.response;

import com.job.portal.domain.CompanySize;
import com.job.portal.domain.CompanyStatus;
import com.job.portal.domain.CompanyType;
import com.job.portal.domain.IndustryType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyResponse {

    private Long id;

    private String name;

    private String slug;

    private String tagline;

    private String description;

    private String logoUrl;

    private String coverImageUrl;

    private String website;

    private Integer foundedYear;

    private String email;

    private String phone;

    private CompanySize companySize;

    private CompanyType companyType;
    private IndustryType industryType;
    private CompanyStatus status;
    private String registrationNumber;

    private Long ownerId;
    private Boolean active;
    private Boolean verified;

    private List<SocialLinkResponse> socialLinks;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime verifiedAt;
}
