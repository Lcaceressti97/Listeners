package hn.com.tigo.cpe.siebel.driver.operation.test;

import javax.ejb.EJB;
import javax.ejb.embeddable.EJBContainer;

import org.apache.log4j.Logger;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.persistence.core.ServiceSession;

/**
 * AbstractTest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 08-09-2018 05:35:57 PM 2018
 */
public class AbstractTest {

	/** Attribute that determine container. */
	protected static EJBContainer container;

	/** Attribute that determine driver. */
	protected static SiebelDriver driver;
	
	String endpoint = "http://192.168.185.49:8003/notification/updateStatus/v1";

	String suscriber = "99914465";
	
	String currentStatus = "00000001000000010000";

	String previousStatus = "00000001000000000000";

	String annex = "11065";
	
	String activationType = "PREPAGO";
	
	String platform = "CBS";
	
	String asset = "6000287163";
	
	String simcardId = "8950402502373792768";
	
	String msisdn = "50430041140";
	
	String billing = "6006161843";
	
	String docType = "CEDULADEIDENTIDADPERSONAL";
	
	String docCountry = "HONDURAS";
	
	String clientType = "PERSONANATURAL";
	
	String lastName = "QA";
	
	String firstName = "PNEW";
	
	String typeClient = "ID";
	
	String valueClient = "1014885288";
	
	String transactionId = "1014885288";
	
	String endpointCA = "http://192.168.128.211:8003/siebel/activation/asset/v1";
	
	String endpointGSCI = "http://192.168.185.39:8003/crmvass/ConsultarDatosSimCardService/v2";
	
	String endpointGPI = "http://192.168.185.39:8003/CRM_FUSION_LEGACY/CRM/PS/RNPServiceV2_PV";
	
	String endpointGS = "http://192.168.128.105:8003/enterprise/business/CRMScoring/Scoring/V1";
	
	String endpointAMQ = "http://192.168.128.211:8003/Siebel_RA/AssetManagementQuery_Siebel_RA";
	
	String endpointAMU = "http://192.168.128.211:8003/Siebel_RA/AssetManagementUpdate_Siebel_RA";
	
	String endpointUSR = "http://192.168.128.211:8003/resource_adapter/upsert_service_request/v1";
	
	String userName = "trasnunionUserTest";
	
	String password = "Tigo2019";
	

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractTest.class);

	/** Attribute that determine serviceSession. */
	@EJB
	private ServiceSession serviceSession;

	
	
	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws AdapterException the adapter exception
	 */
	public AbstractTest() throws AdapterException {
		container = EjbContainerContext.INSTANCE.getContainer();
		driver = new SiebelDriver(endpointCA, endpoint, endpointGSCI, endpointGPI, endpointGS, endpointAMQ, endpointAMU, endpointUSR, userName, password);
	}

}
