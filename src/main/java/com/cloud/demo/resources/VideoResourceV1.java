package com.cloud.demo.resources;

import com.cloud.demo.requests.UploadCompleteRequest;
import com.cloud.demo.requests.VideoUploadInitRequest;
import com.cloud.demo.responses.VideoUploadInitResponse;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.AccessDeniedException;
import java.util.UUID;

@RequestMapping("/videos")
public interface VideoResourceV1 {


    @PostMapping("/upload/init")
    VideoUploadInitResponse initUpload(
            @RequestBody VideoUploadInitRequest request,
            @RequestHeader("X-USER-ID") UUID userId
    );

    @PostMapping(value = "/upload/{uuid}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    ResponseEntity<?> uploadVideo(
            @RequestParam("file") MultipartFile file,
            @RequestHeader("X-USER-ID") UUID userId,
            @PathVariable("uuid") UUID videoUuid) throws AccessDeniedException;

    @PostMapping("/upload/complete")
    void completeUpload(
            @RequestBody UploadCompleteRequest request,
            @RequestHeader("X-USER-ID") UUID userId
    );

    @GetMapping
    ResponseEntity<String> getVideo();
}
