package com.cloud.demo.kafka;

import com.cloud.demo.entity.Video;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EventProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void produceEvent(final VideoEvent event) {
        if (event.event() instanceof Video video) {
            log.info("Generating Video Event...");
            kafkaTemplate.send(event.topic().getTopic(), event.key().toString(), video);
        }
    }
}
