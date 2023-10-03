package com.rtz.p2p;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
@Configuration
@AllArgsConstructor
@NoArgsConstructor
public class AppConfig {
    @Getter
    @Value("${app.app.name}")
    private String appName;
    @Getter
    @Value("${app.mode}")
    private String mode;
    @Getter
    @Value("${app.app.port}")
    private String port;
    @Getter
    @Value("${app.file.send}")
    private String sendFilePath;
    @Getter
    @Value("${app.file.receive}")
    private String receiveFilePath;
    @Getter
    @Value("${app.folder.receive}")
    private String receiveFolderPath;
    @Getter
    @Value("${app.folder.send}")
    private String sendFolderPath;
    @Getter
    @Value("${app.ip.peer}")
    private String ipForPeer;

    public String getAppName() {
        return appName;
    }

    public String getSendFilePath() {
        return sendFilePath;
    }

    public String getReceiveFilePath() {
        return receiveFilePath;
    }

    public String getReceiveFolderPath() {
        return receiveFolderPath;
    }

    public String getSendFolderPath() {
        return sendFolderPath;
    }

    public String getIpForPeer() {
        return ipForPeer;
    }

    public String getPort() {
        return port;
    }

    public String getMode() {
        return mode;
    }
}
