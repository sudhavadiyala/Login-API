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
        User user = new AuthService().new User("kevinryan", "kev02937@");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        HttpEntity<User> request = new HttpEntity<>(user, headers);
        MultiValueMap<String, String> map = new LinkedMultiValueMap<>();

        try {
            String token = restTemplate.postForObject(URL, request, String.class);
            map.add("HttpHeaders.SET_COOKIE", token);
            return map;
        } catch (HttpClientErrorException e) {
            return null;
        }
        
    }

    class User {
        String username;
        String password;

        public User(String username, String password) {
            this.username = username;
            this.password = password;
        }
    }
}
