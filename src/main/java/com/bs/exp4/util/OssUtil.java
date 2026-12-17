package com.bs.exp4.util;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.ObjectMetadata;
import com.aliyun.oss.model.PutObjectRequest;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Properties;
import java.util.UUID;

public class OssUtil {
    private static final Properties CONF = loadConfig();

    private static final String ENDPOINT = required("oss.endpoint");
    private static final String BUCKET = required("oss.bucket");
    private static final String URL_PREFIX = resolveUrlPrefix();

    private static final OSS CLIENT = new OSSClientBuilder().build(
            ENDPOINT,
            accessKey("OSS_ACCESS_KEY_ID","oss.accessKayId"),
            accessKey("OSS_ACCESS_KEY_SECRET", "oss.accessKeySecret")
    );

    private OssUtil() {
    }

    private static Properties loadConfig(){
        Properties p = new Properties();
        try(InputStream in = OssUtil.class.getClassLoader().getResourceAsStream("oss.properties")) {
            if (in == null){
                throw new IllegalStateException("classpath下找不到oss.properties");
            }
            p.load(in);
            return p;
        }catch (IOException e){
            throw new IllegalStateException("读取oss.properties失败",e);
        }
    }

    private static String accessKey(String envName,String propName){
        String v = System.getenv(envName);
        if (v == null || v.trim().isEmpty()){
            v  = CONF.getProperty(propName);
        }
        if (v == null || v.trim().isEmpty()){
            throw new IllegalStateException("缺少"+propName);
        }
        return v.trim();
    }

    private static String required(String key){
        String v = CONF.getProperty(key);
        if (v == null || v.trim().isEmpty()) {
            throw new IllegalStateException("oss.properties 缺少 " + key);
        }
        return v.trim();
    }

    private static String resolveUrlPrefix(){
        String prefix = CONF.getProperty("oss.urlPrefix");
        if (prefix != null && !prefix.trim().isEmpty()) {
            return prefix.trim().replaceAll("/+$", "");
        }
        String host = ENDPOINT.replaceFirst("^https?://", "");
        return "https://" + BUCKET + "." + host;
    }

    /**
     * 上传图片，返回可直接访问的完整 URL。
     *
     * @param in          文件流（调用方负责关闭）
     * @param size        文件字节数
     * @param originalName 原始文件名，仅用于取扩展名
     * @param contentType MIME 类型，例如 image/jpeg
     */
    public static String upload(InputStream in, long size,
                                String originalName, String contentType) {
        String ext = extensionOf(originalName);
        String key = "flower/"
                + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"))
                + "/"
                + UUID.randomUUID().toString().replace("-", "")
                + ext;

        ObjectMetadata meta = new ObjectMetadata();
        meta.setContentLength(size);
        meta.setContentType(contentType == null ? "application/octet-stream" : contentType);
        // 图片名是随机 UUID，内容不会变，可以长缓存
        meta.setCacheControl("public, max-age=31536000");

        CLIENT.putObject(new PutObjectRequest(BUCKET, key, in, meta));
        return URL_PREFIX + "/" + key;
    }

    private static String extensionOf(String name) {
        if (name == null) {
            return ".jpg";
        }
        int i = name.lastIndexOf('.');
        if (i < 0) {
            return ".jpg";
        }
        String ext = name.substring(i).toLowerCase();
        return ext.matches("\\.(jpg|jpeg|png|gif|webp|bmp)") ? ext : ".jpg";
    }

    /** 应用关闭时可选调用 */
    public static void shutdown() {
        if (CLIENT != null) {
            CLIENT.shutdown();
        }
    }
}
