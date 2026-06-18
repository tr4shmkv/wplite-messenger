package com.sahil.wplite.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin
public class UploadController {
    @PostMapping
    public ResponseEntity<String> uploadFile(
            @RequestParam("file")
            MultipartFile file
    ) throws IOException {
        String fileName =
                UUID.randomUUID() +
                "_" +
                file.getOriginalFilename();
        Path path =
                Paths.get(
                        "uploads",
                        fileName
                );
        Files.createDirectories(
                path.getParent()
        );
        Files.write(
                path,
                file.getBytes()
        );
        return ResponseEntity.ok(
                "/uploads/" +
                fileName
        );
    }
}