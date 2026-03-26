package phic.gov.ph.ndu.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class ErrorDebugResponse {

    private String message;
    private String userid;
    private String systemapplication;
    private String token;

    public ErrorDebugResponse(String message, String userid, String systemapplication, String token) {
        this.message = message;
        this.userid = userid;
        this.systemapplication = systemapplication;
        this.token = token;
    }

}