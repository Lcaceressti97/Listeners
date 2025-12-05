package hn.com.tigo.josm.orchestrator.adapter.kannel.driver;

import java.util.Calendar;

/**
 * The configuration Json for Prestamito
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 06/03/2017
 *
 */
public class KannelConfigurationPrestamito {
	private static String baseUrl;
	private static String user;
	private static String pass;
	private static int timeExpiration;
	private static Calendar ultimaFechaEjecucion;
	/**
	 * @return the baseUrl
	 */
	public static final String getBaseUrl() {
		return baseUrl;
	}
	/**
	 * @param baseUrl the baseUrl to set
	 */
	public static final void setBaseUrl(String baseUrl) {
		KannelConfigurationPrestamito.baseUrl = baseUrl;
	}
	/**
	 * @return the user
	 */
	public static final String getUser() {
		return user;
	}
	/**
	 * @param user the user to set
	 */
	public static final void setUser(String user) {
		KannelConfigurationPrestamito.user = user;
	}
	/**
	 * @return the pass
	 */
	public static final String getPass() {
		return pass;
	}
	/**
	 * @param pass the pass to set
	 */
	public static final void setPass(String pass) {
		KannelConfigurationPrestamito.pass = pass;
	}
	/**
	 * @return the timeExpiration
	 */
	public static final int getTimeExpiration() {
		return timeExpiration;
	}
	/**
	 * @param timeExpiration the timeExpiration to set
	 */
	public static final void setTimeExpiration(int timeExpiration) {
		KannelConfigurationPrestamito.timeExpiration = timeExpiration;
	}
	/**
	 * the ultimaFechaEjecucion
	 */
	public static final Calendar getUltimaFechaEjecucion() {
		return ultimaFechaEjecucion;
	}
	/**
	 * ultimaFechaEjecucion the ultimaFechaEjecucion to set
	 */
	public static final void setUltimaFechaEjecucion(Calendar ultimaFechaEjecucion) {
		KannelConfigurationPrestamito.ultimaFechaEjecucion = ultimaFechaEjecucion;
	}
	
}
