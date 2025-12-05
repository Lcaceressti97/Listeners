package hn.com.tigo.ne.as400.tests;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.as400.AS400ServiceProvider;
import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.configuration.AS400Config;
import hn.com.tigo.ne.as400.constants.AS400Constants;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.as400.exceptions.AS400ServiceException;
import hn.com.tigo.ne.common.utils.AdittionalParams;
import hn.com.tigo.ne.common.utils.ConfigurationService;

/**
 * As400Test.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 15/03/2018 09:05:18 AM 2018
 */
public class As400Test {

	/** Attribute that determine aS400Config. */
	private AS400Config aS400Config;

	/** Attribute that determine aS400ServiceProvider. */
	private AS400ServiceProvider aS400ServiceProvider;

	/** Attribute that determine aS400Config. */
	private As400Event event;

	/**
	 * Instantiates a new as 400 test.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public As400Test() throws Exception {
		super();
	}

	/**
	 * Test.
	 */
	@Test
	public void test() {

		try {
			this.getConnection();
			final As400Event response = this.aS400ServiceProvider.readQueue();

			if (response != null) {
				final String transaction = response.getTransactionId();
				System.out.println("Created :: " + transaction);
				final boolean result = CassandraServices.updateTransaction(0, "success", "external", transaction);
				System.out.println("Updated ::: " + result);
			}
		} catch (AS400ServiceException | IOException e) {
			e.printStackTrace();
		}

	}

	/**
	 * Test 1.
	 * 
	 * @throws JsonProcessingException
	 */
	@Test
	public void test1() throws JsonProcessingException {
		//final String result = "99999999|CREATE_CUSTOMER|AS_MOVIL|POS|HIB20|78965465|IDTRANSACTION=PruebaQA050418|LAST_SERVICE={1;0;0;0;0;0}|CURRENT_SERVICE={0;0;0;0;0;0}|CUSTOMER_STATUS=A|RECONNECTION_OPT=40|COD_SERVICE_AS400=500|ACTION=R";
		final String result = "400062|DO_FORMS|ACTIVATION|||4070580027|IDTRANSACTION=1234-vbc-1235|TRANSTYPE=A|TRANSDATE=20180420|CUSTOMER=108251|SUBSNUMB=400062|PRODUCT=1|QUANTITY=14|COLLECTION_TYPE=M|PRICE=14.95|DESCRIPTION=DISPATCH MENSUAL|PRODUCT_STATE=|DOFORM_SUB=DOFORM400062|CYCLE=A";
		final String[] newResult = result.split("\\|");
		final String subscriber = newResult[0];
		final String event = newResult[1];
		final String subEvent = newResult[2];
		final String subscriberType = newResult[3];
		final String typePlann = newResult[4];
		final String annex = newResult[5];
		final As400Event json = new As400Event();
		json.setSubscriber(subscriber);
		json.setEventType(event);
		json.setSubevent(subEvent);
		json.setSubscriberType(subscriberType);
		json.setTypePlan(typePlann);
		json.setAnnex(annex);

		final List<String[]> additionalParams = new ArrayList<>();
		for (int i = 0; i < newResult.length; i++) {
			if (i >= AS400Constants.HEADER_LENGTH) {
				additionalParams.add(newResult[i].split("\\="));
			}
		}

		final String transaction = additionalParams.get(0)[1];
		json.setTransactionId(transaction);

		final ObjectMapper mapper = new ObjectMapper();
		json.setAdditionalsParams(this.fillAditionalParams(additionalParams, subEvent));

		System.out.println(mapper.writeValueAsString(json));

	}

	@Test
	public void test2() {

		this.getEvent();
		boolean result = CassandraServices.createTransaction(this.event);
		System.out.println("Created ::: " + result);
		result = CassandraServices.updateTransaction(0, "success", "external", "Trans_QA_flujo_amsys_2");
		System.out.println("Updated ::: " + result);

	}

	/**
	 * Gets the connection.
	 *
	 * @return the connection
	 * @throws AS400ServiceException
	 *             the AS 400 service exception
	 * @throws IOException 
	 * @throws JsonMappingException 
	 * @throws JsonParseException 
	 */
	private void getConnection() throws AS400ServiceException, IOException {
		final ObjectMapper mapper = new ObjectMapper();
		final byte[] result = ConfigurationService.getFileFromSystem("./properties/NE_AS400/NE_AS400.json");
		final String s = new String(result, StandardCharsets.UTF_8);
		this.aS400Config = mapper.readValue(s, AS400Config.class);
		this.aS400ServiceProvider = new AS400ServiceProvider(this.aS400Config);
	}

	/**
	 * Fill aditional params.
	 *
	 * @param entity
	 *            the entity
	 * @param additionalParams
	 *            the additional params
	 * @throws JsonProcessingException
	 *             the json processing exception
	 */
	private List<AdittionalParams> fillAditionalParams(final List<String[]> additionalParams, final String subevent)
			throws JsonProcessingException {
		final List<AdittionalParams> params = new ArrayList<>();
		AdittionalParams param = new AdittionalParams();
		param.setAttribute("subevent");
		param.setValue(subevent);
		params.add(param);

		for (String[] element : additionalParams) {
			if (element.length == 2) {
				param = new AdittionalParams();
				param.setAttribute(element[0]);
				param.setValue(element[1].trim());
				params.add(param);
			}
		}

		return params;

	}

	/**
	 * Gets the event.
	 *
	 * @return the event
	 */
	private void getEvent() {
		final ObjectMapper mapper = new ObjectMapper();
		final byte[] result = ConfigurationService.getFileFromSystem("./src/test/resources/config.json");

		try {
			final String s = new String(result, "UTF-8");
			this.event = mapper.readValue(s, As400Event.class);
		} catch (IOException e) {
			throw new IllegalArgumentException(e);
		}
	}

}
