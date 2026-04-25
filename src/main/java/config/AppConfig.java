package config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class AppConfig {

    private static final Properties props = new Properties();

    static {
        try (InputStream is = AppConfig.class.getClassLoader().getResourceAsStream("bot.properties")) {
            if (is == null) {
                throw new RuntimeException("bot.properties not found in classpath");
            }
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load bot.properties", e);
        }
    }

    public static String getBotToken() {
        return props.getProperty("bot.token");
    }

    public static String getBotUsername() {
        return props.getProperty("bot.username");
    }

    public static long getHostChatId() {
        return Long.parseLong(props.getProperty("host.chat.id"));
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.username"),
                    props.getProperty("db.password")
            );
        } catch (SQLException e) {
            throw new RuntimeException("Failed to connect to database", e);
        }
    }
}
