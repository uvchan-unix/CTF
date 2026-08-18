package com.onepiece.ctf.service.loguetown;

import com.onepiece.ctf.utils.FileService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.util.Optional;

@Service
public class MarketService {

    private final FileService fileService;
    private static final String CHEST_PASSWORD = "4980";

    public MarketService(FileService fileService) {
        this.fileService = fileService;
    }

    public Optional<ResponseEntity<Resource>> unlockChest(String password) throws IOException {
        if (CHEST_PASSWORD.equals(password)) {
            // Absolute path to the ZIP file
            Path filePath = Path.of("assets/chest.zip").toAbsolutePath();

            if (!filePath.toFile().exists()) {
                return Optional.empty();
            }

            Resource resource;
            try {
                resource = new UrlResource(filePath.toUri());
            } catch (MalformedURLException e) {
                return Optional.empty();
            }

            return Optional.of(ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + filePath.getFileName().toString() + "\"")
                    .body(resource));
        }
        return Optional.empty();
    }

    public boolean isChestUnlocked(HttpServletRequest request) {

        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if ("chestUnlocked".equals(cookie.getName()) && "true".equals(cookie.getValue())) {
                    return true;
                }
            }
        }

        return false;
    }
}
