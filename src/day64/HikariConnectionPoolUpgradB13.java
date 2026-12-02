package day64;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class HikariConnectionPoolUpgradB13 {
	private static HikariDataSource dataSource;

    static {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://127.0.0.1:3306/upgradb13db");
//        config.setJdbcUrl("jdbc:mysql://localhost:3306/upgradb13db");
        config.setUsername("root");
        config.setPassword("");

        config.setMaximumPoolSize(10);  // Max connections at a time
        config.setMinimumIdle(2);       // Keep 2 idle connections ready
        config.setConnectionTimeout(30000); // Wait 30 seconds for a connection
        config.setMaxLifetime(1800000);
        config.setLeakDetectionThreshold(5000);
        dataSource = new HikariDataSource(config);
    }

    public static HikariDataSource getDataSource() {
        return dataSource;
    }

}
