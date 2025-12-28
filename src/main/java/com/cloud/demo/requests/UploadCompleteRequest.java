package com.cloud.demo.requests;

import java.util.UUID;

public record UploadCompleteRequest(UUID videoUuid, Long duration) {
}
