package com.cloud.demo.services;


import com.cloud.demo.client.SshClient;
import com.cloud.demo.config.SFTPProperties;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

public record FileUploadService(SFTPProperties properties) {

    public void upload(MultipartFile file, String fileName) {
        try (SshClient client = new SshClient(this.properties)) {
            client.upload(
                    file.getInputStream(),
                    this.properties.getUploadDir() + fileName
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String generatePreSignedUrl(UUID videoId) {
        // AWS S3 / GCS / MinIO
        return "http://localhost:8080/video/upload/" + videoId;
    }
}
