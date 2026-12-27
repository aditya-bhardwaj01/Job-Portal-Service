package com.job.portal.service;

import com.job.portal.dto.response.UserResponse;
import com.job.portal.modal.User;
import com.job.portal.payload.UpdateUserRequest;

import java.util.List;

public interface UserService {
    User getUserByEmail(String email) throws Exception;

    User getUserById(Long id);

    List<User> getAllUsers();

    UserResponse updateProfile(String email, UpdateUserRequest req) throws Exception;

//    admin action

    UserResponse suspendUser(Long id);
    UserResponse activateUser(Long id);
    UserResponse deleteUser(Long id);
}
