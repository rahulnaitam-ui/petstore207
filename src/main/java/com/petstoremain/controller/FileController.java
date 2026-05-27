package com.petstoremain.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/files")
@CrossOrigin("*")
public class FileController {

    @Value("${file.upload-dir}")
    private String uploadDir;

    // Upload File
    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file) {

        try {

            Path path = Paths.get(uploadDir);

            if (!Files.exists(path)) {
                Files.createDirectories(path);
            }

            Path filePath = path.resolve(file.getOriginalFilename());

            Files.copy(file.getInputStream(), filePath);

            return "File Uploaded Successfully";

        } catch (IOException e) {
            return "Upload Failed";
        }
    }

    // Download File
    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable String filename) throws IOException {

        Path filePath = Paths.get(uploadDir).resolve(filename);

        Resource resource = new UrlResource(filePath.toUri());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + filename + "\"")
                .body(resource);
    }
}
