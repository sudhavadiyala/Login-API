package org.example.evaluations.evaluation.services;

import org.example.evaluations.evaluation.dtos.FakeStoreLoginRequestDto;
import org.example.evaluations.evaluation.dtos.FakeStoreLoginResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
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

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        
        try {
            ResponseEntity<FakeStoreLoginResponseDto> dto = restTemplate.postForObject(URL, new HttpEntity<>(fakeStoreLoginRequestDto), FakeStoreLoginResponseDto.class);
            if (dto.getBody().getToken() != null) {
                formData.add("HttpHeaders.SET_COOKIE", dto.getBody().getToken());
                return formData;
            }
        } catch (HttpClientErrorException e) {
            //formData.add("HttpHeaders.SET_COOKIE", null);
            return null;
        }
    }
    
}
