package phic.gov.ph.ndu.service;

import phic.gov.ph.ndu.dto.GenerateTokenResponse;

public interface GenerateTokenService {
    GenerateTokenResponse generateToken(String username, String password, String systemapplication);
}
