package hn.com.tigo.josm.tigoapi.driver.test;




import hn.com.tigo.josm.common.adapter.config.AdapterConfig;
import hn.com.tigo.josm.common.adapter.config.ConnectionConfig;
import hn.com.tigo.josm.common.adapter.config.DriverConfig;
import hn.com.tigo.josm.constans.ConstansGetUserDetails;
import hn.com.tigo.josm.constans.ConstansOnTheFlyBalance;
import hn.com.tigo.josm.constans.ConstansTagAndTrigger;
import hn.com.tigo.josm.constans.ConstantsGotoMarket;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.tigoapi.core.TigoApiDriver;

import javax.ejb.embeddable.EJBContainer;


/**
 * This class instantiates the object driver for the Tigo API task
 * tests.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @see
 * @since 10/10/2018
 */
public abstract class AbstractTest {

	/** The container. */
	protected static EJBContainer container;
	
	protected static TigoApiDriver driver;
	
	protected static ServiceSession serviceSession;
	
	AdapterConfig  config= new AdapterConfig();

	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public AbstractTest() throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
		
		DriverConfig driverConfig= new DriverConfig();

		ConnectionConfig tagtrigger= new ConnectionConfig();
		tagtrigger.getParameters().put("url", "http://192.168.159.14:7004/TagAndTrigger/TagAndTriggerService");
		driverConfig.getConnections().put(ConstansTagAndTrigger.TAG_TRIGGER_CONF, tagtrigger);

		ConnectionConfig getUserDetails= new ConnectionConfig();
		getUserDetails.getParameters().put("url", "http://192.168.161.59:8003/TigoAPIMFS/GetUserDetails/PS/GetUserDetails_PUB?wsdl");
		driverConfig.getConnections().put(ConstansGetUserDetails.GET_USER_DETAIL_CONF, getUserDetails);

		ConnectionConfig onTheFlyBalance= new ConnectionConfig();
		onTheFlyBalance.getParameters().put("url", "http://192.168.161.59:8003/MFS/GetOnTheFlyBalance/V1?WSDL");
		driverConfig.getConnections().put(ConstansOnTheFlyBalance.ON_FLY_BALANCE_CONF ,onTheFlyBalance);

		ConnectionConfig goToMarketQuery= new ConnectionConfig();
		goToMarketQuery.getParameters().put("url", "http://192.168.159.13:7004/ConsultaTigoMoneyWS/ConsultaTigoMoneyWSService?wsdl");
		driverConfig.getConnections().put(ConstantsGotoMarket.GOTO_MARKET_CONF ,goToMarketQuery);
		config.setDriverConfig(driverConfig);

		if (EjbContainerContext.JUNIT_TEST){
			serviceSession = (ServiceSession) container.getContext().lookup("java:global/Persistence/ServiceSession!hn.com.tigo.josm.persistence.core.ServiceSession");
		}else{
			 serviceSession = (ServiceSession) container.getContext().lookup("java:global/Persistence-1.1.3/ServiceSession!hn.com.tigo.josm.persistence.core.ServiceSession");
		}
		driver=new TigoApiDriver(config, serviceSession);
	}

}
