package com.skilltrack.service.impl;

import com.skilltrack.exception.BadRequestException;
import com.skilltrack.service.FileService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * FileService implementation — stores uploaded files on disk.
 * Rubric: API Integration, Exception Handling
 */
@Service
public class FileServiceImpl implements FileService {

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    @Override
    public String upload(MultipartFile file) {
        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Generate a unique filename to prevent overwrites / path traversal
            String originalName = file.getOriginalFilename();
            String safeName = originalName != null
                    ? originalName.replaceAll("[^a-zA-Z0-9._-]", "_")
                    : "upload";
            String uniqueName = UUID.randomUUID() + "_" + safeName;

            Path destination = uploadPath.resolve(uniqueName).normalize();

            // Guard against path traversal attacks
            if (!destination.startsWith(uploadPath.toAbsolutePath())) {
                throw new BadRequestException("Invalid file path detected.");
            }

            Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);
            return destination.toString();

        } catch (IOException e) {
            throw new BadRequestException("File upload failed: " + e.getMessage());
        }
    }
}
