package com.job.portal.controller;

import com.job.portal.domain.UserRole;
import com.job.portal.dto.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping
    public ApiResponse HomeController() {
        return new ApiResponse(
                "Service for managing job postings, search and filtering --- " + UserRole.ROLE_EMPLOYER, true);
    }
}
