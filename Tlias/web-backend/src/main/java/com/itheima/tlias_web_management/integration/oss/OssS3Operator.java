package com.itheima.tlias_web_management.integration.oss;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Component
@RequiredArgsConstructor
public class OssS3Operator {
    private final S3Client s3Client;
    private final OssS3Properties properties;

    public String upload(byte[] bytes, String objectKey) {
        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(properties.getBucketName())
                .key(objectKey)
                .build();
        s3Client.putObject(request, RequestBody.fromBytes(bytes));

        return String.format("%s/%s/%s",
                properties.getEndpoint(),
                properties.getBucketName(),
                objectKey);
    }

    public byte[] download(String objectKey) {
        GetObjectRequest request = GetObjectRequest.builder()
                .bucket(properties.getBucketName())
                .key(objectKey)
                .build();
        try (var resp = s3Client.getObject(request);
             ByteArrayOutputStream bos = new ByteArrayOutputStream()) {
            resp.transferTo(bos);
            return bos.toByteArray();
        } catch (IOException | S3Exception e) {
            throw new OssS3Exception("下载对象失败: " + objectKey, e);
        }
    }

    public void delete(String objectKey) {
        DeleteObjectRequest request = DeleteObjectRequest.builder()
                .bucket(properties.getBucketName())
                .key(objectKey)
                .build();
        s3Client.deleteObject(request);
    }

    public boolean exists(String objectKey) {
        HeadObjectRequest request = HeadObjectRequest.builder()
                .bucket(properties.getBucketName())
                .key(objectKey)
                .build();
        try {
            s3Client.headObject(request);
            return true;
        } catch (NoSuchKeyException e) {
            return false;
        } catch (S3Exception e) {
            if (e.statusCode() == 404) {
                return false;
            }
            throw new OssS3Exception("判断对象是否存在失败: " + objectKey, e);
        }
    }
}
