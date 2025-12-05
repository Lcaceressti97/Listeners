/*
 * 
 * 
 * @Tigo Honduras (R) 2019
 */
package hn.com.tigo.util.application.exception;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

/**
 * Solo para uso interno de la API
 */
class Messages {

    /**
     * The Constant BUNDLE_NAME.
     */
    private static final String BUNDLE_NAME = "messages"; //$NON-NLS-1$

    /**
     * The Constant RESOURCE_BUNDLE.
     */
    private static final ResourceBundle RESOURCE_BUNDLE = ResourceBundle.getBundle(BUNDLE_NAME);

    /**
     * Instantiates a new messages.
     */
    private Messages() {
    }

    /**
     * Gets the string.
     *
     * @param key the key
     * @return the string
     */
    public static String getString(String key) {
        try {
            return RESOURCE_BUNDLE.getString(key);
        } catch (MissingResourceException e) {
            return '!' + key + '!';
        }
    }
}
