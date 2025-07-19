package org.example.evaluations.evaluation.services;

import org.example.evaluations.evaluation.dtos.FakeStoreLoginRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class AuthService implements IAuthService {

    @Autowired
    private RestTemplateBuilder restTemplateBuilder;

    private String URL = "https://fakestoreapi.com/auth/login";
    

    public MultiValueMap<String, String> login(FakeStoreLoginRequestDto fakeStoreLoginRequestDto) {
        
        RestTemplate restTemplate = new RestTemplate();
        String url = "https://fakestoreapi.com/auth/login";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);


        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("username", "kevinryan");
        formData.add("password", "kev02937@");

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(formData, headers);

        try {
            String token = restTemplate.postForObject(URL, request, String.class);
            formData.add("HttpHeaders.SET_COOKIE", token);
            return formData;
        } catch (HttpClientErrorException e) {
            return null;
        }
        }
        
    }
}
