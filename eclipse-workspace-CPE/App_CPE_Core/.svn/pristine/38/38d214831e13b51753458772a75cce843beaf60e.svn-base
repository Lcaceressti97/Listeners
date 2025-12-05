package hn.com.tigo.ocep.common.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * Carga la configuracion de las propiedades de la aplicacion.
 * @author diego fagua
 */
public class ConfigurationLoader {

    private static final Log LOGGER = LogFactory.getFactory().getInstance(ConfigurationLoader.class);

    /**
     * instance of the loader.
     */
    private static ConfigurationLoader loader = new ConfigurationLoader();

    /**
     * configuration container.
     */
    private Properties properties;

    public void loadProperties(String resource) {
        FileInputStream fileInputStream = null;
        properties = new Properties();
        try {
            fileInputStream = new FileInputStream(resource);
            properties.load(fileInputStream);
        } catch (FileNotFoundException e) {
            LOGGER.error("EXCEPTION FileNotFoundException :: " + e.getMessage(), e);
        } catch (IOException e) {
            LOGGER.error("EXCEPTION IOException :: " + e.getMessage(), e);
        } catch (Exception e) {
            LOGGER.error("EXCEPTION Exception :: " + e.getMessage(), e);
        } finally {
            try {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            } catch (IOException e) {
                LOGGER.error("IOException close input properties :: " + e.getMessage(), e);
            }
        }
    }

    protected ConfigurationLoader() {
    }

    public static ConfigurationLoader getInstance() {
        return loader;
    }

    /**
     * Obtiene el valor de la propiedad con nombre (name).
     *
     * @param name
     *            nombre de la propiedad
     * @param resource
     *            Localizacion de la fuente de recursos
     * @return
     */
    public String getProperty(String resource, String name) {
        if (properties == null) {
            loadProperties(resource);
        }
        return properties.getProperty(name);
    }

    public boolean getPropertyBoolean(String resource, String name) {

        String property = getProperty(resource, name);
        return (property != null && Boolean.valueOf(property));

    }

    public int getPropertyInt(String resource, String name) {
        if (properties == null) {
            loadProperties(resource);
        }
        String property = getProperty(resource, name);
        if (property != null) {
            return Integer.valueOf(property);
        } else
            return -1;
    }
}
