package phic.gov.ph.ndu.service.impl;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import phic.gov.ph.ndu.repository.GenerateTokenRepository;

import java.util.logging.Level;
import java.util.logging.Logger;

@Component
public class GenerateTokenRepositoryImpl implements GenerateTokenRepository {

    private final RestTemplate restTemplate;
    private final String uaamsBaseUrl;

    public GenerateTokenRepositoryImpl(RestTemplate restTemplate, @Value("${uaams.base-url}") String uaamsBaseUrl) {
        this.restTemplate = restTemplate;
        this.uaamsBaseUrl = uaamsBaseUrl;
    }

    @Override
    public String generateToken(String username, String password, String systemapplication) {
        try {
            String url = uaamsBaseUrl + "/GenerateToken";
            String payload = String.format(
                    "{\"username\":\"%s\",\"password\":\"%s\",\"systemapplication\":\"%s\"}",
                    username, password, systemapplication
            );
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            org.springframework.http.HttpEntity<String> request = new org.springframework.http.HttpEntity<>(payload, headers);
            org.springframework.http.ResponseEntity<String> response = restTemplate.postForEntity(url, request, String.class);
            if (response.getStatusCode() == org.springframework.http.HttpStatus.OK) {
                return response.getBody();
            }
            return "Error: " + response.getStatusCode();
        } catch (Exception ex) {
            Logger.getLogger(GenerateTokenRepositoryImpl.class.getName()).log(Level.SEVERE, null, ex);
            return "Error: " + ex.getMessage();
        }
    }
}
