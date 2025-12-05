package hn.com.tigo.josm.orchestrator.adapter.ms.test;

import java.util.UUID;

/**
 * AdapterTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 12/06/2018 10:20:50 AM 2018
 */
public final class AdapterTest {

	/** Attribute that determine a Constant of SUBSCRIBER. */
	public static final String SUBSCRIBER = "1";

	/** Attribute that determine a Constant of NEW_SUBSCRIBER. */
	public static final String NEW_SUBSCRIBER = "2";

	/** Attribute that determine a Constant of STATE. */
	public static final String STATE = "0";

	/** Attribute that determine a Constant of SUBSCRIBER_TYPE. */
	public static final String SUBSCRIBER_TYPE = "Amsys";

	/** Attribute that determine a Constant of TRANSACTION_ID. */
	public static final String TRANSACTION_ID = UUID.randomUUID().toString();

	/** Attribute that determine a Constant of ATTRIBUTE. */
	public static final String ATTRIBUTE = "A";

	/** Attribute that determine a Constant of VALUE. */
	public static final String VALUE = "A";

	/** Attribute that determine a Constant of COMMENTS. */
	public static final String COMMENTS = "Test";

	/** Attribute that determine a Constant of PROFILE_TYPE. */
	public static final String PROFILE_TYPE = "A";

	/** Attribute that determine a Constant of PROFILE. */
	public static final String PROFILE = "A";

	/** Attribute that determine a Constant of ADAPTER_TEST. */
	public static final AdapterTest ADAPTER_TEST = new AdapterTest();

	/**
	 * Instantiates a new adapter test.
	 */
	private AdapterTest() {
	}

}
