package com.taskflow.service;

import com.taskflow.dto.LoginRequest;
import com.taskflow.dto.RegisterRequest;

public interface AuthService {

    void register(RegisterRequest request);

    String login(LoginRequest request);
}
