/**
 * Json.java
 * Gateway
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.gateway.services.rest.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * Json. Is a helper class used to stores json objects , offer methods useful
 * for create Json Objects and for create object from json strings.
 * 
 * @author Harold Castillo <mailto:hjobando@stefanini.com />
 * @version 1.0
 * @since 13/10/2014 10:32:53 2014
 */
public final class Json {

	/** This attribute store a Gson object. */
	private static Gson gson;

	/**
	 * Instantiates a new json object.
	 */
	private Json() {

	}

	/**
	 * Convert an object to a json string. This method converts a string into a
	 * json object
	 * 
	 * @param object
	 *            Value of the object to be converted
	 * @return Json string of the object
	 */
	public static String toJson(final Object object) {

		gson = new GsonBuilder().create();
		return gson.toJson(object);
	}

	/**
	 * This method converts a json string to an object.
	 * 
	 * @param <T>
	 *            Type of the object to be expected
	 * @param clss
	 *            Class of type T
	 * @param string
	 *            String to be analized
	 * @return Object generated
	 */
	public static <T> Object toObject(final Class<T> clss, final String string) {

		gson = new GsonBuilder().create();
		return gson.fromJson(string, clss);
	}

	/**
	 * Gets JSON string.
	 * 
	 * @return the gson
	 */
	public static Gson getGson() {
		return gson;
	}

	/**
	 * Sets JSON string.
	 * 
	 * @param gson
	 *            the gson to set
	 */
	public static void setGson(final Gson gson) {
		Json.gson = gson;
	}

}
