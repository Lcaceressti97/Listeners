package hn.com.tigo.core.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class GetProperties {

    private static final Properties prop = getProperties();

    public static Properties getProperties() {
        return (prop != null) ? prop : getProperties(true);
    }

    public static Properties getProperties(boolean reload) {
        Properties innerProp = new Properties();
        InputStream inputStream = GetProperties.class.getResourceAsStream(
                "services.properties");
        if (inputStream != null) {
            try {
                innerProp.load(inputStream);
            } catch (IOException e) {
                System.out.println(e.getLocalizedMessage());
            } finally {
                try {
                    inputStream.close();
                } catch (Exception ex) {
                }
            }
        }

        return innerProp;
    }

    public static String getProperty(final String property) {
        return getProperties().getProperty(property);
    }
}
