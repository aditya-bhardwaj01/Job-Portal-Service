package com.job.portal.controller;

import com.job.portal.domain.UserRole;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping
    public  String HomeController() {
        return "Welcome to Job Portal User Service!"+ UserRole.ROLE_ADMIN;
    }
}
