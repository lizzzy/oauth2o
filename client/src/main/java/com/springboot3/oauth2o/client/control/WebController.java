package com.springboot3.oauth2o.client.control;

import jakarta.annotation.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class WebController {
    @Resource
    private RestTemplate restTemplate;

    @GetMapping("/")
    public String home() {
        return "redirect:/index";
    }

    @GetMapping("/index")
    public String index(Model model, @RegisteredOAuth2AuthorizedClient("client-app") OAuth2AuthorizedClient client) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(client.getAccessToken().getTokenValue());
        HttpEntity<Void> request = new HttpEntity<>(headers);

        try {
            ResponseEntity<Map> response = restTemplate.exchange("http://localhost:8082/api/data", HttpMethod.GET, request, Map.class);
            Map<String, Object> data = response.getBody();
            model.addAttribute("data", data);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return "index";
    }
}
