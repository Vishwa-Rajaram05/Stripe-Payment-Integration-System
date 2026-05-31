package com.hulkhiretech.payments.service.impl;

import com.hulkhiretech.payments.http.HttpServiceEngine;
import com.hulkhiretech.payments.service.interfaces.PaymentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private PaymentService paymentService;

    private final HttpServiceEngine httpServiceEngine;

    public PaymentServiceImpl(HttpServiceEngine httpServiceEngine) {
        this.httpServiceEngine = httpServiceEngine;
    }

    public String createStripeSession() {
        String url = "https://api.stripe.com/v1/checkout/sessions";
        HttpMethod method = HttpMethod.POST;

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("quantity", "1");
        formData.add("mode", "payment");
        formData.add("success_url", "https://example.com/success");
        formData.add("product_name", "Test Product");

        String apiKey = "sk_test_xxx"; // Ideally injected from configuration, not hardcoded

        ResponseEntity<String> response = httpServiceEngine.makeHttpCall(method, url, formData, apiKey);

        return response.getBody();
    }
}
