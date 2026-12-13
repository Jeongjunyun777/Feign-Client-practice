# Spring Cloud OpenFeign

## Feign이란?

Feign은 Netflix에서 만든 **선언형 HTTP 클라이언트**입니다. 인터페이스와 어노테이션만으로 HTTP 요청을 정의할 수 있어서 RestTemplate이나 WebClient보다 훨씬 간결하게 외부 API를 호출할 수 있습니다.

---

## 기존 방식 vs Feign

**RestTemplate (기존)**

```java
RestTemplate restTemplate = new RestTemplate();
String url = "https://api.github.com/users/" + username;
GithubUserInfoResponse response = restTemplate.getForObject(url, GithubUserInfoResponse.class);
```

**Feign (선언형)**

```java
@FeignClient(name = "github-client", url = "https://api.github.com")
public interface GithubClient {
    @GetMapping("/users/{username}")
    GithubUserInfoResponse getUserInfo(@PathVariable("username") String username);
}
```

인터페이스 선언만으로 HTTP 호출이 완성됩니다.

---

## 동작 원리

1. `@FeignClient` 인터페이스를 Spring이 프록시 객체로 생성
2. 메서드 호출 시 어노테이션 정보를 바탕으로 HTTP 요청 생성
3. 응답을 DTO로 역직렬화해서 반환

---

## 주요 어노테이션

| 어노테이션 | 설명 |
|---|---|
| `@FeignClient` | Feign 클라이언트 선언 |
| `@GetMapping` | GET 요청 |
| `@PostMapping` | POST 요청 |
| `@PathVariable` | URL 경로 변수 |
| `@RequestParam` | 쿼리 파라미터 |
| `@RequestBody` | 요청 바디 |

---

Readme · MD
복사

# Spring Cloud OpenFeign

## Feign이란?

Feign은 Netflix에서 만든 **선언형 HTTP 클라이언트**입니다. 인터페이스와 어노테이션만으로 HTTP 요청을 정의할 수 있어서 RestTemplate이나 WebClient보다 훨씬 간결하게 외부 API를 호출할 수 있습니다.

---

## 기존 방식 vs Feign

**RestTemplate (기존)**

```java
RestTemplate restTemplate = new RestTemplate();
String url = "https://api.github.com/users/" + username;
GithubUserInfoResponse response = restTemplate.getForObject(url, GithubUserInfoResponse.class);
```

**Feign (선언형)**

```java
@FeignClient(name = "github-client", url = "https://api.github.com")
public interface GithubClient {
    @GetMapping("/users/{username}")
    GithubUserInfoResponse getUserInfo(@PathVariable("username") String username);
}
```

인터페이스 선언만으로 HTTP 호출이 완성됩니다.

---

## 동작 원리

1. `@FeignClient` 인터페이스를 Spring이 프록시 객체로 생성
2. 메서드 호출 시 어노테이션 정보를 바탕으로 HTTP 요청 생성
3. 응답을 DTO로 역직렬화해서 반환

---

## 주요 어노테이션

| 어노테이션 | 설명 |
|---|---|
| `@FeignClient` | Feign 클라이언트 선언 |
| `@GetMapping` | GET 요청 |
| `@PostMapping` | POST 요청 |
| `@PathVariable` | URL 경로 변수 |
| `@RequestParam` | 쿼리 파라미터 |
| `@RequestBody` | 요청 바디 |

---

## 프로젝트 구조

```
global/thirdParty/feign/
├── client/
│   └── GithubClient.java       # Feign 인터페이스
└── config/
    └── FeignErrorDecoder.java  # 에러 처리

domain/github/
├── dto/response/
│   ├── GithubUserInfoResponse.java
│   └── GithubRepoInfoResponse.java
├── service/
│   └── GithubService.java
└── presentation/controller/
    └── GithubController.java
```

---

## ErrorDecoder

Feign이 외부 API로부터 4xx, 5xx 응답을 받았을 때 예외로 변환하는 역할을 합니다.

```java
public class FeignErrorDecoder implements ErrorDecoder {
    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 404 -> throw new RuntimeException("유저를 찾을 수 없습니다.");
            case 403 -> throw new RuntimeException("API 호출 한도 초과.");
            default -> throw new RuntimeException("GitHub API 오류: " + response.status());
        }
    }
}
```

**에러 흐름:**

```
GitHub API → 404 응답
    → ErrorDecoder가 예외로 변환
        → GlobalExceptionHandler가 클라이언트에게 응답
```
.
