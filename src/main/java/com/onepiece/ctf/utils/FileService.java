package com.onepiece.ctf.utils;

import lombok.Getter;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;

@Service
public class FileService {

    @Getter
    public final Path baseAssetsDir = Paths.get("src/main/resources").toAbsolutePath();



    public ResponseEntity<Resource> serveFile(Path subDir, String filename, boolean asAttachment) {

        try {
            Path dirPath = baseAssetsDir.resolve(subDir).toAbsolutePath();
            Path filePath = dirPath.resolve(filename).normalize();

            if (!filePath.startsWith(dirPath) || !Files.exists(filePath) || Files.isDirectory(filePath)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            String contentType = Files.probeContentType(filePath);
            if (contentType == null) contentType = "application/octet-stream";

            InputStream inputStream = Files.newInputStream(filePath);
            InputStreamResource resource = new InputStreamResource(inputStream);

            HttpHeaders headers = new HttpHeaders();
            ContentDisposition disposition = asAttachment
                    ? ContentDisposition.attachment().filename(filePath.getFileName().toString()).build()
                    : ContentDisposition.inline().filename(filePath.getFileName().toString()).build();

            headers.setContentDisposition(disposition);
            headers.setContentType(MediaType.parseMediaType(contentType));
            headers.setContentLength(Files.size(filePath));

            return ResponseEntity.ok().headers(headers).body(resource);
        }
        catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(null);
        }

    }

    public ResponseEntity<Resource> serveFileWithoutValidationStream(Path subDir, String filename) {

        try {
            Path targetPath = baseAssetsDir.resolve(subDir).resolve(filename);

            File f = targetPath.toFile();
            if (!f.exists() || !f.isFile()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .contentType(MediaType.TEXT_PLAIN)
                        .body(null);
            }

            InputStream is = Files.newInputStream(targetPath, StandardOpenOption.READ);
            InputStreamResource resource = new InputStreamResource(is);

            String contentType = Files.probeContentType(targetPath);
            if (contentType == null) contentType = "application/octet-stream";

            HttpHeaders headers = new HttpHeaders();
            ContentDisposition disposition = ContentDisposition.inline()
                    .filename(targetPath.getFileName().toString())
                    .build();
            headers.setContentDisposition(disposition);
            headers.setContentType(MediaType.parseMediaType(contentType));
            headers.setContentLength(Files.size(targetPath));

            return ResponseEntity.ok().headers(headers).body(resource);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(null);
        }
    }
}
