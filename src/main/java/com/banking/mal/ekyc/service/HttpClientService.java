package com.banking.mal.ekyc.service;

import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;


@Component
@Log4j2
public class HttpClientService {

    private final RestTemplate restTemplate;

    public HttpClientService() {
        this.restTemplate = new RestTemplate();
    }

    public <T> T post(String url, Object requestBody, Class<T> responseType, int timeoutSeconds, String correlationId) {
        int maxAttempts = 3;
        int attempt = 0;
        int[] backoffSeconds = {1, 2, 4};
        while (attempt < maxAttempts) {
            attempt++;

            try {
                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.set("X-Correlation-ID", correlationId); // propagate downstream
                HttpEntity<Object> entity = new HttpEntity<>(requestBody, headers);

                // Set timeout (simplified for Milestone 1)
                restTemplate.setRequestFactory(new SimpleClientHttpRequestFactory() {{
                    setConnectTimeout(timeoutSeconds * 1000);
                    setReadTimeout(timeoutSeconds * 1000);
                }});

                return restTemplate.postForObject(url, entity, responseType);

            } catch (HttpStatusCodeException ex) {
                int statusCode = ex.getStatusCode().value();
                if (statusCode >= 500 && statusCode < 600) {
                    log.warn("HTTP 5xx error on attempt {} for URL {} [correlationId={}]: {}",
                            attempt, url, correlationId, ex.getMessage());
                } else {
                    log.error("HTTP non-retryable error ({}): {}", statusCode, ex.getMessage());
                    throw ex; // do not retry for 4xx
                }
            } catch (ResourceAccessException ex) {
                log.warn("Timeout or network error on attempt {} for URL {} [correlationId={}]: {}",
                        attempt, url, correlationId, ex.getMessage());
            } catch (Exception e) {
                // Log error (or return a default VerificationResult)
                log.error("HTTP request failed: " + e.getMessage());
                return null;
            }

            if (attempt < maxAttempts) {
                try {
                    int sleepSeconds = backoffSeconds[attempt - 1];
                    log.info("Retrying request to {} after {}s [attempt {} / {}] [correlationId={}]",
                            url, sleepSeconds, attempt, maxAttempts, correlationId);
                    Thread.sleep(sleepSeconds * 1000L);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Retry interrupted", ie);
                }
            }
        }


        log.error("All {} retry attempts failed for URL {} [correlationId={}]", maxAttempts, url, correlationId);
        return null;
    }

    public <T> T post(String url, Object requestBody, Class<T> responseType, String correlationId) {
        return post(url, requestBody, responseType, 5, correlationId);
    }
}
