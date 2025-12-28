package com.cloud.demo.responses;

import com.cloud.demo.enums.VideoStatus;
import com.cloud.demo.enums.Visibility;

import java.util.UUID;

public record VideoUploadInitResponse(
        UUID videoUuid,
        String videoUrl,
        Long duration,
        String thumbnailUrl,
        VideoStatus status,
        Visibility visibility
) {}
