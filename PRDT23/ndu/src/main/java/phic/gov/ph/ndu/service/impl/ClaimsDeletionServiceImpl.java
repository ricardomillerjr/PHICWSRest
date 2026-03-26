package phic.gov.ph.ndu.service.impl;

import org.springframework.stereotype.Service;
import phic.gov.ph.ndu.service.ClaimsDeletionService;
import phic.gov.ph.ndu.repository.ClaimsRepository;

@Service
public class ClaimsDeletionServiceImpl implements ClaimsDeletionService {

    private final ClaimsRepository claimRepository;

    public ClaimsDeletionServiceImpl(ClaimsRepository claimRepository) {
        this.claimRepository = claimRepository;
    }

    @Override
    public String TagAsDeleted(String series, String lhio) {
        return claimRepository.TagAsDeleted(series, lhio);
    }

    @Override
    public String RestoreUnpaidClaim(String series, String lhio) {
        return claimRepository.RestoreUnpaidClaim(series, lhio);
    }

    @Override
    public String DeletePaidClaim(String series, String lhio) {
        return claimRepository.DeletePaidClaim(series, lhio);
    }

    @Override
    public String RestorePaidClaim(String series, String lhio) {
        return claimRepository.RestorePaidClaim(series, lhio);
    }

    @Override
    public String SearchForDeletion(String series, String lhio) {
        return claimRepository.SearchForDeletion(series, lhio);
    }

    @Override
    public String RequestForDeletion(String series, String userid, String lhio) {
        return claimRepository.RequestForDeletion(series, userid, lhio);
    }

    @Override
    public String LogRoute(String series, String prcode, String lhio) {
        return claimRepository.LogRoute(series, prcode, lhio);
    }
}