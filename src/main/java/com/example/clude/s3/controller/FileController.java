package com.example.clude.s3.controller;

import com.example.clude.s3.dto.FileDownloadUrlResponse;
import com.example.clude.s3.dto.FileUploadResponse;
import com.example.clude.s3.service.S3Service;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.net.URL;

@RestController
@RequiredArgsConstructor
public class FileController {
    private final S3Service s3Service;

    @PostMapping("/api/members/{memberId}/profile-image")
    public ResponseEntity<FileUploadResponse> upload(@RequestParam("file") MultipartFile file, @PathVariable("memberId") Long memberId) {
        String key = s3Service.upload(file);
        return ResponseEntity.ok().body(new FileUploadResponse(key));
    }

    @GetMapping("api/members/{memberId}/profile-image")
    public ResponseEntity<FileDownloadUrlResponse> getDownloadUrl(@RequestParam String key, @PathVariable("memberId") Long memberId) {
        URL url = s3Service.getDownloadUrl(key);
        return ResponseEntity.ok(new FileDownloadUrlResponse(url.toString()));
    }

}
