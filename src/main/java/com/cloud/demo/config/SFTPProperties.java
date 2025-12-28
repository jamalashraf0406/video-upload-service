package com.cloud.demo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "kali.sftp")
public class SFTPProperties {
    private String host;
    private int port;
    private String username;
    private String password;
    private String uploadDir;

}
