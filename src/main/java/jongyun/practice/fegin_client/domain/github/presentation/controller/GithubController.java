package jongyun.practice.fegin_client.domain.github.presentation.controller;

import jongyun.practice.fegin_client.domain.github.service.GithubService;
import jongyun.practice.fegin_client.global.thirdParty.feign.client.dto.response.GithubRepoInfoResponse;
import jongyun.practice.fegin_client.global.thirdParty.feign.client.dto.response.GithubUserInfoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/github")
public class GithubController {

    private final GithubService githubService;

    public GithubController(GithubService githubService) {
        this.githubService = githubService;
    }

    @GetMapping("/users/{username}")
    public ResponseEntity<GithubUserInfoResponse> getUser(@PathVariable String username){
        return ResponseEntity.ok(githubService.getUserInfo(username));
    }

    @GetMapping("/users/{username}/repos")
    public ResponseEntity<List<GithubRepoInfoResponse>> getRepoInfo(@PathVariable String username){
        return ResponseEntity.ok(githubService.getRepoInfo(username));
    }
}
