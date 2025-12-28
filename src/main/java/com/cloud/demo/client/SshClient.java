package com.cloud.demo.client;

import com.cloud.demo.config.SFTPProperties;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import lombok.extern.slf4j.Slf4j;

import java.io.InputStream;
import java.util.Properties;

@Slf4j
public class SshClient implements AutoCloseable {

    private final Session session;
    private final ChannelSftp channel;

    public SshClient(SFTPProperties config) {

        try {
            JSch jsch = new JSch();
            session = jsch.getSession(
                    config.getUsername(),
                    config.getHost(),
                    config.getPort()
            );

            session.setPassword(config.getPassword());

            Properties props = new Properties();
            props.put("StrictHostKeyChecking", "no");
            session.setConfig(props);
            session.connect();

            channel = (ChannelSftp) session.openChannel("sftp");
            channel.connect();

            log.info("SSH Channel Opened....");
        } catch (Exception e) {
            throw new RuntimeException("Failed to create SSH connection", e);
        }
    }

    public void upload(InputStream inputStream, String remotePath) {
        try {
            channel.put(inputStream, remotePath);
            log.info("File uploaded at: {}", remotePath);
        } catch (SftpException e) {
            throw new RuntimeException("Upload failed", e);
        }
    }

    @Override
    public void close() {
        if (channel != null && channel.isConnected()) {
            channel.disconnect();
        }
        if (session != null && session.isConnected()) {
            session.disconnect();
        }
    }
}
