package com.hulkhiretech.payments.http;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

@Component
@Slf4j
public class HttpServiceEngine {

    private final RestClient restClient;

    public HttpServiceEngine(RestClient restClient) {
        this.restClient = restClient;
    }

    public ResponseEntity<String> makeHttpCall(HttpMethod method, String url, MultiValueMap<String, String> formData, String apiKey){

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth(apiKey);

        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        return restClient.method(method)
                .uri(url)
                .headers(httpHeaders -> httpHeaders.addAll(headers))
                .body(formData)
                .retrieve()
                .toEntity(String.class);
    }

}
