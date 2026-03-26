package phic.gov.ph.ndu.service;

public interface ClaimsDeletionService {
    String TagAsDeleted(String series, String lhio);
    String RestoreUnpaidClaim(String series, String lhio);
    String DeletePaidClaim(String series, String lhio);
    String RestorePaidClaim(String series, String lhio);
    String SearchForDeletion(String series, String lhio);
    String RequestForDeletion(String series, String userid, String lhio);
    String LogRoute(String series, String prcode, String lhio);
}