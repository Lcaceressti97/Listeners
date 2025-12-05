package hn.com.tigo.ne.common.http;

import java.io.UnsupportedEncodingException;
import java.util.Map;

import org.apache.http.client.methods.HttpGet;

/**
 * GetMethod.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @param <T>
 *            the generic type
 * @see
 * @since 22/03/2018 09:57:15 AM 2018
 */
public abstract class GetMethod<T> extends ServiceInvoker<T> {

	/**
	 * Instantiates a new gets the method.
	 *
	 * @param url
	 *            the url
	 * @param buildable
	 *            the buildable
	 * @param properties
	 *            the properties
	 */
	public GetMethod(String url, Buildable buildable, Map<String, String> properties) {

		super(url, buildable);

		httpRequestBase = new HttpGet(url);
		httpRequestBase.setConfig(buildable.getRequestConfig());

		for (Map.Entry<String, String> property : properties.entrySet()) {
			httpRequestBase.addHeader(property.getKey(), property.getValue());
		}
	}

	/**
	 * Instantiates a new gets the method.
	 *
	 * @param url
	 *            the url
	 * @param buildable
	 *            the buildable
	 */
	public GetMethod(String url, Buildable buildable) {
		super(url, buildable);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.http.ServiceInvoker#loadMethod(java.lang.String,
	 * java.lang.String)
	 */
	@Override
	protected void loadEntity(final String request, final String charset) throws UnsupportedEncodingException {
		return;
	}
	
}
