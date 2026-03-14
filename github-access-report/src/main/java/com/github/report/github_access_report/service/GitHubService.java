package com.github.report.github_access_report.service;

import com.github.report.github_access_report.model.RepoAccess;
import com.github.report.github_access_report.model.UserAccess;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class GitHubService {

    @Value("${github.token}")
    private String token;

    @Value("${github.org}")
    private String org;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<UserAccess> generateReport() {

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.set("Accept", "application/vnd.github+json");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        String repoUrl = "https://api.github.com/orgs/" + org + "/repos?per_page=100";

        ResponseEntity<List> repoResponse =
                restTemplate.exchange(repoUrl, HttpMethod.GET, entity, List.class);

        List<Map<String, Object>> repos = repoResponse.getBody();

        if (repos == null) {
            return new ArrayList<>();
        }

        Map<String, List<RepoAccess>> userRepoMap = new HashMap<>();

        for (Map<String, Object> repo : repos) {

            String repoName = (String) repo.get("name");

            String contributorUrl =
                    "https://api.github.com/repos/" + org + "/" + repoName + "/contributors";

            ResponseEntity<List> contributorResponse =
                    restTemplate.exchange(contributorUrl, HttpMethod.GET, entity, List.class);

            List<Map<String, Object>> contributors = contributorResponse.getBody();

            if (contributors == null) {
                continue;
            }

            for (Map<String, Object> contributor : contributors) {

                String username = (String) contributor.get("login");

                String permission = "contributor";

                userRepoMap
                        .computeIfAbsent(username, k -> new ArrayList<>())
                        .add(new RepoAccess(repoName, permission));
            }
        }

        List<UserAccess> result = new ArrayList<>();

        for (Map.Entry<String, List<RepoAccess>> entry : userRepoMap.entrySet()) {
            result.add(new UserAccess(entry.getKey(), entry.getValue()));
        }

        return result;
    }
}