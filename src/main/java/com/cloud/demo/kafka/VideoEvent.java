package com.cloud.demo.kafka;

import com.cloud.demo.enums.Topics;

import java.util.UUID;

public record VideoEvent(
        UUID key,
        Topics topic,
        Object event) {
}
