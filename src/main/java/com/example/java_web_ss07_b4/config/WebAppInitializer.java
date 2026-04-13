package com.example.java_web_ss07_b4.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{WebConfig.class};
    }

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {

        String uploadPath = "C:/RikkeiFood_Temp/";
        new java.io.File(uploadPath).mkdirs();

        MultipartConfigElement config = new MultipartConfigElement(
                uploadPath,
                2 * 1024 * 1024, // max file 2MB
                2 * 1024 * 1024, // max request 2MB
                0
        );

        registration.setMultipartConfig(config);
    }
}