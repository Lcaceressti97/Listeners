/*
 * 
 */
package test.java.hn.com.tigo.josm.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import hn.com.tigo.josm.common.dto.MetaOrderRequest;
import hn.com.tigo.josm.common.order.AdditionalParameters;
import hn.com.tigo.josm.common.order.ComplexOrderRequest;
import hn.com.tigo.josm.common.order.EnumOrderType;
import hn.com.tigo.josm.common.order.OrderRequestDetail;
import hn.com.tigo.josm.common.order.Parameter;
import hn.com.tigo.josm.common.order.SimpleOrderRequest;
import hn.com.tigo.josm.gateway.services.rest.ActivateProductRest;
import hn.com.tigo.josm.gateway.services.rest.DeactivateProductRest;
import hn.com.tigo.josm.gateway.services.rest.GeneralActionProduct;
import hn.com.tigo.josm.gateway.services.rest.LoanProductRest;
import hn.com.tigo.josm.gateway.services.rest.PurchaseProductRest;
import hn.com.tigo.josm.gateway.services.rest.SellProductRest;
import hn.com.tigo.josm.gateway.services.rest.TransferProductRest;
import hn.com.tigo.josm.gateway.services.rest.util.Json;
import hn.com.tigo.josm.gateway.services.rest.util.ValidateComplexProductJSON;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.client.Entity;
import javax.ws.rs.core.Application;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.test.JerseyTest;
import org.glassfish.jersey.test.TestProperties;
import org.jmock.Expectations;
import org.jmock.Mockery;
import org.junit.BeforeClass;
import org.junit.Test;

import com.google.gson.Gson;

/**
 * ServicesTest for ActivateProductRest.
 * 
 * @author Jhon Cortes <mailto:jcortesg@stefaninicolombia.com />
 * @version
 * @since 13-nov-2014 19:55:47 2014
 */
public class ProductServiceTest extends JerseyTest {

	/** The Constant RESPONSE_OK. */
	private static final int RESPONSE_OK = 200;

	/** The Constant RESPONSE_OK. */
	private static final int RESPONSE_BAD = 404;

	/** The Constant RESPONSE_OK. */
	private static final String ACTIVATE_PRODUCT = "/activateproduct";

	/** The Constant PARAM_CHANNEL_ID. */
	private static final String PARAM_CHANNEL_ID = "channelId";

	/** The Constant PARAM_EXTERNAL_TRANSACTION_ID. */
	private static final String PARAM_EXTERNAL_TRANSACTION_ID = "externalTransacionId";

	/** The Constant PARAM_COMMENT. */
	private static final String PARAM_COMMENT = "comment";

	/** The Constant PARAM_PRODUCT_REQUEST_ORDER_INSTANCE. */
	private static final String PARAM_PRODUCT_REQUEST_ORDER_INSTANCE = "productRequestOrderInstance";

	/** The Constant PARAM_SUBSCRIBER_ID. */
	private static final String PARAM_SUBSCRIBER_ID = "subscriberId";

	/** The Constant PARAM_PRODUCT_ID. */
	private static final String PARAM_PRODUCT_ID = "productId";

	/** The Constant PARAM_QUANTITY. */
	private static final String PARAM_QUANTITY = "quantity";

	/** The Constant PARAM_ORDER_TYPE. */
	private static final String PARAM_ORDER_TYPE = "orderType";

	/** The Constant PARAM_ADDITIONAL_PARAMETERS. */
	private static final String PARAM_ADDITIONAL_PARAMETERS = "additionalParameters";

	/** The Constant PARAM_PLATFORM_CODE. */
	private static final String PARAM_PLATFORM_CODE = "PlatformCode";

	/** The Constant PARAM_KEY. */
	private static final String PARAM_KEY = "key space";

	/** The Constant PARAM_VALUE. */
	private static final String PARAM_VALUE = "value space";
	
	/** The SUBSCRIBE r_1. */
	private static final String SUBSCRIBER_1 = "91234561";
	
	/** The SUBSCRIBE r_2. */
	private static final String SUBSCRIBER_2 = "91234562";
	
	/** The SUBSCRIBE r_3. */
	private static final String SUBSCRIBER_3 = "12345678";

	/** The PRODUC t_1. */
	private static final String PRODUCT_1 = "1";

	/** The PRODUC t_2. */
	private static final String PRODUCT_2 = "2";

	/** The str complex bad product id. */
	private static String _strComplexBadProductId = "";

	/** The str complex bad quantity. */
	private static String _strComplexBadQuantity = "";

