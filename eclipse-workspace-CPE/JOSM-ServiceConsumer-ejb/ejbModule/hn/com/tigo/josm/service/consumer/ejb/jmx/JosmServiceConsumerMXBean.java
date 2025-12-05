/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.service.consumer.ejb.jmx;

/**
 *
 * Interface responsible to expose the resetCache method.
 *
 * @author Gary Gonzales Zepeda
 * @version 1.0
 * @since 30/05/2016 16:17:51
 *
 */
public interface JosmServiceConsumerMXBean {

    /**
     * Resets the cache refreshing an XML configuration file on the server.
     */
    void resetCache();
}
