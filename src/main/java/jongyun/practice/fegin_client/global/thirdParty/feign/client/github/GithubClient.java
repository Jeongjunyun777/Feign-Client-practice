package jongyun.practice.fegin_client.global.thirdParty.feign.client.github;

import jongyun.practice.fegin_client.global.thirdParty.feign.client.dto.response.GithubRepoInfoResponse;
import jongyun.practice.fegin_client.global.thirdParty.feign.client.dto.response.GithubUserInfoResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.FeignClientProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "github-client", url = "https://api.github.com",configuration = FeignClientProperties.FeignClientConfiguration.class     )
public interface GithubClient {

    @GetMapping("/users/{username}")
    GithubUserInfoResponse getUserInfo(@PathVariable("username") String username);

    @GetMapping("/users/{username}/repos")
    List<GithubRepoInfoResponse> getRepoInfo(@PathVariable("username") String username);
}
