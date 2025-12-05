package hn.com.tigo.josm.cbs.driver.common;

/**
 * PrimaryFlag.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 01:49:26 PM 2018
 */
public final class PrimaryFlag {

	/**
	 * PrimaryFlag.
	 *
	 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
	 * @version
	 * @see
	 * @since 25/04/2018 01:49:26 PM 2018
	 */
	public enum SubIdentity {

		/** Attribute that determine PRIMARY_IDENTIFIER. */
		PRIMARY_IDENTIFIER("1"),
		/** Attribute that determine NON_PRIMARY_IDENTIFIER. */
		NON_PRIMARY_IDENTIFIER("2");

		/** Attribute that determine value. */
		private final String value;

		/**
		 * Instantiates a new sub identity.
		 *
		 * @param value
		 *            the value
		 */
		private SubIdentity(final String value) {
			this.value = value;
		}

		/**
		 * Gets the value.
		 *
		 * @return the value
		 */
		public String getValue() {
			return value;
		}
	}

	/**
	 * PrimaryFlag.
	 *
	 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
	 * @version
	 * @see
	 * @since 25/04/2018 01:49:26 PM 2018
	 */
	public enum ProductInst {

		/** Attribute that determine MAIN_PRODUCT. */
		MAIN_PRODUCT("M"),
		/** Attribute that determine APPENDANT_PRODUCT. */
		APPENDANT_PRODUCT("A");

		/** Attribute that determine value. */
		private final String value;

		/**
		 * Instantiates a new product inst.
		 *
		 * @param value
		 *            the value
		 */
		private ProductInst(final String value) {
			this.value = value;
		}

		/**
		 * Gets the value.
		 *
		 * @return the value
		 */
		public String getValue() {
			return value;
		}
	}

	/**
	 * Instantiates a new primary flag.
	 */
	private PrimaryFlag() {
	}

}
