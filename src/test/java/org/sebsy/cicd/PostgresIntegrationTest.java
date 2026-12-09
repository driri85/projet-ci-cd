package org.sebsy.cicd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * Talks to a real Postgres. The connection comes from the environment ({@code DB_URL}, {@code
 * DB_USER}, {@code DB_PASSWORD}): the CI job provides a {@code postgres:18} service, a developer
 * can start one with docker. Without {@code DB_URL} the test is skipped, not failed, so a plain
 * {@code mvn verify} (and the Windows matrix leg, which cannot run service containers) stays green.
 */
class PostgresIntegrationTest {

    private static String url;

    @BeforeAll
    static void requireDatabase() {
        url = System.getenv("DB_URL");
        assumeTrue(url != null && !url.isBlank(), "DB_URL not set: no database, integration test skipped");
    }

    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, System.getenv("DB_USER"), System.getenv("DB_PASSWORD"));
    }

    @Test
    void roundTripThroughPostgres() throws SQLException {
        try (Connection connection = connect();
                Statement statement = connection.createStatement()) {
            statement.execute("DROP TABLE IF EXISTS release");
            statement.execute("CREATE TABLE release (id SERIAL PRIMARY KEY, version TEXT NOT NULL)");
            statement.execute("INSERT INTO release (version) VALUES ('1.2.3')");

            try (var rows = statement.executeQuery("SELECT version FROM release")) {
                rows.next();
                assertEquals("1.2.3", rows.getString("version"));
            }
        }
    }

    @Test
    void serverIsPostgres18() throws SQLException {
        try (Connection connection = connect()) {
            assertEquals(18, connection.getMetaData().getDatabaseMajorVersion());
        }
    }
}
