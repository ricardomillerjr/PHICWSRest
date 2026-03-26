package phic.gov.ph.ndu.dto;

public class MethodResult {
    private String message;

    public MethodResult() {}

    public MethodResult(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
