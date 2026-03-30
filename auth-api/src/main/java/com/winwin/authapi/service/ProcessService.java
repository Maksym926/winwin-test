package com.winwin.authapi.service;

import com.winwin.authapi.model.ProcessingLog;
import com.winwin.authapi.model.UserPrincipal;
import com.winwin.authapi.repo.ProcessingLogRepo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.UUID;

@Service
public class ProcessService {

    private final ProcessingLogRepo processingLogRepo;
    private final RestTemplate restTemplate;
    private final String dataApiUrl;
    private final String internalToken;

    public ProcessService(
            ProcessingLogRepo processingLogRepo,
            RestTemplate restTemplate,
            @Value("${app.data-api-url}") String dataApiUrl,
            @Value("${app.internal-token}") String internalToken
    ) {
        this.processingLogRepo = processingLogRepo;
        this.restTemplate = restTemplate;
        this.dataApiUrl = dataApiUrl;
        this.internalToken = internalToken;
    }

    @SuppressWarnings("unchecked")
    public String process(String text) {
        UUID userId = getCurrentUserId();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // Shared secret for service-to-service authentication with data-api
        headers.set("X-Internal-Token", internalToken);

        Map<String, String> body = Map.of("text", text);
        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        Map<String, String> response = restTemplate.postForObject(
                dataApiUrl + "/api/transform",
                request,
                Map.class
        );

        String result = response != null ? response.get("result") : "";

        ProcessingLog log = new ProcessingLog();
        log.setUserId(userId);
        log.setInputText(text);
        log.setOutputText(result);
        processingLogRepo.save(log);

        return result;
    }

    private UUID getCurrentUserId() {
        UserPrincipal principal = (UserPrincipal) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();
        return principal.getUser().getId();
    }
}
