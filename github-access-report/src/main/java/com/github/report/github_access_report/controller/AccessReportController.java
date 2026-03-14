package com.github.report.github_access_report.controller;

import com.github.report.github_access_report.model.UserAccess;
import com.github.report.github_access_report.service.GitHubService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AccessReportController {

    private final GitHubService gitHubService;

    public AccessReportController(GitHubService gitHubService) {
        this.gitHubService = gitHubService;
    }

    @GetMapping("/access-report")
    public List<UserAccess> getAccessReport() {
        return gitHubService.generateReport();
    }
}