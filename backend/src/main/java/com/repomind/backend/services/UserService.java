package com.repomind.backend.services;

import com.repomind.backend.entity.User;

import java.util.UUID;

public interface UserService {
    User requireById(UUID id);
    String decryptAccessToken(User user);
}
