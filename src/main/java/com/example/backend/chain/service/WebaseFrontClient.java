package com.example.backend.chain.service;

import com.example.backend.chain.config.WebaseFrontProperties;
import com.example.backend.chain.dto.WebaseEncodeFunctionRequest;
import com.example.backend.chain.dto.WebaseQueryRequest;
import com.example.backend.chain.dto.WebaseTransHandleRequest;
import com.example.backend.chain.dto.WebaseTransHandleWithSignRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebaseFrontClient {

    private final RestTemplate restTemplate;
    private final WebaseFrontProperties properties;

    @Autowired
    public WebaseFrontClient(RestTemplate restTemplate, WebaseFrontProperties properties) {
        this.restTemplate = restTemplate;
        this.properties = properties;
    }

    public Object handle(WebaseTransHandleRequest request) {
        String url = properties.getBaseUrl() + "/trans/handle";
        ResponseEntity<Object> response = restTemplate.postForEntity(url, request, Object.class);
        return response.getBody();
    }

    public Object handleWithSign(WebaseTransHandleWithSignRequest request) {
        String url = properties.getBaseUrl() + "/trans/handleWithSign";
        ResponseEntity<Object> response = restTemplate.postForEntity(url, request, Object.class);
        return response.getBody();
    }

    public Object query(WebaseQueryRequest request) {
        String url = properties.getBaseUrl() + "/trans/query-transaction";
        ResponseEntity<Object> response = restTemplate.postForEntity(url, request, Object.class);
        return response.getBody();
    }

    public String encodeFunction(WebaseEncodeFunctionRequest request) {
        String url = properties.getBaseUrl() + "/trans/encodeFunction";
        ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
        return response.getBody();
    }
}
