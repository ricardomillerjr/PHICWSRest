package phic.gov.ph.ndu.repository;

public interface GenerateTokenRepository {
    String generateToken(String username, String password, String systemapplication);
}
