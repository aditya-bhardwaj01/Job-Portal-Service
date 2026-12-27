package com.job.portal.dto.response;

import com.job.portal.domain.SocialPlatform;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class SocialLinkResponse {

    private SocialPlatform platform;
    private String url;
}
