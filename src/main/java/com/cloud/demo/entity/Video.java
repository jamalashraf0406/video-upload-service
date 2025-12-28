package com.cloud.demo.entity;

import com.cloud.demo.enums.VideoStatus;
import com.cloud.demo.enums.Visibility;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "video")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    private String title;
    private String description;

    private String videoUrl;        // CDN URL
    private String thumbnailUrl;

    private Long duration;          // seconds
    private Long size;

    @Enumerated(EnumType.STRING)
    private VideoStatus status;     // UPLOADING, PROCESSING, READY

    @Enumerated(EnumType.STRING)
    private Visibility visibility;  // PUBLIC, PRIVATE, UNLISTED

    private UUID uploaderId;
    private String storedFileName;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
