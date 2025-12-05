/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.service.consumer.ejb.utils;

import hn.com.tigo.cccportal.services.TabServiceResponse;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;
import hn.com.tigo.order.josmresponse.v1.JOSMResponse;
import org.apache.log4j.Logger;

/**
 *
 * Helper class that prints the log of every class in the EJB package according
 * to the response of each consumed method of each web service.
 *
 * @author Gary Gonzalez
 * @version 1.0
 * @since 30/05/2016 16:12:20
 *
 */
public final class GeneralResponse {

    /**
     * Attribute that determines the logger to use.
     */
    private static final Logger LOGGER = Logger.getLogger(GeneralResponse.class);

    /**
     * Gets new instance of GeneralResponse.
     */
    private GeneralResponse() {
    }

    /**
     * Prints the response of the service.
     *
     * @param response the response obtained by the web service
     * @param className the name of the class that uses this method
     */
    public static void responseMessage(final JOSMResponse response, final String className) {
        if (response.getResponseCode().compareTo(ServiceConsumerConstants.CODE_SUCCESSFULL) == 0) {
            LOGGER.info(ServiceConsumerConstants.OPEN_BRACKET + className + ServiceConsumerConstants.SEPARATOR
                    + ServiceConsumerConstants.METOD_EXECUTE_GET + ServiceConsumerConstants.DESC_CODE_SUCCESSFULL);
        } else {
            LOGGER.error(ServiceConsumerConstants.OPEN_BRACKET + className + ServiceConsumerConstants.SEPARATOR
                    + ServiceConsumerConstants.METOD_EXECUTE_GET + ServiceConsumerConstants.DESC_CODE_NOT_SUCCESSFULL
                    + response.getResponseMessage());
        }
    }

    /**
     * Prints the response of the service.
     *
     * @param response of the nexus web service
     * @param className the name of the nexus class that uses this method.
     */
    public static void responseTabService(final TabServiceResponse response, final String className) {
        if (!response.getTab().isEmpty()) {
            LOGGER.info(ServiceConsumerConstants.OPEN_BRACKET + className + ServiceConsumerConstants.SEPARATOR
                    + ServiceConsumerConstants.METOD_EXECUTE_GET + ServiceConsumerConstants.DESC_CODE_SUCCESSFULL);
        } else {
            LOGGER.warn(ServiceConsumerConstants.OPEN_BRACKET + className + ServiceConsumerConstants.SEPARATOR
                    + ServiceConsumerConstants.METOD_EXECUTE_GET + ServiceConsumerConstants.DESC_CODE_NOT_SUCCESSFULL);
        }
    }

    /**
     * Prints the response of the service.
     *
     * @param response of the nexus validate response method
     * @param className the name of the class that uses this method.
     */
    public static void responseValidateSession(
            final hn.com.tigo.cccportal.services.ValidateSessionResponse.Return response, final String className) {
        if (response.getCode().compareTo(ServiceConsumerConstants.NEXUS_CODE_SUCCESSFULL) == 0) {
            LOGGER.info(ServiceConsumerConstants.OPEN_BRACKET + className + ServiceConsumerConstants.SEPARATOR
                    + ServiceConsumerConstants.METOD_EXECUTE_GET + ServiceConsumerConstants.DESC_CODE_SUCCESSFULL);
        } else {
            LOGGER.warn(ServiceConsumerConstants.OPEN_BRACKET + className + ServiceConsumerConstants.SEPARATOR
                    + ServiceConsumerConstants.METOD_EXECUTE_GET + ServiceConsumerConstants.DESC_CODE_NOT_SUCCESSFULL
                    + response.getMessage());
        }
    }

    /**
     * Prints the response of the service.
     *
     * @param response the persist log response of nexus web services.
     * @param className the name of the class that uses this method.
     */
    public static void responsePersistLog(final hn.com.tigo.cccportal.services.PersistLogResponse.Return response,
            final String className) {
        if (response.getCode().compareTo(ServiceConsumerConstants.NEXUS_CODE_SUCCESSFULL) == 0) {
            LOGGER.info(ServiceConsumerConstants.OPEN_BRACKET + className + ServiceConsumerConstants.SEPARATOR
                    + ServiceConsumerConstants.METOD_EXECUTE_GET + ServiceConsumerConstants.DESC_CODE_SUCCESSFULL);
        } else {
            LOGGER.warn(ServiceConsumerConstants.OPEN_BRACKET + className + ServiceConsumerConstants.SEPARATOR
                    + ServiceConsumerConstants.METOD_EXECUTE_GET + ServiceConsumerConstants.DESC_CODE_NOT_SUCCESSFULL
                    + response.getMessage());
        }
    }
}
