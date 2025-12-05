package hn.com.tigo.josm.orchestrator.adapter.as400.test;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.josm.common.cache.ObjectFactoryCache;
import hn.com.tigo.josm.common.configuration.dto.ConfigurationType;
import hn.com.tigo.josm.common.configuration.dto.ResponseJOSM;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;

/**
 * AS400AdapterExecuteTaskTest.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 26/05/2015 09:38:08 AM 2015
 */
public class AS400AdapterConfigTest {

	/** The object factory cache. */
	private static ObjectFactoryCache objectFactoryCache = ObjectFactoryCache.getInstance();

	private final static String JSON_FILE = "./src/test/resources/AS400Adapter.json";

	private final static String JSON_FILE_PRD = "./src/test/resources/As400prd.json";

	private final static String XML_FILE = "./src/test/resources/AS400Adapter.xml";

	@Test
	public void readConfigJson() {

		try {
			final ObjectMapper objectMapper = objectFactoryCache.getObjectMapper();
			final AS400AdapterConfigType config = objectMapper.readValue(new FileInputStream(JSON_FILE_PRD),
					AS400AdapterConfigType.class);
			assertEquals("AS400_DS", config.getDriverConfig().getEndPoint());
			System.out.println(config.getDriverConfig().getEndPoint());
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	// @Test
	public void writeConfigJson() {
		try {
			final JAXBContext jaxbContext = JAXBContext.newInstance(ResponseJOSM.class);
			final Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
			final File file = new File(XML_FILE);
			final ResponseJOSM response = ResponseJOSM.class.cast(jaxbUnmarshaller.unmarshal(file));
			final ConfigurationType configurationType = response.getConfigurations();
			final ObjectMapper objectMapper = objectFactoryCache.getObjectMapper();
			JAXBElement<hn.com.tigo.josm.common.configuration.dto.AS400AdapterConfigType> config = (JAXBElement<hn.com.tigo.josm.common.configuration.dto.AS400AdapterConfigType>) configurationType
					.getAdapterConfig();
			System.out.println(objectMapper.writeValueAsString(config));
		} catch (JAXBException | JsonProcessingException e) {
			e.printStackTrace();
		}

	}

}
