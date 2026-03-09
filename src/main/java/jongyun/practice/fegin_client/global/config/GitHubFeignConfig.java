package jongyun.practice.fegin_client.global.config;

import feign.Logger;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GitHubFeignConfig {

    @Bean
    public Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

    @Bean
    public ErrorDecoder errorDecoder() {
        return (methodKey, response) -> switch (response.status()) {
            case 404 -> new RuntimeException("404 Not Found");
            case 401 -> new RuntimeException("401 Unauthorized");
            case 403 -> new RuntimeException("403 Forbidden");
            default -> new RuntimeException("GitHub API 오류: " + response.status());
        };
    }
}
