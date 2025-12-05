package hn.com.tigo.josm.orchestrator.adapter.ckg.test;

import static org.junit.Assert.assertNotNull;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;

import org.junit.Test;
import org.w3c.dom.Document;

import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;
import com.tigo.resource.ckg.v1.schema.GetSeqCKGReqType;
import com.tigo.resource.ckg.v1.schema.ObjectFactory;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.ckg.driver.constants.CkgConstantsDriverResponse;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.HttpCkg;

public class HttpCkgTest extends AbstractTest {
	
	protected static JAXBContext context;

	private HttpCkg ckgHttp;
	
	static {
		try {
			context = objectFactoryCache.getJaxbContext(
					"com.tigo.enterprise.resources.parameters.simple.v1.schema:"
					+ "com.tigo.resource.ckg.v1.schema:"
					+ "hn.tigo.commons.resources.generalresponse:"
					+ "hn.tigo.commons.resources.parameters");
		} catch (JAXBException e) {
			LOGGER.error(CkgConstantsDriverResponse.ERROR_GENERATE_JAXCONTEXT_CLASS + e.getMessage());
			throw new IllegalArgumentException(e);
		}
	}

	public HttpCkgTest() {
		super();
		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put("Content-Type", "text/xml; charset=utf-8");
		httpProperties.put("Connection", "Keep-Alive");
		ckgHttp = new HttpCkg("http://192.168.128.105:8003/CKG/PS/CKGService?wsdl", httpProperties);
	}

	@Test
	public void test() throws SOAPException, AdapterException {

		final ParameterArray parameterVAlue = new ParameterArray();
		final List<ParameterType> parameters = parameterVAlue.getParameter();
		
		ParameterType parameterType = new ParameterType();
		parameterType.setName("");
		parameterType.setValue("9800054");
		parameters.add(parameterType);

		parameterType = new ParameterType();
		parameterType.setName("PLATFORM");
		parameterType.setValue("AS400");
		parameters.add(parameterType);
		String type = "ASSET";

		final GetSeqCKGReqType seqCKGReqType = new GetSeqCKGReqType();
		seqCKGReqType.setParameters(parameterVAlue);
		seqCKGReqType.setType(type);

		final ObjectFactory objectFactory = new ObjectFactory();
		final String request = crearRequestHttp(objectFactory.createGetSeqCKGRequest(seqCKGReqType));
		final String response = ckgHttp.invoke(request, StandardCharsets.UTF_8);
		assertNotNull(response);
	}

	protected String crearRequestHttp(final Object jaxbClass) throws AdapterException {
		String response = null;

		try (final ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
			final Marshaller marshaller = context.createMarshaller();
			final Document document = objectFactoryCache.getDocumentBuilderFactory().newDocumentBuilder().newDocument();
			marshaller.marshal(jaxbClass, document);
			final SOAPMessage soapMessage = objectFactoryCache.getMessageFactory().createMessage();
			soapMessage.getSOAPBody().addDocument(document);
			soapMessage.getSOAPPart().getEnvelope().removeNamespaceDeclaration("SOAP-ENV");
			soapMessage.getSOAPPart().getEnvelope().addNamespaceDeclaration("soap",
					"http://www.w3.org/2003/05/soap-envelope");
			soapMessage.getSOAPPart().getEnvelope().setPrefix("soap");
			soapMessage.getSOAPHeader().setPrefix("soap");
			soapMessage.getSOAPBody().setPrefix("soap");
			soapMessage.writeTo(outputStream);
			response = new String(outputStream.toByteArray(), StandardCharsets.UTF_8);
			response = response.replace("http://schemas.xmlsoap.org/soap/envelope/",
					"http://www.w3.org/2003/05/soap-envelope");
		} catch (JAXBException | SOAPException | IOException | ParserConfigurationException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return response;
	}

}
