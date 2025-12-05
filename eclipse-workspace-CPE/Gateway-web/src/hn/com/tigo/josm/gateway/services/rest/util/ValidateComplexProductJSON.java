/**
 * ValidateComplexProductJSON.java
 * Gateway-web
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest.util;

import java.util.regex.Pattern;

/**
 * ValidateComplexProductJSON. This class is a helper for validate the syntax of
 * a complex order rest request.Use regex to validate the request structure.
 * 
 * @author Juan Pablo Gomez <mailto:jgomezg@stefaninicolombia.com />
 * @version
 * @since 13/11/2014 06:31:21 PM 2014
 */
public final class ValidateComplexProductJSON {

	/** Attribute that stores the pattern. */
	private static Pattern _pattern;

	/**
	 * Instantiates a new validate complex product json.
	 */
	private ValidateComplexProductJSON() {

	}

	static {

		StringBuilder regComplexOrder;
		regComplexOrder = new StringBuilder();
		regComplexOrder.append("\\{\\s*");
		regComplexOrder.append("\"channelId\"\\s*:\\s*\\d{1}");
		regComplexOrder.append("(");
		regComplexOrder.append("\\s*,\\s*");
		regComplexOrder.append("\"externalTransacionId\"\\s*:\\s*\".*\"");
		regComplexOrder.append(")?");
		regComplexOrder.append("(");
		regComplexOrder.append("\\s*,\\s*");
		regComplexOrder.append("\"comment\"\\s*:\\s*\".*\"");
		regComplexOrder.append(")?");
		regComplexOrder.append("(");
		regComplexOrder.append("\\s*,\\s*");
		regComplexOrder.append("\"allOrNothing\"\\s*:\\s*(true|false)");
		regComplexOrder.append(")?");
		regComplexOrder.append("%s");
		regComplexOrder.append("\\s*}");

		final StringBuilder regProReqOrder = new StringBuilder();
		regProReqOrder.append("(");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"orderRequestDetail\"\\s*:\\s*");
		regProReqOrder.append("\\[\\s*");
		regProReqOrder.append("(");
		regProReqOrder.append("(");
		regProReqOrder.append("\\{\\s*");
		regProReqOrder.append("\"subscriberId\"\\s*:\\s*\"%s\"\\s*");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"productId\"\\s*:\\s*\\d{1,11}");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"quantity\"\\s*:\\s*\\d{1,11}");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"orderType\"\\s*:\\s*\"%s\"\\s*");
		regProReqOrder.append("%s");
		regProReqOrder.append("\\}\\s*");
		regProReqOrder.append(")?");
		regProReqOrder.append("|");
		regProReqOrder.append("(");
		regProReqOrder.append("\\{\\s*");
		regProReqOrder.append("\"subscriberId\"\\s*:\\s*\"%s\"\\s*");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"productId\"\\s*:\\s*\\d{1,11}");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"quantity\"\\s*:\\s*\\d{1,11}");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"orderType\"\\s*:\\s*\"%s\"\\s*");
		regProReqOrder.append("%s");
		regProReqOrder.append("\\}\\s*");
		regProReqOrder.append("(");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\\{\\s*");
		regProReqOrder.append("\"subscriberId\"\\s*:\\s*\"%s\"\\s*");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"productId\"\\s*:\\s*\\d{1,11}");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"quantity\"\\s*:\\s*\\d{1,11}");
		regProReqOrder.append("\\s*,\\s*");
		regProReqOrder.append("\"orderType\"\\s*:\\s*\"%s\"\\s*");
		regProReqOrder.append("%s");
		regProReqOrder.append("\\}\\s*");
		regProReqOrder.append(")*");
		regProReqOrder.append(")");
		regProReqOrder.append(")");
		regProReqOrder.append("\\]\\s*");
		regProReqOrder.append(")?");

		final StringBuilder regAddParam = new StringBuilder();
		regAddParam.append("(");
		regAddParam.append("\\s*,\\s*");
		regAddParam.append("\"additionalParameters\"\\s*:\\s*");
		regAddParam.append("\\{\\s*");
		regAddParam.append("\"parameter\"\\s*:\\s*\\[\\s*");
		regAddParam.append("(");
		
		regAddParam.append("(");
		
		regAddParam.append("\\{\\s*");
		regAddParam.append("\"key\"\\s*:\\s*\".*\"\\s*");
		regAddParam.append("\\s*,\\s*");
		regAddParam.append("\"value\"\\s*:\\s*\".*\"\\s*");
		regAddParam.append("\\}\\s*");
		
		regAddParam.append(")?");
		
		regAddParam.append("|");
		
		regAddParam.append("(");
		
		regAddParam.append("\\{\\s*");
		regAddParam.append("\"key\"\\s*:\\s*\".*\"\\s*");
		regAddParam.append("\\s*,\\s*");
		regAddParam.append("\"value\"\\s*:\\s*\".*\"\\s*");
		regAddParam.append("\\}\\s*");
		
		regAddParam.append("(");
		
		regAddParam.append("\\s*,\\s*");
		
		regAddParam.append("\\{\\s*");
		regAddParam.append("\"key\"\\s*:\\s*\".*\"\\s*");
		regAddParam.append("\\s*,\\s*");
		regAddParam.append("\"value\"\\s*:\\s*\".*\"\\s*");
		regAddParam.append("\\}\\s*");
		
		regAddParam.append(")*");
		regAddParam.append(")");
		regAddParam.append(")");
		regAddParam.append("\\s*");
		regAddParam.append("\\]\\s*\\}\\s*");
		regAddParam.append(")?");

		final String regEnumOrderType = "(ACTIVATE|DEACTIVATE|LOAN|PURCHASE|SELL|TRANSFER)";
		final String regSubscriberType = "9[0-9]{7}";

		final String regProReqOrderFormated = String.format(regProReqOrder.toString(), regSubscriberType,
				regEnumOrderType, regAddParam.toString(), regSubscriberType, regEnumOrderType,
				regAddParam.toString(), regSubscriberType, regEnumOrderType, regAddParam.toString());
		final String regex = String.format(regComplexOrder.toString(), regProReqOrderFormated);
		_pattern = Pattern.compile(regex);
	}

	/**
	 * Validate a complex request using a rest format. The rest request must be
	 * on json format and have to use a format like this one: <code>
				{
				 "channelId": <integer>,"externalTransacionId": <string>,"comment": <string>,"productRequestOrderInstance": 
				 [
				  {
				   "subscriberId" : <string>,"productId" : <integer>,"quantity" : <integer>,"orderType" : <string>,
				   "additionalParameters":[{ "key": <string>, "value": <string>}] 
				  }
				  ,
				  {
				   "subscriberId" : <string>,"productId" : <integer>,,"quantity" : <integer>,,"orderType" : <string>,
				   "additionalParameters":[{ <string> "PlatformCode", "value": <string>}] 
				  }
				 ]
				}
		</code>
	 * 
	 * @param json
	 *            the json value
	 * @return a boolean flag from validation
	 */
	public static boolean validateRequest(final String json) {
		return _pattern.matcher(json).matches();
	}

}
