package phic.gov.ph.ndu.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import phic.gov.ph.ndu.dto.GenerateTokenResponse;
import phic.gov.ph.ndu.repository.GenerateTokenRepository;
import phic.gov.ph.ndu.service.GenerateTokenService;

@Service
public class GenerateTokenServiceImpl implements GenerateTokenService {

    private final GenerateTokenRepository repository;
    private final ObjectMapper objectMapper;

    public GenerateTokenServiceImpl(GenerateTokenRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @Override
    public GenerateTokenResponse generateToken(String username, String password, String systemapplication) {
        try {
            String response = repository.generateToken(username, password, systemapplication);
            if (response != null && !response.startsWith("Error:")) {
                return objectMapper.readValue(response, GenerateTokenResponse.class);
            }
            return new GenerateTokenResponse(null, false, response);
        } catch (Exception ex) {
            return new GenerateTokenResponse(null, false, ex.getMessage());
        }
    }
}
