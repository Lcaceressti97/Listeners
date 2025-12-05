package hn.com.tigo.home.supermarket.configapp;

import java.util.Calendar;
import java.util.Map;
import java.util.UUID;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.digital.common.provider.AdapterLogProvider;
import hn.com.tigo.digital.common.provider.ParameterAdapterProvider;
import hn.com.tigo.home.supermarket.component.ThreadRun;
import hn.com.tigo.home.supermarket.exceptions.GeneralException;


public class ConfigApp {

	private static final String ERROR = "ERROR";
	private static final String MGS_ERROR = "Error al consumir los parametros";
	private static final Logger LOGGER = LogManager.getLogger(ConfigApp.class.getName());

	public ConfigApp(){
		
	}

	/**
	 * Encargado de obtener la configuracion de los parametros
	 * @param idAdapter
	 * @return
	 * @throws ScheduleException 
	 */
	public Map<String, String> getParameterService(String idAdapter, String endpoint) throws GeneralException {
		ParameterAdapterProvider provider = new ParameterAdapterProvider();
		
		Calendar initialDate = Calendar.getInstance();
		try {
			return provider.getAdapterParameter(idAdapter, endpoint);
	
		} catch (Exception e) {
			
			
			String uti = UUID.randomUUID().toString();
			
			LOGGER.info("UTI PARA VER LOGS CUANDO FALLA PARAMETROS: "+ uti);
			
		   AdapterLogProvider log = new AdapterLogProvider("127", uti, "http://192.168.105.47:8003/tigo/hn/digital/sb/digitalLogs/writeLogTransactionProxyService/V1");

			log.createDetail("Error Al Consumir Parametros", initialDate, "http://192.168.105.47:8003/tigo/hn/digital/sb/digitalLogs/writeLogTransactionProxyService/V1",
					"ERROR al consumir parametros", "Error","http://192.168.105.47:8003/tigo/hn/digital/sb/digitalLogs/writeLogTransactionProxyService/V1");

			doLogs("0", "ERROR", "MSG_ERROR_GET_ADITTIONAL","PROCESS_ADAPTER",log);
			
			throw new GeneralException(ERROR, "EXCEPTION", MGS_ERROR, e.getLocalizedMessage(), e);
		}
	}
	
	public void doLogs(final String subscriber, final String status, final String description,
			final String proccessAdapter,AdapterLogProvider log) {
		if (log != null) {
			try {
				log.createMasterLog(subscriber, status, description, proccessAdapter);
				log.almacenamientoLogs();
			} catch (Exception e) {
				LOGGER.error(e);
			}

		}
	}
}
