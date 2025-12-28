package com.cloud.demo.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum Topics {
    VIDEO_TOPIC("video-stream-v1");

    private final String topic;
}
