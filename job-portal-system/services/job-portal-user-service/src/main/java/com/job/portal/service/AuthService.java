package com.job.portal.service;

import com.job.portal.payload.AuthResponse;
import com.job.portal.payload.LoginRequest;
import com.job.portal.payload.SignupRequest;

public interface AuthService {


    AuthResponse signup(SignupRequest req) throws Exception;
    AuthResponse login(LoginRequest req) throws Exception;

}
