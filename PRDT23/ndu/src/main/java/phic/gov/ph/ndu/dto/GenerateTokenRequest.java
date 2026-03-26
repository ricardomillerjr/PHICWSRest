package phic.gov.ph.ndu.dto;

import lombok.Data;

@Data
public class GenerateTokenRequest {
    private String username;
    private String password;
    private String systemapplication;

    public GenerateTokenRequest() {
    }

    public GenerateTokenRequest(String username, String password, String systemapplication) {
        this.username = username;
        this.password = password;
        this.systemapplication = systemapplication;
    }
}
