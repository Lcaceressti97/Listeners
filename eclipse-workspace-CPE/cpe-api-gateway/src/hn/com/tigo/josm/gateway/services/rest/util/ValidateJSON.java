/**
 * ValidateJSON.java
 * Gateway-web
 * Copyright (C) Tigo Honduras
 */
package hn.com.tigo.josm.gateway.services.rest.util;

import java.util.regex.Pattern;

/**
 * ValidateJSON. his class is a helper for validate the syntax of a simple order
 * rest request.Use regex to validate the request structure.
 * 
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version
 * @see
 * @since 20/10/2014 04:17:00 PM 2014
 */
public final class ValidateJSON {

	/** Attribute that determine regex. */
	private static Pattern _pattern;

	/**
	 * Instantiates a new validate json.
	 */
	private ValidateJSON() {

	}

	static {
		final StringBuilder regex = new StringBuilder();
		regex.append("\\{\\s*");
		regex.append("\"channelId\"\\s*:\\s*\\d{1}");
		regex.append("\\s*,\\s*");
		regex.append("\"subscriberId\"\\s*:\\s*\"9[0-9]{7}\"");
		regex.append("\\s*,\\s*");
		regex.append("\"productId\"\\s*:\\s*\\d{1,11}");
		regex.append("(");
		regex.append("\\s*,\\s*");
		regex.append("\"externalTransacionId\"\\s*:\\s*\"\\w*\"");
		regex.append(")?");
		regex.append("(");
		regex.append("\\s*,\\s*");
		regex.append("\"comment\"\\s*:\\s*\"\\w*\"");
		regex.append(")?");

		regex.append("(");
		regex.append("\\s*,\\s*");
		regex.append("\"additionalParameters\"\\s*:\\s*");
		regex.append("\\[\\s*");
		regex.append("(");

		regex.append("(");
		regex.append("\\{\\s*");
		regex.append("\"key\"\\s*:\\s*\"\\w*\"\\s*");
		regex.append("\\s*,\\s*");
		regex.append("\"value\"\\s*:\\s*\"\\w*\"\\s*");
		regex.append("\\}\\s*");
		regex.append(")?");

		regex.append("|");

		regex.append("(");
		regex.append("\\{\\s*");
		regex.append("\"key\"\\s*:\\s*\"\\w*\"\\s*");
		regex.append("\\s*,\\s*");
		regex.append("\"value\"\\s*:\\s*\"\\w*\"\\s*");
		regex.append("\\}\\s*");

		regex.append("(");
		regex.append("\\s*,\\s*");
		regex.append("\\{\\s*");
		regex.append("\"key\"\\s*:\\s*\"\\w*\"\\s*");
		regex.append("\\s*,\\s*");
		regex.append("\"value\"\\s*:\\s*\"\\w*\"\\s*");
		regex.append("\\}\\s*");
		regex.append(")*");
		regex.append(")");

		regex.append(")");

		regex.append("\\]\\s*");
		regex.append(")?");
		regex.append("\\s*}");
		_pattern = Pattern.compile(regex.toString());
	}

	/**
	 * Validate a complex request using a rest format. The rest request must be
	 * on json format and have to use a format like this one: request structure.
	 * { "channelId": <integer>, "subscriberId": <string>, "productId":
	 * <integer>, "externalTransacionId": <string>, "comment": <string>,
	 * "additionalParameters": [ { "key": <string>, "value": <string> }, {
	 * "key": <string>, "value": <string> } ] }
	 * 
	 * 
	 * @param json
	 *            the json
	 * @return true, if successful
	 */
	public static boolean validateRequest(final String json) {
		return _pattern.matcher(json).matches();
	}

}
