package com.github.report.github_access_report.model;

import java.util.List;

public class UserAccess {

    private String username;
    private List<RepoAccess> repositories;

    public UserAccess(String username, List<RepoAccess> repositories) {
        this.username = username;
        this.repositories = repositories;
    }

    public String getUsername() {
        return username;
    }

    public List<RepoAccess> getRepositories() {
        return repositories;
    }
}