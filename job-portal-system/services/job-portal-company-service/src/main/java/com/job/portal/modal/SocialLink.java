package com.job.portal.modal;

import com.job.portal.domain.SocialPlatform;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Entity;
import lombok.*;

@Embeddable
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class SocialLink {

    private SocialPlatform platform;
    private String url;
}
