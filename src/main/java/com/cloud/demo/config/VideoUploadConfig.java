package com.cloud.demo.config;

import com.cloud.demo.services.FileUploadService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(SFTPProperties.class)
@ConditionalOnProperty(
        prefix = "feature.ssh.upload",
        name = "enabled",
        havingValue = "true"
)
public class VideoUploadConfig {

    @Bean
    public FileUploadService sftpService(SFTPProperties properties) {
        return new FileUploadService(properties);
    }

}
