package in.railbook.config;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
public class DatabaseTest {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseTest(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void testConnection() {

        String databaseName = jdbcTemplate.queryForObject(
                "SELECT DATABASE()", String.class);

        System.out.println("MySQL Connected Successfully!");
        System.out.println("Database Name: " + databaseName);
    }
}