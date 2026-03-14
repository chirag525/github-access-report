package com.github.report.github_access_report.model;



public class RepoAccess {

    private String repoName;
    private String permission;

    public RepoAccess(String repoName, String permission) {
        this.repoName = repoName;
        this.permission = permission;
    }

    public String getRepoName() {
        return repoName;
    }

    public String getPermission() {
        return permission;
    }
}