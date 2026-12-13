package com.itheima.tlias_web_management.integration.oss;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "seaweedfs.s3")
public class OssS3Properties {
    private String endpoint;
    private String accessKey;
    private String secretKey;
    private String region;
    private String bucketName;
}
