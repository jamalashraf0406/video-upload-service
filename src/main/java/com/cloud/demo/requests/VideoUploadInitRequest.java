package com.cloud.demo.requests;

public record VideoUploadInitRequest(
        String title,
        String description,
        String fileName,
        String contentType
) {}
