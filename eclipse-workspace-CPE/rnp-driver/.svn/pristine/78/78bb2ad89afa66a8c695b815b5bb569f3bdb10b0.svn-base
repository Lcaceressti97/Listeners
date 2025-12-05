package hn.com.tigo.josm.orchestrator.adapter.rnp;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.fail;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.http.HttpUrlConnection;
import hn.com.tigo.josm.orchestrator.adapter.rnp.dto.RnpInformation;
import hn.com.tigo.josm.orchestrator.adapter.rnp.utils.RnpDriverConstants;

@RunWith(MockitoJUnitRunner.class)
public class RnpDriverTest {

	private static final Logger LOGGER = Logger.getLogger(RnpDriverTest.class);
	private static final String ID_NUM = "0801190000000";
	private static final String ENDPOINT = "http://192.168.109.65:8080/RNPServiceV2/services/ServicePort";
	private static final int CONNECT_TIMEOUT = 10000;
	private static final int READ_TIMEOUT = 10000;
	
	private RNPDriver driver;
	
	@Mock
	private HttpUrlConnection httpUrlConnection;
	
	@Before
	public void setup() throws IOException, AdapterException {
		driver = new RNPDriver(ENDPOINT, CONNECT_TIMEOUT, READ_TIMEOUT);
		driver.getObjectFactoryCache();
		final String request = String.format(RnpDriverConstants.REQUEST_TEMPLATE, RnpDriverConstants.ID_APP_VALUE, ID_NUM);
		when(httpUrlConnection.sendPost(request, true)).thenReturn(generateResponse());
	}
	
	@Test
	public void getRnpInformation_should_return_info() {
		LOGGER.info("Init rnp driver test");
		try {
			final RnpInformation rnpInformation = driver.getRnpInformation(ID_NUM);
			assertNotNull(rnpInformation);
		} catch (AdapterException e) {
			LOGGER.error(e.getMessage());;
			fail();
		}
		LOGGER.info("End rnp driver test");
	}
	
	private String generateResponse() {
		return "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">\r\n" + 
				"   <soap:Body>\r\n" + 
				"      <ns2:recuperacionResponse xmlns:ns2=\"http://servicios.tigo.com.hn/\">\r\n" + 
				"         <return>\r\n" + 
				"            <identidad>0801190000000</identidad>\r\n" + 
				"            <primer_nombre>Juan</primer_nombre>\r\n" + 
				"            <segundo_nombre>Felipe</segundo_nombre>\r\n" + 
				"            <primer_apellido>Perez</primer_apellido>\r\n" + 
				"            <segundo_apellido>Perez</segundo_apellido>\r\n" + 
				"            <fecha_nacimiento>1990-05-21T00:00:00-06:00</fecha_nacimiento>\r\n" + 
				"            <sexo>1</sexo>\r\n" + 
				"            <token>16879648</token>\r\n" + 
				"            <errorCode>SUCCESS</errorCode>\r\n" + 
				"            <errorText>Consulta exitosa</errorText>\r\n" +
				"            <errorOccured>0</errorOccured>\r\n" + 
				"         </return>\r\n" + 
				"      </ns2:recuperacionResponse>\r\n" + 
				"   </soap:Body>\r\n" + 
				"</soap:Envelope>";
	}
	
}
