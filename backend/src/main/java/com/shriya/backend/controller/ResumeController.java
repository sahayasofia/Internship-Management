package com.shriya.backend.controller;

import com.shriya.backend.dto.ResumeUploadResponse;
import com.shriya.backend.service.ResumeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/resume")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;

    @PostMapping("/upload/{userId}")
    public ResumeUploadResponse uploadResume(

            @PathVariable Long userId,

            @RequestParam("file") MultipartFile file

    ) throws Exception {

        return resumeService.uploadResume(userId, file);

    }

    // Send the real reason back to the frontend instead of a bare 500

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(IllegalArgumentException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of("message", ex.getMessage()));

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleUploadFailure(Exception ex) {

        log.error("Resume upload failed", ex);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("message", "Resume upload failed: " + ex.getMessage()));

    }

}
