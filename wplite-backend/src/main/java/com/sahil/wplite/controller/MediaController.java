package com.sahil.wplite.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.sahil.wplite.service.MediaService;

@RestController
@RequestMapping("/api/media")
@CrossOrigin
public class MediaController {
    private final MediaService mediaService;
    public MediaController(
            MediaService mediaService
    ) {
        this.mediaService = mediaService;
    }
    @PostMapping("/upload")
    public ResponseEntity<
            Map<String, String>
            >
    uploadFile(
            @RequestParam(
                    "file"
            )
            MultipartFile file
    ) {
        String mediaUrl =
                mediaService
                        .uploadFile(
                                file
                        );
        return ResponseEntity.ok(
                Map.of(
                        "mediaUrl",
                        mediaUrl,
                        "fileName",
                        file.getOriginalFilename()
                )
        );
    }
}