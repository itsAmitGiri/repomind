package com.repomind.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.encrypt.AesGcmBytesEncryptor;
import org.springframework.security.crypto.encrypt.BytesEncryptor;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;

import java.nio.charset.StandardCharsets;
import java.util.HexFormat;

@Configuration
public class EncryptionConfig {

    @Bean
    public TextEncryptor textEncryptor() {
        String password = System.getenv("APP_ENCRYPTION_PASSWORD");

        String salt = System.getenv("APP_ENCRYPTION_SALT");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException("APP_ENCRYPTION_PASSWORD is not configured");
        }

        if (salt == null || salt.matches("[0-9a-fA-F]{16}")) {
            throw new IllegalStateException("APP_ENCRYPTION_SALT must be 16 hexadecimal characters");
        }

        BytesEncryptor delegate = AesGcmBytesEncryptor.withPassword(password, salt).build();

        return new TextEncryptor() {
            @Override
            public String encrypt(String text) {
                byte[] encryptedBytes = delegate.encrypt(text.getBytes(StandardCharsets.UTF_8));

                return HexFormat.of().formatHex(encryptedBytes);
            }

            @Override
            public String decrypt(String encryptedText) {
                byte[] encryptedBytes = HexFormat.of().parseHex(encryptedText);

                byte[] decryptedBytes = delegate.decrypt(encryptedBytes);

                return new String(decryptedBytes, StandardCharsets.UTF_8);
            }
        };
    }
}
