package com.HomeStaying.HomeStay.utils;

import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {

    // Getters and setters
    private String secret;
    private long expiration;
    private long refreshExpiration;
    private String algorithm;

    public void setSecret(String secret) { this.secret = secret; }

    public void setExpiration(long expiration) { this.expiration = expiration; }

    public void setRefreshExpiration(long refreshExpiration) { this.refreshExpiration = refreshExpiration; }

    public void setAlgorithm(String algorithm) { this.algorithm = algorithm; }
}

