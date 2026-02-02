package com.example.backend.chain.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "app.webase-front")
public class WebaseFrontProperties {
    private String baseUrl;
    private int groupId = 1;
    private boolean useCns = false;
    private String cnsName;
    private String version;
    private String contractAddress;
    private String user;
    private String signUserId;
    private String entryAbiFile = "classpath:contract/Entry.abi";
    private int connectTimeoutMs = 3000;
    private int readTimeoutMs = 10000;
}
