package com.skilltrack.controller;

import com.skilltrack.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/files")
@CrossOrigin
@RequiredArgsConstructor
public class FileController {

    private final FileService service;

    @PostMapping
    public String upload(@RequestParam MultipartFile file) {
        return service.upload(file);
    }

}
