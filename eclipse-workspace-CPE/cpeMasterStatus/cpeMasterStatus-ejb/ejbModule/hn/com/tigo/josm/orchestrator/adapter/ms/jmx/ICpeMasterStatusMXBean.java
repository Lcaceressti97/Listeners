package hn.com.tigo.josm.orchestrator.adapter.ms.jmx;

/**
 * ICpeMasterStatusMXBean.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 10/08/2018 09:25:22 AM 2018
 */
public interface ICpeMasterStatusMXBean {
	
	 /**
     * Resets the cache from Cassandra Connection.
     */
    void resetCache();

}
