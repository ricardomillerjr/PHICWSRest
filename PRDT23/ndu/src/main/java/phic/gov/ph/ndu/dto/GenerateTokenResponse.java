package phic.gov.ph.ndu.dto;

import lombok.Data;

@Data
public class GenerateTokenResponse {
    private String result;
    private boolean success;
    private String message;

    public GenerateTokenResponse() {
    }

    public GenerateTokenResponse(String result, boolean success, String message) {
        this.result = result;
        this.success = success;
        this.message = message;
    }

    public String getToken() {
        return result;
    }
}
