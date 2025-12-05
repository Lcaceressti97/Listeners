package test.java.hn.com.tigo.josm.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import hn.com.tigo.josm.gateway.services.rest.ExecuteComplexProductOrderRest;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.client.Entity;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.jmock.Expectations;
import org.jmock.Mockery;
import org.junit.Test;

/**
 * ExecuteComplexProductOrderRestJerseyTest . This class do a Jersey test to
 * /complexproduct service
 * 
 * @author Juan Pablo
 * @version
 * @see
 * @since 17/11/2014 11:17:42 2014
 */
public class ExecuteComplexProductOrderRestJerseyTest extends JerseyTest {

	/**
	 * Instantiates a new execute complex product order rest jersey test.
	 */
	public ExecuteComplexProductOrderRestJerseyTest() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.glassfish.jersey.test.JerseyTest#configure()
	 */
	@Override
	protected Application configure() {
		return new ResourceConfig(ExecuteComplexProductOrderRest.class);
	}

	/**
	 * Post1.
	 * 
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void post1() throws IOException {
		String str = "{\"channelId\": nnnnnn,\"externalTransacionId\": \"98338782\",\"comment\": \"2\",\"orderRequestDetail\": "
				+ "["
				+ "{"
				+ "\"subscriberId\" : \"12345\",\"productId\" : 1,\"quantity\" : 1,\"orderType\" : \"aaaa\","
				+ "\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] "
				+ "}"
				+ ","
				+ "{"
				+ "\"subscriberId\" : \"12345\",\"productId\" : 1,\"quantity\" : 1,\"orderType\" : \"aaaa\","
				+ "\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] "
				+ "}"
				+ "]"
				+ "}";
		Entity<String> entity = Entity.entity(str, MediaType.APPLICATION_JSON);
		Response response = target("/complexproduct").request().post(entity);
		assertEquals(response.getStatus(), 200);
		assertEquals(response.readEntity(String.class), "{\"code\":1,\"message\":\"Input Request Invalid\"}");
		System.out.println(response);
	}

	/**
	 * Post2.
	 * 
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void post2() throws IOException {
		String str = "{\"channelId\": 1,\"externalTransacionId\": \"98338782\",\"comment\": \"2\",\"orderRequestDetail\": "
				+ "["
				+ "{"
				+ "\"subscriberId\" : \"12345\",\"productId\" : gggggg,\"quantity\" : 1,\"orderType\" : \"aaaa\","
				+ "\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] "
				+ "}"
				+ ","
				+ "{"
				+ "\"subscriberId\" : \"12345\",\"productId\" : 1,\"quantity\" : 1,\"orderType\" : \"aaaa\","
				+ "\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] "
				+ "}"
				+ "]"
				+ "}";
		Entity<String> entity = Entity.entity(str, MediaType.APPLICATION_JSON);
		Response response = target("/complexproduct").request().post(entity);
		assertEquals(response.getStatus(), 200);
		assertEquals(response.readEntity(String.class), "{\"code\":1,\"message\":\"Input Request Invalid\"}");
		System.out.println(response);
	}

	/**
	 * Post3.
	 * 
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void post3() throws IOException {
		String str = "{\"channelId\": 1,\"externalTransacionId\": \"98338782\",\"comment\": \"2\",\"orderRequestDetail\": "
				+ "["
				+ "{"
				+ "\"subscriberId\" : \"12345\",\"productId\" : 98338782,\"quantity\" : 1,\"orderType\" : \"aaaa\","
				+ "\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] "
				+ "}"
				+ ","
				+ "{"
				+ "\"subscriberId\" : \"12345\",\"productId\" : 1,\"quantity\" : kkkkkkkkkkk,\"orderType\" : \"aaaa\","
				+ "\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] "
				+ "}"
				+ "]"
				+ "}";
		Entity<String> entity = Entity.entity(str, MediaType.APPLICATION_JSON);
		Response response = target("/complexproduct").request().post(entity);
		assertEquals(response.getStatus(), 200);
		assertEquals(response.readEntity(String.class), "{\"code\":1,\"message\":\"Input Request Invalid\"}");
		System.out.println(response);
	}

	/**
	 * Post4 simple request.
	 * 
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void post4SimpleRequest() throws IOException {
		final StringBuilder sbRequestJson = new StringBuilder();
		sbRequestJson.append("{" + "  \"channelId\": 1," + "  \"subscriberId\": \"12345678\",");
		sbRequestJson.append("  \"productId\": 1," + "  \"externalTransacionId\": \"\",");
		sbRequestJson.append("  \"comment\": \"Prueba_ActivateProductRest\","
				+ "  \"additionalParameters\": [");
		sbRequestJson.append("    {" + "      \"key\": \"desiredPaymentMethod\","
				+ "      \"value\": \"DPM\"");
		sbRequestJson.append("    }," + "    {" + "      \"key\": \"PlatformCode\","
				+ "      \"value\": \"2\"");
		sbRequestJson.append("    }" + "  ]" + "}");

		final Entity<String> entity = Entity.entity(sbRequestJson.toString(), MediaType.APPLICATION_JSON);
		final Response response = target("/complexproduct").request().post(entity);
		assertEquals(response.getStatus(), 200);
		assertEquals(response.readEntity(String.class), "{\"code\":1,\"message\":\"Input Request Invalid\"}");
		System.out.println(response);
	}

	/**
	 * Post5.
	 * 
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void post5() throws IOException {
		String str = "{\"channelId\": 1,\"externalTransacionId\": \"98338782\",\"comment\": \"2\",\"orderRequestDetail\": "
				+ "["
				+ "{"
				+ "\"subscriberId\" : \"12345\",\"productId\" : 1,\"quantity\" : 1,\"orderType\" : \"PURCHASE\","
				+ "\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] "
				+ "}"
				+ ","
				+ "{"
				+ "\"subscriberId\" : \"12345\",\"productId\" : 1,\"quantity\" : 1,\"orderType\" : \"PURCHASE\","
				+ "\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] "
				+ "}"
				+ "]"
				+ "}";
		final Entity<String> entity = Entity.entity(str, MediaType.APPLICATION_JSON);
		target("/complexproduct").request().post(entity);
		assertNotNull(entity);
	}

	/**
	 * Post6.
	 * 
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void post6() throws IOException {
		String strSimpleOk = "{" + "  \"channelId\": 1," + "  \"subscriberId\": \"12345678\","
				+ "  \"productId\": 1," + "  \"externalTransacionId\": \"\","
				+ "  \"comment\": \"Prueba_ActivateProductRest\"," + "  \"additionalParameters\": ["
				+ "    {" + "      \"key\": \"desiredPaymentMethod\"," + "      \"value\": \"DPM\""
				+ "    }," + "    {" + "      \"key\": \"PlatformCode\"," + "      \"value\": \"2\""
				+ "    }" + "  ]" + "}";

		final Entity<String> entity = Entity.entity(strSimpleOk, MediaType.APPLICATION_JSON);
		target("/complexproduct").request().post(entity);
		assertNotNull(entity);
	}

	/**
	 * Post7.
	 * 
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@Test
	public void post7() throws IOException {
		String strSimpleOk = "{" + "  \"channelId\": 1," + "  \"subscriberId\": \"91234567\","
				+ "  \"productId\": 1," + "  \"externalTransacionId\": \"\","
				+ "  \"comment\": \"Prueba_ActivateProductRest\"," + "  \"additionalParameters\": ["
				+ "    {" + "      \"key\": \"desiredPaymentMethod\"," + "      \"value\": \"DPM\""
				+ "    }," + "    {" + "      \"key\": \"PlatformCode\"," + "      \"value\": \"2\""
				+ "    }" + "  ]" + "}";

		final Entity<String> entity = Entity.entity(strSimpleOk, MediaType.APPLICATION_JSON);
		target("/complexproduct").request().post(entity);
		assertNotNull(entity);
	}

	/**
	 * Test execute complex product order rest.
	 */
	@Test
	public void testExecuteComplexProductOrderRest() {

		ExecuteComplexProductOrderRest executeComplexProductOrderRest = new ExecuteComplexProductOrderRest();
		String json = "{\"channelId\": 1,\"externalTransacionId\": \"1\",\"comment\": \"COMM\",\"orderRequestDetail\": [{\"subscriberId\" : \"91234567\",\"productId\" : 1,\"quantity\" : 1,\"orderType\" : \"PURCHASE\",\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] },{\"subscriberId\" : \"91234567\",\"productId\" : 1,\"quantity\" : 1,\"orderType\" : \"PURCHASE\",\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] }]}";

		final Mockery mockery = new Mockery();
		final HttpServletRequest myHttpServletRequest = mockery.mock(HttpServletRequest.class);
		mockery.checking(new Expectations() {
			{
				oneOf(myHttpServletRequest).getUserPrincipal().getName();
				allowing(myHttpServletRequest).getUserPrincipal().getName();

				oneOf(myHttpServletRequest).getRemoteAddr();
				allowing(myHttpServletRequest).getRemoteAddr();
			}
		});

		executeComplexProductOrderRest.execute(myHttpServletRequest, json);

		assertNotNull(executeComplexProductOrderRest);

	}

	/**
	 * Test execute complex product order rest null.
	 */
	@Test
	public void testExecuteComplexProductOrderRestNull() {

		final ExecuteComplexProductOrderRest executeComplexProductOrderRest = new ExecuteComplexProductOrderRest();
		final String json = "{\"channelId\": 1,\"externalTransacionId\": \"1\",\"comment\": \"COMM\",\"orderRequestDetail\": [{\"subscriberId\" : \"91234567\",\"productId\" : 1,\"quantity\" : 1,\"orderType\" : \"PURCHASE\",\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] },{\"subscriberId\" : \"91234567\",\"productId\" : 1,\"quantity\" : 1,\"orderType\" : \"PURCHASE\",\"additionalParameters\":[{ \"key\": \"PlatformCode\", \"value\": \"2\"}] }]}";
		executeComplexProductOrderRest.execute(null, json);
		assertNotNull(executeComplexProductOrderRest);

	}

}
