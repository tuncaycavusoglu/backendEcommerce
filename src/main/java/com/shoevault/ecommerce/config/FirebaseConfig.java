package com.shoevault.ecommerce.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

import java.io.IOException;

@Configuration
public class FirebaseConfig {

    @Value("${firebase.config.path}")
    private Resource firebaseConfigPath;

    @PostConstruct
    public void initFirebase() {
        try {
            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseOptions options = FirebaseOptions.builder()
                        .setCredentials(GoogleCredentials.fromStream(firebaseConfigPath.getInputStream()))
                        .build();
                FirebaseApp.initializeApp(options);
                System.out.println("Firebase Admin SDK başarıyla başlatıldı.");
            }
        } catch (IOException e) {
            System.err.println("Firebase yapılandırma dosyası bulunamadı. Firebase devre dışı bırakıldı.");
            System.err.println("Hata: " + e.getMessage());
        }
    }
}
