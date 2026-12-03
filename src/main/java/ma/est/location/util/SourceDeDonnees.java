package ma.est.location.util;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.util.Properties;

public final class SourceDeDonnees {

    private static final int TAILLE_MAX_POOL = 10;
    private static final int CONNEXIONS_INACTIVES_MIN = 2;

    private SourceDeDonnees() {
    }

    public static HikariDataSource creer(Properties proprietes) {
        HikariConfig configuration = new HikariConfig();
        configuration.setDriverClassName("com.mysql.cj.jdbc.Driver");
        configuration.setJdbcUrl(proprietes.getProperty("db.url"));
        configuration.setUsername(proprietes.getProperty("db.user"));
        configuration.setPassword(proprietes.getProperty("db.password"));
        configuration.setMaximumPoolSize(TAILLE_MAX_POOL);
        configuration.setMinimumIdle(CONNEXIONS_INACTIVES_MIN);
        configuration.setPoolName("pool-location-voitures");
        return new HikariDataSource(configuration);
    }
}