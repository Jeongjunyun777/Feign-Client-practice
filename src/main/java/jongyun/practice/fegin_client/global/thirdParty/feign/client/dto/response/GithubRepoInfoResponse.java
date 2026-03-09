package jongyun.practice.fegin_client.global.thirdParty.feign.client.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GithubRepoInfoResponse(
        String name,
        String description,
        @JsonProperty("stargazers_count") int starCount,
        @JsonProperty("forks_count") int forkCount,
        @JsonProperty("html_url") String htmlUrl,
        String language
) {
}
