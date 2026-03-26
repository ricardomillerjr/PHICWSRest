package phic.gov.ph.ndu.repository;

public interface ClaimsRepository {
    String TagAsDeleted(String parSeries, String parLhio);
    String RestoreUnpaidClaim(String parSeries, String parLhio);
    String DeletePaidClaim(String parSeries, String parLhio);
    String RestorePaidClaim(String parSeries, String parLhio);
    String SearchForDeletion(String parSeries, String parLhio);
    String RequestForDeletion(String parSeries, String parUser, String parLhio);
    String LogRoute(String parSeries, String parPrcode, String parLhio);
}