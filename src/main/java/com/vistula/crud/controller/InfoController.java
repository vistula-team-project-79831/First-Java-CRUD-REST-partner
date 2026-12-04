package com.vistula.crud.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class InfoController {

    // values are taken from application.properties
    @Value("${app.student-id}")
    private String studentId;

    @Value("${app.name}")
    private String applicationName;

    @Value("${app.version}")
    private String version;

    // GET /api/info  (no login needed)
    @GetMapping("/api/info")
    public Map<String, String> getInfo() {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("studentId", studentId);
        info.put("applicationName", applicationName);
        info.put("version", version);
        return info;
    }
}
