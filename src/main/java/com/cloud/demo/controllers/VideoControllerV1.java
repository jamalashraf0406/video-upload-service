package com.cloud.demo.controllers;

import com.cloud.demo.requests.UploadCompleteRequest;
import com.cloud.demo.requests.VideoUploadInitRequest;
import com.cloud.demo.resources.VideoResourceV1;
import com.cloud.demo.responses.VideoUploadInitResponse;
import com.cloud.demo.services.VideoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.AccessDeniedException;
import java.util.Map;
import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
public class VideoControllerV1 implements VideoResourceV1 {

    private final VideoService videoService;

    @Override
    public ResponseEntity<?> uploadVideo(MultipartFile file, UUID userId, UUID videoUuid) {
        try {
            videoService.uploadVideo(file, userId, videoUuid);
        } catch (AccessDeniedException e) {
            throw new RuntimeException(e);
        }

        return ResponseEntity.ok(Map.of(
                "videoId", videoUuid,
                "message", "Video uploaded successfully"
        ));
    }

    @Override
    public VideoUploadInitResponse initUpload(VideoUploadInitRequest request, UUID userId) {
        return videoService.initUpload(request, userId);
    }


    @Override
    public void completeUpload(UploadCompleteRequest request, UUID userId) {
        try {
            this.videoService.completeUpload(request, userId);
        } catch (AccessDeniedException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public ResponseEntity<String> getVideo() {
        return ResponseEntity.ok("Returned Uploaded Videos");
    }
}
