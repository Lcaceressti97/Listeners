package hn.com.tigo.josm.service.consumer.ejb.test;

import static org.junit.Assert.fail;

import javax.json.JsonObject;

import org.junit.Test;

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.utils.JsonLoader;

/**
 * The class JsonLoaderTest contains the <Usage of this class> for
 * JOSM-ServiceConsumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jul 14, 2017
 */
public class JsonLoaderTest extends AbstractTest {

	/**
	 * Instantiates a new json loader test.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public JsonLoaderTest() throws Exception {
		super();
	}

	/**
	 * Test load data.
	 */
	@Test
	public void testLoadDataRolls() {
		final JsonLoader jsonLoader = new JsonLoader(84000000, "./properties/josm/service/consumer/josmRolls.json");
		try {
			final JsonObject config = jsonLoader.retrieve().getJsonObject("config");
			final JsonObject jsonConfig = config.getJsonObject("CSD Arquitecto");
			jsonConfig.getJsonString("partition").getString();
		} catch (CacheException e) {
			fail("Not yet implemented");
			e.printStackTrace();
		}

	}

	/**
	 * Test load data risk.
	 */
	@Test
	public void testLoadDataRisk() {
		final JsonLoader jsonLoader = new JsonLoader(84000000, "./properties/josm/service/consumer/partitionRisk.json");
		try {
			final JsonObject config = jsonLoader.retrieve().getJsonObject("risk");
			final JsonObject jsonConfig = config.getJsonObject("JOSM");
			jsonConfig.getJsonNumber("levelRisk").intValue();
		} catch (CacheException e) {
			fail("Not yet implemented");
			e.printStackTrace();
		}

	}

}
