package jongyun.practice.fegin_client.global.thirdParty.feign.client.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record GithubUserInfoResponse(
        String login,
        String name,
        @JsonProperty("public_repos")
        int repoCount,
        int followers
) {
}
