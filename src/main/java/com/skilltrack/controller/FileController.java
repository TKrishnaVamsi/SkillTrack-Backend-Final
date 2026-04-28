package com.skilltrack.controller;

import com.skilltrack.exception.BadRequestException;
import com.skilltrack.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * File upload controller — handles certificate file uploads.
 * Rubric: API Integration, Exception Handling
 */
@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class FileController {

    private static final long MAX_SIZE_BYTES = 5 * 1024 * 1024; // 5 MB
    private static final java.util.Set<String> ALLOWED_TYPES = java.util.Set.of(
            "application/pdf",
            "image/jpeg",
            "image/png"
    );

    private final FileService service;

    /**
     * POST /files — Upload a certificate file (PDF, JPG, or PNG; max 5 MB).
     * Returns JSON with { "path": "..." } on success.
     * Throws 400 for missing file, unsupported type, or oversized file.
     */
    @PostMapping
    public ResponseEntity<Map<String, String>> upload(@RequestParam MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new BadRequestException("No file provided. Please select a file to upload.");
        }

        String contentType = file.getContentType();
        if (contentType == null || !ALLOWED_TYPES.contains(contentType)) {
            throw new BadRequestException("Unsupported file type. Please upload a PDF, JPEG, or PNG.");
        }

        if (file.getSize() > MAX_SIZE_BYTES) {
            throw new BadRequestException("File size exceeds the 5 MB limit.");
        }

        String storedPath = service.upload(file);
        return ResponseEntity.ok(Map.of("path", storedPath));
    }
}
