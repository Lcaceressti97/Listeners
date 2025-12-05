package hn.com.tigo.home.supermarket.repository;

import java.util.List;

import javax.management.AttributeNotFoundException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.ObjectName;
import javax.management.ReflectionException;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.digital.supermarket.eventnotification.dto.TbServerDto;
import hn.com.tigo.digital.supermarket.eventnotification.entities.TbServerEntity;




public class ServerManager {

	private static final Logger LOGGER = LogManager.getLogger(ServerManager.class.getName());

	private ServerManager() {
		//
	}

	/**
	 * Obtiene los datos del servidor, como su nombre, puerto
	 * 
	 * @return
	 */
	public static String getServerNamePort() {
		String serverName = "";

		try {
			serverName = System.getProperty("weblogic.Name");
			InitialContext ctx = new InitialContext();
			MBeanServer server = (MBeanServer) ctx.lookup("java:comp/env/jmx/runtime");
			ObjectName objName = new ObjectName("com.bea:Name=" + serverName + ",Type=Server");
			Integer port = (Integer) server.getAttribute(objName, "ListenPort");

			serverName += ":" + port;

		} catch (NamingException | MalformedObjectNameException | MBeanException | AttributeNotFoundException
				| InstanceNotFoundException | ReflectionException e) {
			LOGGER.error(e.getLocalizedMessage(), e);
		}
		return serverName;
	}

	/**
	 * Obtiene el numero del servidor en el que se encuentra la aplicacion
	 * 
	 * @param enviroment
	 * @param sql
	 * @param persistenceUnitName
	 * @return
	 */
	public static int obtainServerNumber(String enviroment, String sql, String persistenceUnitName) {

		LOGGER.info("Obteniendo numero de servidor");
		String serverNameport = getServerNamePort();
		TbServerEntity serverMapEntity = new TbServerEntity();
		serverMapEntity.connect(persistenceUnitName);
		List<TbServerDto> servers = serverMapEntity.selectServerMap(sql, enviroment, serverNameport.split(":")[0],
				serverNameport.split(":")[1]);
		if (servers.isEmpty()) {
			return -1;
		}
		return Integer.parseInt(servers.get(0).getId());
	}

}
