package com.shoevault.ecommerce.controller;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.entity.AppUser;
import com.shoevault.ecommerce.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/sync")
    public ResponseEntity<UserDTO> syncUser(
            @Valid @RequestBody AuthSyncDTO dto,
            Authentication authentication) {
        String firebaseUid = authentication.getName();

        AppUser user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseGet(() -> {
                    AppUser newUser = AppUser.builder()
                            .firebaseUid(firebaseUid)
                            .email(dto.getEmail())
                            .displayName(dto.getDisplayName())
                            .role("USER")
                            .build();
                    return userRepository.save(newUser);
                });

        // Güncelleme
        if (dto.getDisplayName() != null && !dto.getDisplayName().equals(user.getDisplayName())) {
            user.setDisplayName(dto.getDisplayName());
            user = userRepository.save(user);
        }

        // Rol güncelleme (E-postada 'admin' geçiyorsa rolü ADMIN yap)
        if (user.getEmail() != null && user.getEmail().toLowerCase().contains("admin") && !"ADMIN".equals(user.getRole())) {
            user.setRole("ADMIN");
            user = userRepository.save(user);
        }

        return ResponseEntity.ok(UserDTO.builder()
                .id(user.getId())
                .firebaseUid(user.getFirebaseUid())
                .email(user.getEmail())
                .displayName(user.getDisplayName())
                .role(user.getRole())
                .build());
    }

    @GetMapping("/me")
    public ResponseEntity<UserDTO> getCurrentUser(Authentication authentication) {
        String firebaseUid = authentication.getName();
        AppUser user = userRepository.findByFirebaseUid(firebaseUid)
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        return ResponseEntity.ok(UserDTO.builder()
                .id(user.getId())
                .firebaseUid(user.getFirebaseUid())
                .email(user.getEmail())
                .displayName(user.getDisplayName())
                .role(user.getRole())
                .build());
    }
}
