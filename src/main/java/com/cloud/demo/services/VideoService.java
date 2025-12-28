package com.cloud.demo.services;

import com.cloud.demo.entity.Video;
import com.cloud.demo.enums.Topics;
import com.cloud.demo.enums.VideoStatus;
import com.cloud.demo.enums.Visibility;
import com.cloud.demo.kafka.EventProducerService;
import com.cloud.demo.kafka.VideoEvent;
import com.cloud.demo.requests.UploadCompleteRequest;
import com.cloud.demo.requests.VideoUploadInitRequest;
import com.cloud.demo.responses.VideoUploadInitResponse;
import com.cloud.demo.respository.VideoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class VideoService {

    private final VideoRepository videoRepository;
    private final FileUploadService uploadService;
    private final EventProducerService eventProducerService;

    public VideoUploadInitResponse initUpload(VideoUploadInitRequest request, UUID userId) {

        Video video = new Video();
        video.setTitle(request.title());
        video.setDescription(request.description());
        video.setUploaderId(userId);
        video.setStatus(VideoStatus.UPLOADING);
        video.setCreatedAt(LocalDateTime.now());
        video.setVisibility(Visibility.PRIVATE);
        String uploadUrl = uploadService.generatePreSignedUrl(video.getUuid());
        video.setVideoUrl(uploadUrl);
        video = videoRepository.save(video);

        return new VideoUploadInitResponse(
                video.getUuid(),
                uploadUrl,
                900L, null,VideoStatus.UPLOADING, Visibility.PRIVATE
        );
    }

    public void completeUpload(UploadCompleteRequest request, UUID userId) throws AccessDeniedException {
        Video video = videoRepository.findById(request.videoUuid()).orElseThrow();

        if (!video.getUploaderId().equals(userId)) {
            throw new AccessDeniedException("Not owner");
        }

        video.setDuration(request.duration());
        video.setStatus(VideoStatus.READY);
        video.setUpdatedAt(LocalDateTime.now());
        videoRepository.save(video);

        /*{
            "videoId": "c12a-9f33",
            "uploaderId": "auth0|64ad91fa",
            "event": "VIDEO_UPLOADED"
        }
        Consumed by:
        Transcoding
        Recommendation
        Analytics
        Notification*/

        eventProducerService.produceEvent(
                new VideoEvent(video.getUuid(), Topics.VIDEO_TOPIC, video));
    }

    public void uploadVideo(MultipartFile file, UUID userId, UUID videoUuid) throws AccessDeniedException {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("File is empty");
        }

       if (!file.getContentType().startsWith("video/")) {
            throw new IllegalArgumentException("Only video files are allowed");
        }

        Video video = videoRepository.findById(videoUuid).orElseThrow();
        if (!video.getUploaderId().equals(userId)) {
            throw new AccessDeniedException("Not owner");
        }

        String originalFileName = file.getOriginalFilename();
        String extension = originalFileName.substring(originalFileName.lastIndexOf("."));
        String storedFileName = video.getUuid() + extension;

        uploadService.upload(file, storedFileName);

        video.setStoredFileName(storedFileName);
        video.setSize(file.getSize());
        video.setUpdatedAt(LocalDateTime.now());
        videoRepository.save(video);
    }
}
