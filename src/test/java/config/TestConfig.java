package config;

public final class TestConfig {

    private TestConfig() {
        // utility class
    }

    public static String getBaseUrl() {
        return System.getProperty("baseUrl", "https://www.saucedemo.com/");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", "false"));
    }

    public static long getImplicitWaitSeconds() {
        return Long.parseLong(System.getProperty("implicitWaitSeconds", "5"));
    }

    public static long getPageLoadTimeoutSeconds() {
        return Long.parseLong(System.getProperty("pageLoadTimeoutSeconds", "30"));
    }
}

