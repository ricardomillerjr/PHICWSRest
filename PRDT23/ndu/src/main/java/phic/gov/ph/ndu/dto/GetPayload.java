package phic.gov.ph.ndu.dto;

public class GetPayload {

    private String userid;
    private String password;
    private String systemapplication;

    // Getters and Setters

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSystemapplication() {
        return systemapplication;
    }

    public void setSystemapplication(String systemapplication) {
        this.systemapplication = systemapplication;
    }

    @Override
    public String toString() {
        return "GetPayload{" +
                "userid='" + userid + '\'' +
                ", password='" + password + '\'' +
                ", systemapplication='" + systemapplication + '\'' +
                '}';
    }
}
