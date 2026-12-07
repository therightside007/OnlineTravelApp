package com.miitotravel.config;

import java.nio.file.Path;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private String nodeRoot = "..";
    private String jwtSecret = "a1A!s2S@d3D#f4F$";
    private long jwtExpirationMs = 86_400_000L;
    private int socketPort = 9092;

    public Path nodeRoot() {
        return Path.of(nodeRoot).toAbsolutePath().normalize();
    }

    public Path uploads() {
        return nodeRoot().resolve("uploads");
    }

    public Path templates() {
        return nodeRoot().resolve("src").resolve("templates");
    }

    public Path views() {
        return nodeRoot().resolve("src").resolve("views");
    }

    public Path services() {
        return nodeRoot().resolve("src").resolve("services");
    }

    public String getNodeRoot() {
        return nodeRoot;
    }

    public void setNodeRoot(String nodeRoot) {
        this.nodeRoot = nodeRoot;
    }

    public String getJwtSecret() {
        return jwtSecret;
    }

    public void setJwtSecret(String jwtSecret) {
        this.jwtSecret = jwtSecret;
    }

    public long getJwtExpirationMs() {
        return jwtExpirationMs;
    }

    public void setJwtExpirationMs(long jwtExpirationMs) {
        this.jwtExpirationMs = jwtExpirationMs;
    }

    public int getSocketPort() {
        return socketPort;
    }

    public void setSocketPort(int socketPort) {
        this.socketPort = socketPort;
    }
}
