package phic.gov.ph.ndu.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.jndi.JndiObjectFactoryBean;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean(name = "jndiDataSource")
    @Primary
    @Profile("weblogic")
    public DataSource jndiDataSource() throws Exception {
        JndiObjectFactoryBean bean = new JndiObjectFactoryBean();
        bean.setJndiName("jdbc/dsclaimsd");
        bean.setProxyInterface(DataSource.class);
        bean.setLookupOnStartup(false);
        bean.afterPropertiesSet();
        return (DataSource) bean.getObject();
    }

    @Bean(name = "localDataSource")
    @Primary
    @Profile({"default", "local"})
    public DataSource localDataSource() {
        DriverManagerDataSource ds = new DriverManagerDataSource();
        ds.setDriverClassName("oracle.jdbc.OracleDriver");
        ds.setUrl(System.getenv("DB_URL") != null ? System.getenv("DB_URL") : "jdbc:oracle:thin:@//172.21.53.175:1530/freepdb1");
        ds.setUsername(System.getenv("DB_USERNAME") != null ? System.getenv("DB_USERNAME") : "ucps");
        ds.setPassword(System.getenv("DB_PASSWORD") != null ? System.getenv("DB_PASSWORD") : "Phic12345*");
        return ds;
    }
}