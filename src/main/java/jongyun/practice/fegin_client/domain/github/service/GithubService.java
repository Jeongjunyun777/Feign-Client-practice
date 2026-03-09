package jongyun.practice.fegin_client.domain.github.service;

import jongyun.practice.fegin_client.global.thirdParty.feign.client.dto.response.GithubRepoInfoResponse;
import jongyun.practice.fegin_client.global.thirdParty.feign.client.dto.response.GithubUserInfoResponse;
import jongyun.practice.fegin_client.global.thirdParty.feign.client.github.GithubClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GithubService {

    private final GithubClient githubClient;

    public GithubService(GithubClient githubClient) {
        this.githubClient = githubClient;
    }

    public GithubUserInfoResponse getUserInfo(String username){
        return githubClient.getUserInfo(username);
    }

    public List<GithubRepoInfoResponse> getRepoInfo(String username){
        return githubClient.getRepoInfo(username);
    }
}