	/** The str complex bad quantity. */
	private static String _strComplexOK = "";

	/** The _str simple ok. */
	private static String _strSimpleOk = "";

	/** The str comple json. */
	private static String _strCompleJson = "";
	
	

	/**
	 * Instantiates a new product service test.
	 */
	public ProductServiceTest() {
		super();
	}

	/**
	 * Before method.
	 */
	@BeforeClass
	public static void beforeMethod() {
		_strComplexBadProductId = buildRequest("BadProduct", PRODUCT_2, SUBSCRIBER_1, "BBB");
		_strComplexBadQuantity = buildRequest(PRODUCT_1, "BadQuantiy", SUBSCRIBER_2, "AAA");
		_strComplexOK = buildRequest(PRODUCT_1, PRODUCT_2, SUBSCRIBER_2, "PURCHASE");
		_strCompleJson = buildSimpleRequest(SUBSCRIBER_3);
		_strSimpleOk = buildSimpleRequest(SUBSCRIBER_1);
	}

	/**
	 * Builds the request.
	 * 
	 * @param productId
	 *            the product id
	 * @param quantity
	 *            the quantity
	 * @param subscriberId
	 *            the subscriber id
	 * @param orderType
	 *            the order type
	 * @return the string
	 */
	public static String buildRequest(final String productId, final String quantity, final String subscriberId,
			final String orderType) {

		final StringBuilder strRequest = new StringBuilder();

		strRequest.append("{\"" + PARAM_CHANNEL_ID + "\": 1,\"" + PARAM_EXTERNAL_TRANSACTION_ID + "\": \"98338782\",\""
				+ PARAM_COMMENT + "\": \"2\",\"" + PARAM_PRODUCT_REQUEST_ORDER_INSTANCE + "\": ");
		strRequest.append("[{");
		strRequest.append("\"" + PARAM_SUBSCRIBER_ID + "\" : \"" + subscriberId + "\",\"" + PARAM_PRODUCT_ID + "\" : "
				+ productId + ",\"" + PARAM_QUANTITY + "\" : 1,\"" + PARAM_ORDER_TYPE + "\" : \"" + orderType + "\",");
		strRequest.append("\"" + PARAM_ADDITIONAL_PARAMETERS + "\":[{ \"" + PARAM_KEY + "\": \"" + PARAM_PLATFORM_CODE + "\", \""
				+ PARAM_VALUE + "\": \"2\"}] } , {");
		strRequest.append("\"" + PARAM_SUBSCRIBER_ID + "\" : \"" + subscriberId + "\",\"" + PARAM_PRODUCT_ID
				+ "\" : 1,\"" + PARAM_QUANTITY + "\" : 1,\"" + PARAM_ORDER_TYPE + "\" : \"" + orderType + "\",");
		strRequest.append("\"" + PARAM_ADDITIONAL_PARAMETERS + "\":[{ \"" + PARAM_KEY + "\": \"" + PARAM_PLATFORM_CODE
				+ "\", \"" + PARAM_VALUE + "\": \"2\"}] " + "}" + "]" + "}");

		return strRequest.toString();

	}
	
