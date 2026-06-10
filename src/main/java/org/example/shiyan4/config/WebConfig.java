package org.example.shiyan4.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web配置类：用于配置静态资源映射，解决上传文件的访问问题
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    // 读取配置文件中的路径
    @Value("${file.upload-dir}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/emp/image/**")
                .addResourceLocations("file:D:/upload/emp/");
    }
}