package com.onepiece.ctf.controller.loguetown;

import com.onepiece.ctf.utils.FileService;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/loguetown/api/port")
public class PortController {

    private final FileService fileService;

    public PortController(FileService fileService) {
        this.fileService = fileService;
    }

    @GetMapping("/{id}/view")
    public ResponseEntity<Resource> viewStream(
            @PathVariable("id") String id,
            @RequestParam(name = "name", required = false, defaultValue = "manifest.txt") String name
    ) {
        Path subDir = Paths.get("static", "assets", "loguetown");

        if ("22220000".equals(id)) {
            return fileService.serveFileWithoutValidationStream(subDir, name);
        }

        return fileService.serveFile(subDir, name, false);
    }
}