	/**
	 * Builds the simple request.
	 *
	 * @param subscriber the subscriber
	 * @return the string
	 */
	public static String buildSimpleRequest(final String subscriber) {

		
		return  "{ \"" + PARAM_CHANNEL_ID + "\" : 1 , \"" + PARAM_SUBSCRIBER_ID + "\" : \""+ subscriber +"\" , \""
				+ PARAM_PRODUCT_ID + "\" : 1, \"" + PARAM_EXTERNAL_TRANSACTION_ID + "\" : \"\" , \"" + PARAM_COMMENT
				+ "\" : \"Prueba_ActivateProductRest\" , \"" + PARAM_ADDITIONAL_PARAMETERS
				+ "\" :  { \"parameter\" : [{ \"desiredPaymentMethod\" : \"DPM\" } , { \"PlatformCode\" : \"2\" } ]}}";



	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.glassfish.jersey.test.JerseyTest#configure()
	 */
	@Override
	protected Application configure() {

		enable(TestProperties.LOG_TRAFFIC);
		final ResourceConfig config = new ResourceConfig(ActivateProductRest.class, DeactivateProductRest.class,
				LoanProductRest.class, PurchaseProductRest.class, SellProductRest.class, TransferProductRest.class);
		return config;

	}

	/**
	 * Request.
	 * 
	 * @param requestEntry
	 *            the request entry
	 * @param request
	 *            the request
	 * @param mediaType
	 *            the media type
	 * @param responseCompare
	 *            the response compare
	 */
	public void request(final String requestEntry, final String request, final String mediaType,
			final int responseCompare) {

		final Entity<String> entity = Entity.entity(requestEntry, mediaType);
		final Response response = target(request).request().post(entity);
		System.out.println(response);

		assertEquals(response.getStatus(), responseCompare);
	}

	/**
	 * Test Build MetaOrderRequest.
	 */
	@Test
	public void testBuilMetaOrderRequestNull() {

		final GeneralActionProduct generalActionProduct = new GeneralActionProduct();
		generalActionProduct.createRequest(_strSimpleOk, null, EnumOrderType.ACTIVATE);
		assertNotNull(generalActionProduct);
	}

	/**
	 * Test Build MetaOrderRequest.
	 */
	@Test
	public void testBuilMetaOrderRequest() {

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

		final GeneralActionProduct generalActionProduct = new GeneralActionProduct();
		generalActionProduct.createRequest(_strSimpleOk, myHttpServletRequest, EnumOrderType.ACTIVATE);
		assertNotNull(generalActionProduct);
	}

	/**
	 * Test activate product rest with Bad Product Id.
	 */
	@Test
	public void testActivateProductRestSimpleTry() {
		this.request(_strSimpleOk, ACTIVATE_PRODUCT, MediaType.APPLICATION_JSON, RESPONSE_OK);
	}

	/**
	 * Test activate product rest with Bad Product Id.
	 */
	@Test
	public void testActivateProductRestBadProductId() {
		this.request(_strComplexBadProductId.toString(), ACTIVATE_PRODUCT, MediaType.APPLICATION_JSON, RESPONSE_OK);
	}

	/**
	 * Test activate product rest with Bad Product Id.
	 */
	@Test
	public void testActivateProductRestBadQuantity() {
		this.request(_strComplexBadQuantity, ACTIVATE_PRODUCT, MediaType.APPLICATION_JSON, RESPONSE_OK);
	}

	/**
	 * Test deactivate product rest.
	 */
	@Test
	public void testDeactivateProductRest() {
		this.request(_strComplexOK, "/deactivateproduct", MediaType.APPLICATION_JSON, RESPONSE_OK);
	}

	/**
	 * Test loan product rest.
	 */
	@Test
	public void testLoanProductRest() {
		this.request(_strComplexOK, "/loanproduct", MediaType.APPLICATION_JSON, RESPONSE_OK);
	}

	/**
	 * Test purchase product rest.
	 */
	@Test
	public void testPurchaseProductRest() {
		this.request(_strComplexOK, "/purchaseproduct", MediaType.APPLICATION_JSON, RESPONSE_OK);
	}

	/**
	 * Test sell product rest.
	 */
	@Test
	public void testSellProductRest() {
		this.request(_strComplexOK, "/sellproduct", MediaType.APPLICATION_JSON, RESPONSE_OK);
	}

	/**
	 * Test transfer product rest with bad request.
	 */
	@Test
	public void testTransferProductRest() {
		this.request(_strComplexOK, "/transferproduct", MediaType.APPLICATION_JSON, RESPONSE_OK);
	}

	/**
	 * Test rest service product rest ok.
	 */
	@Test
	public void testRestServiceProductRestOk() {

		final Response response = target("/operaciones").queryParam("from", "111111").queryParam("to", "2020")
				.queryParam("sms", "KEYPURCHASE").request().get();
		assertEquals(response.getStatus(), RESPONSE_BAD);
	}

	/**
	 * Test json class.
	 */
	@Test
	public void testJsonClass() {

		final Gson gson = new Gson();
		Json.setGson(gson);
		Json.toJson("");
		Json.getGson();

		final SimpleOrderRequest simple = new SimpleOrderRequest();
		simple.setChannelId(1);
		simple.setComment("");
		simple.setExternalTransacionId("");
		simple.setProductId(2);
		simple.setQuantity(1);
		simple.setSubscriberId("99889977");

		final AdditionalParameters additionalParameters = new AdditionalParameters();
		final Parameter par1 = new Parameter();

		par1.setKey(PARAM_KEY);
		par1.setKey(PARAM_VALUE);
		additionalParameters.getParameter().add(par1);

		final Parameter par2 = new Parameter();
		par2.setKey(PARAM_KEY);
		par2.setKey(PARAM_VALUE);
		additionalParameters.getParameter().add(par2);

		simple.setAdditionalParameters(additionalParameters);

		final Gson gsonNew = new Gson();
		final String json = gsonNew.toJson(simple);

		assertNotNull(gson);
		
		
		
		
		

	}
	
	@Test
	public void testJsonComplexClass() {

//		final Gson gson = new Gson();
//		Json.setGson(gson);
//		Json.toJson("");
//		Json.getGson();

		final MetaOrderRequest metaOrderRequest = new MetaOrderRequest();
		metaOrderRequest.setIpAddress("192.1.2.3");
		metaOrderRequest.setUserPrincipal("user");
		metaOrderRequest.setTransactionID("2222-9999");
		
		ComplexOrderRequest compleOrderRequest = new ComplexOrderRequest();
		//compleOrderRequest.setAllOrNothing(Boolean.TRUE);
		compleOrderRequest.setChannelId(1);
		compleOrderRequest.setComment("comment");
		compleOrderRequest.setExternalTransacionId("external transaction");
		
		
		OrderRequestDetail orderRequestDetail1 = new OrderRequestDetail();
		orderRequestDetail1.setOrderType(EnumOrderType.PURCHASE);
		orderRequestDetail1.setProductId(125);
		orderRequestDetail1.setQuantity(1);
		orderRequestDetail1.setSubscriberId("95002471");
		
		
		OrderRequestDetail orderRequestDetail2 = new OrderRequestDetail();
		orderRequestDetail2.setOrderType(EnumOrderType.ACTIVATE);
		orderRequestDetail2.setProductId(135);
		orderRequestDetail2.setQuantity(2);
		orderRequestDetail2.setSubscriberId("98132267");
		

		final AdditionalParameters additionalParameters = new AdditionalParameters();
		final Parameter par1 = new Parameter();

		par1.setKey(PARAM_KEY);
		par1.setValue(PARAM_VALUE);
		additionalParameters.getParameter().add(par1);

		final Parameter par2 = new Parameter();
		par2.setKey(PARAM_KEY);
		par2.setValue(PARAM_VALUE);
		additionalParameters.getParameter().add(par2);

		
		orderRequestDetail1.setAdditionalParameters(additionalParameters);

		compleOrderRequest.getOrderRequestDetail().add(orderRequestDetail1);
		compleOrderRequest.getOrderRequestDetail().add(orderRequestDetail2);
		
		
		metaOrderRequest.setComplexOrderRequest(compleOrderRequest);
		
		
		final Gson gsonNew = new Gson();
		final String json = gsonNew.toJson(compleOrderRequest);
		
		final ComplexOrderRequest complexProductRequestOrder = (ComplexOrderRequest) Json.toObject(
				ComplexOrderRequest.class, json);
		
		Boolean isValid = ValidateComplexProductJSON.validateRequest(json);

		//assertNotNull(gson);

	}

	/**
	 * Test execute general action.
	 */
	@Test
	public void testExecuteGeneralAction() {

		final GeneralActionProduct generalActionProduct = new GeneralActionProduct();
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

		generalActionProduct.executeGeneralAction(_strCompleJson, "", myHttpServletRequest, EnumOrderType.PURCHASE);
		assertNotNull(generalActionProduct);
	}

	/**
	 * Test execute general action null.
	 */
	@Test
	public void testExecuteGeneralActionNull() {

		final GeneralActionProduct generalActionProduct = new GeneralActionProduct();

		final Mockery mockery = new Mockery();
		final HttpServletRequest myHttpServletRequest = mockery.mock(HttpServletRequest.class);
		try {
			mockery.checking(new Expectations() {
				{
					oneOf(myHttpServletRequest).getUserPrincipal().getName();
					allowing(myHttpServletRequest).getUserPrincipal().getName();

					oneOf(myHttpServletRequest).getRemoteAddr();
					allowing(myHttpServletRequest).getRemoteAddr();

					oneOf(myHttpServletRequest).login(null, null);
					allowing(myHttpServletRequest).login(null, null);
				}
			});
			generalActionProduct.executeGeneralAction(_strCompleJson, "", myHttpServletRequest, EnumOrderType.PURCHASE);
		} catch (ServletException e) {
			e.printStackTrace();
		}

		assertNotNull(generalActionProduct);

	}

	/**
	 * Test execute general action null http request.
	 */
	@Test
	public void testExecuteGeneralActionNullHttpRequest() {
		final GeneralActionProduct generalActionProduct = new GeneralActionProduct();
		generalActionProduct.executeGeneralAction(_strCompleJson, "", null, EnumOrderType.PURCHASE);
		assertNotNull(generalActionProduct);
	}

}
