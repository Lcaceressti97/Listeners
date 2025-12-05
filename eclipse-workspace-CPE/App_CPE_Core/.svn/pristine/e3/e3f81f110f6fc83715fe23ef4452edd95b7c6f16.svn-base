package hn.com.tigo.ocep.common.util;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class HttpUrlConnection {
	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(HttpUrlConnection.class);
	
	/** Attribute that determine httpURLConnection. */
	private HttpURLConnection httpURLConnection;
	
	/** Attribute that determine properties. */
	private Properties properties;
	
	/** The _url. */
	private URL _url; 

	/** The _connect time out. */
	private int _connectTimeOut;
	
	/** The _read time out. */
	private int _readTimeOut;
	
	/** Attribute that determine _contentType. */
	private String _contentType;
	
	public HttpUrlConnection(){
		properties = new Properties();
	}
	
	/**
	 * Instantiates a new http url connection.
	 *
	 * @param urlStr the url str
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	public HttpUrlConnection(final String urlStr) throws IOException {
		_url = new URL(urlStr);
		properties = new Properties();
	}
	
	/**
	 * Send post.
	 *
	 * @param request the request
	 * @return the string
	 * @throws Exception 
	 * @throws AdapterException 
	 */
	public String sendPost(final String request, final boolean isOutput) throws Exception {

		StringBuffer response = new StringBuffer();
		BufferedReader bufferedReader = null;

		try{
			byte[] postDataBytes = request.toString().getBytes("UTF-8");
			httpURLConnection = (HttpURLConnection) _url.openConnection();
			httpURLConnection.setRequestMethod("POST");
			httpURLConnection.setDoOutput(true);
			
			httpURLConnection.setConnectTimeout(_connectTimeOut);
			httpURLConnection.setReadTimeout(_readTimeOut);
			
			final String contentType = _contentType != null ? _contentType : "text/xml; charset=utf-8"; 
			
			httpURLConnection.setRequestProperty("Content-Type", contentType);
			httpURLConnection.setRequestProperty("Connection", "close");
			httpURLConnection.setRequestProperty("SOAPAction", "");
			
			httpURLConnection.getOutputStream().write(postDataBytes);
			
			final int responseCode = httpURLConnection.getResponseCode();
			
			if(responseCode != HttpURLConnection.HTTP_OK) {
				throw new Exception(httpURLConnection.getResponseMessage());
			}
			
			if(isOutput){
				final InputStream inputStream = httpURLConnection.getInputStream();
				bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
				String inputLine;
				while ((inputLine = bufferedReader.readLine()) != null) {
					response.append(inputLine);
				}
			}

		} catch(NumberFormatException e) {
			LOGGER.error(e.getMessage(), e);
			LOGGER.error("URL: " + _url);
			throw new Exception(e.getMessage());
		} finally{
			if(bufferedReader != null){
				bufferedReader.close();
			}
			httpURLConnection.disconnect();
		}
		
		return response.toString();
	}
	
	/**
	 * Send get.
	 *
	 * @return the string
	 * @throws IOException 
	 */
	public String sendGet() throws IOException {

		StringBuffer response = new StringBuffer();
		BufferedReader bufferedReader = null;

		try {
			httpURLConnection.setRequestMethod("GET");
			bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
			String inputLine;
			while ((inputLine = bufferedReader.readLine()) != null) {
				response.append(inputLine);
			}
		} catch (IOException e) {
			throw e;
		} finally {
			if(bufferedReader != null){
				bufferedReader.close();
			}
			httpURLConnection.disconnect();
		}
		
		return response.toString();
	}
	
	/**
	 * Disconnect.
	 */
	public void disconnect(){
		if(httpURLConnection != null){
			httpURLConnection.disconnect();
		}
	}
	
	/**
	 * Sets the connect time out.
	 *
	 * @param connectTimeOut the new connect time out
	 */
	public void setConnectTimeOut(final int connectTimeOut) {
		this._connectTimeOut = connectTimeOut;
	}

	/**
	 * Sets the read time out.
	 *
	 * @param readTimeOut the new read time out
	 */
	public void setReadTimeOut(final int readTimeOut) {
		this._readTimeOut = readTimeOut;
	}

	/**
	 * Put request properties.
	 *
	 * @param key the key
	 * @param value the value
	 */
	public void putRequestProperties(final String key, final String value) {
		httpURLConnection.setRequestProperty(key, value);
	}

	/**
	 * Gets the properties.
	 *
	 * @return the properties
	 */
	public Properties getProperties() {
		return properties;
	}

	/**
	 * Sets the properties.
	 *
	 * @param properties the new properties
	 */
	public void setProperties(Properties properties) {
		this.properties = properties;
	}
	
	/**
	 * Sets the url.
	 *
	 * @param url the new url
	 * @throws MalformedURLException the malformed url exception
	 */
	public void setURL(final String url) throws MalformedURLException{
		_url = new URL(url);
	}

	/**
	 * Gets the content type.
	 *
	 * @return the content type
	 */
	public String getContentType() {
		return _contentType;
	}

	/**
	 * Sets the content type.
	 *
	 * @param contentType the new content type
	 */
	public void setContentType(String contentType) {
		this._contentType = contentType;
	}

	
}
