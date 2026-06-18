package com.sahil.wplite.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class MediaService {
    private static final String
            UPLOAD_DIR = "uploads";
    public String uploadFile(
            MultipartFile file
    ) {
        try {
            Path uploadPath =
                    Paths.get(
                            UPLOAD_DIR
                    );
            if (!Files.exists(
                    uploadPath
            )) {
                Files.createDirectories(
                        uploadPath
                );
            }
            String fileName =
                    System.currentTimeMillis()
                            + "_"
                            + file.getOriginalFilename();
            Path filePath =
                    uploadPath.resolve(
                            fileName
                    );
            Files.copy(
                    file.getInputStream(),
                    filePath,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );
            return "uploads/"
                    + fileName;
        } catch (
                IOException e
        ) {
            throw new RuntimeException(
                    "Failed to upload file"
            );
        }
    }
}