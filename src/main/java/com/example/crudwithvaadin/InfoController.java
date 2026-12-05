package com.example.crudwithvaadin;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    private final ApplicationInfo applicationInfo;

    public InfoController(@Value("${app.student-id}") String studentId,
                          @Value("${spring.application.name}") String applicationName,
                          @Value("${app.version}") String version) {
        applicationInfo = new ApplicationInfo(studentId, applicationName, version);
    }

    @GetMapping("/api/info")
    public ApplicationInfo info() {
        return applicationInfo;
    }

    public record ApplicationInfo(String studentId, String applicationName, String version) {
    }
}
