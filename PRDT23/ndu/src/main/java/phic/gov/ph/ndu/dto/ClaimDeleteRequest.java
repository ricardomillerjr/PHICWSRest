package phic.gov.ph.ndu.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class ClaimDeleteRequest {
    private String series;
    private String lhio;
    private String userInitials;
    private String processLhio;

    public ClaimDeleteRequest(String series, String lhio, String userInitials, String processLhio) {
        this.series = series;
        this.lhio = lhio;
        this.userInitials = userInitials;
        this.processLhio = processLhio;
    }
    public ClaimDeleteRequest() {
        // Default constructor
    }
    @Override
    public String toString() {
        return "ClaimDeleteRequest{" +
                "series='" + series + '\'' +
                ", lhio='" + lhio + '\'' +
                ", userInitials='" + userInitials + '\'' +
                ", processLhio='" + processLhio + '\'' +
                '}';
    }
    public String getSeries() {
        return series;
    }
    public String getLhio() {
        return lhio;
    }
    public String getUserInitials() {
        return userInitials;

    }
    public String getProcessLhio() {
        return processLhio;
    }
    public void setSeries(String series) {
        this.series = series;
    }
    public void setLhio(String lhio) {
        this.lhio = lhio;
    }
    public void setUserInitials(String userInitials) {
        this.userInitials = userInitials;
    }
    public void setProcessLhio(String processLhio) {
        this.processLhio = processLhio;
    }

    private String userid;
    private String password;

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
}