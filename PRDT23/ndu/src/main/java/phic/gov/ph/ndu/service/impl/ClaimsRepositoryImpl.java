package phic.gov.ph.ndu.service.impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import phic.gov.ph.ndu.repository.ClaimsRepository;

@Component
public class ClaimsRepositoryImpl implements ClaimsRepository {

    private final DataSource dataSource;

    public ClaimsRepositoryImpl(@Qualifier("localDataSource") DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public String TagAsDeleted(String parSeries, String parLhio) {
        return callStoredProcedure("UCPS.delete_claimsv2_pkg.DELETE_UNPAID_CLAIM", parSeries, parLhio);
    }

    @Override
    public String RestoreUnpaidClaim(String parSeries, String parLhio) {
        return callStoredProcedure("UCPS.delete_claimsv2_pkg.RESTORE_UNPAID_CLAIM", parSeries, parLhio);
    }

    @Override
    public String DeletePaidClaim(String parSeries, String parLhio) {
        return callStoredProcedure("UCPS.delete_claimsv2_pkg.DELETE_PAID_CLAIM", parSeries, parLhio);
    }

    @Override
    public String RestorePaidClaim(String parSeries, String parLhio) {
        return callStoredProcedure("UCPS.delete_claimsv2_pkg.RESTORE_PAID_CLAIM", parSeries, parLhio);
    }

    @Override
    public String SearchForDeletion(String parSeries, String parLhio) {
        return callStoredProcedureWithResult("UCPS.delete_claimsv2_pkg.SearchForDeletion", parSeries, parLhio);
    }

    @Override
    public String RequestForDeletion(String parSeries, String parUser, String parLhio) {
        return callStoredProcedureWithUser("UCPS.delete_claimsv2_pkg.RequestForDeletion", parSeries, parUser, parLhio);
    }

    @Override
    public String LogRoute(String parSeries, String parPrcode, String parLhio) {
        return callStoredProcedureLogRoute("UCPS.delete_claimsv2_pkg.LOG_ROUTE", parSeries, parPrcode, parLhio);
    }

    private String callStoredProcedure(String procedureName, String parSeries, String parLhio) {
        String sql = "{ call " + procedureName + "(?, ?, ?) }";

        try (Connection conn = dataSource.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, parSeries);
            stmt.setString(2, parLhio);
            stmt.registerOutParameter(3, java.sql.Types.VARCHAR);

            stmt.execute();
            return stmt.getString(3);

        } catch (SQLException ex) {
            Logger.getLogger(ClaimsRepositoryImpl.class.getName()).log(Level.SEVERE, null, ex);
            return "DB Error: " + (ex.getMessage() != null ? ex.getMessage() : ex.getClass().getName());
        }
    }

    private String callStoredProcedureWithResult(String procedureName, String parSeries, String parLhio) {
        String sql = "{ call " + procedureName + "(?, ?, ?) }";

        try (Connection conn = dataSource.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, parSeries);
            stmt.setString(2, parLhio);
            stmt.registerOutParameter(3, java.sql.Types.CLOB);

            stmt.execute();
            Object result = stmt.getObject(3);
            if (result != null) {
                if (result instanceof java.sql.Clob) {
                    java.sql.Clob clob = (java.sql.Clob) result;
                    long clobLength = clob.length();
                    if (clobLength > 0) {
                        return clob.getSubString(1, (int) clobLength);
                    }
                    return null;
                }
                return result.toString();
            }
            return null;

        } catch (SQLException ex) {
            Logger.getLogger(ClaimsRepositoryImpl.class.getName()).log(Level.SEVERE, null, ex);
            return "DB Error: " + (ex.getMessage() != null ? ex.getMessage() : ex.getClass().getName());
        } catch (Exception ex) {
            Logger.getLogger(ClaimsRepositoryImpl.class.getName()).log(Level.SEVERE, null, ex);
            return "DB Error: " + (ex.getMessage() != null ? ex.getMessage() : ex.getClass().getName());
        }
    }

    private String callStoredProcedureWithUser(String procedureName, String parSeries, String parUser, String parLhio) {
        String sql = "{ call " + procedureName + "(?, ?, ?, ?) }";

        try (Connection conn = dataSource.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, parSeries);
            stmt.setString(2, parUser);
            stmt.setString(3, parLhio);
            stmt.registerOutParameter(4, java.sql.Types.CLOB);

            stmt.execute();
            Object result = stmt.getObject(4);
            if (result == null) {
                return null;
            }
            java.sql.Clob clob = (java.sql.Clob) result;
            return clob.getSubString(1, (int) clob.length());

        } catch (SQLException ex) {
            Logger.getLogger(ClaimsRepositoryImpl.class.getName()).log(Level.SEVERE, null, ex);
            return "DB Error: " + (ex.getMessage() != null ? ex.getMessage() : ex.getClass().getName());
        }
    }

    private String callStoredProcedureLogRoute(String procedureName, String parSeries, String parPrcode, String parLhio) {
        String sql = "{ call " + procedureName + "(?, ?, ?) }";

        try (Connection conn = dataSource.getConnection();
             CallableStatement stmt = conn.prepareCall(sql)) {

            stmt.setString(1, parSeries);
            stmt.setString(2, parPrcode);
            stmt.setString(3, parLhio);

            stmt.execute();
            return "SUCCESS";

        } catch (SQLException ex) {
            Logger.getLogger(ClaimsRepositoryImpl.class.getName()).log(Level.SEVERE, null, ex);
            return "DB Error: " + (ex.getMessage() != null ? ex.getMessage() : ex.getClass().getName());
        }
    }
}