package com.repomind.backend.serviceImpl;

import com.repomind.backend.entity.User;
import com.repomind.backend.repository.UserRepository;
import com.repomind.backend.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final TextEncryptor encryptor;

    @Transactional(readOnly = true)
    public User requireById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User Not Found"));
    }

    public String decryptAccessToken(User user) {
        return encryptor.decrypt(user.getAccessToken());
    }
}
