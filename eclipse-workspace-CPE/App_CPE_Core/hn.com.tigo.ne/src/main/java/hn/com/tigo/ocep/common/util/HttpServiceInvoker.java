package hn.com.tigo.ocep.common.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import javax.xml.soap.SOAPException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpEntity;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.protocol.HttpClientContext;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.EntityUtils;

public abstract class HttpServiceInvoker {
	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(HttpServiceInvoker.class);
	/** The building. */
	private Building building;
	/** The post. */
	private HttpPost post;
	/** The context. */
	private final HttpContext context;
	
	protected int _httpResponseCode;
	
	protected String _httpResponseDescription;
	
	protected String _resultMessage;
	
	public HttpServiceInvoker(final String url, final Building building, final Map<String, String> properties) {
		this.building = building;
		post = new HttpPost(url);
		post.setConfig(building.getRequestConfig());
		setHttpProperties(post, properties);
		this.context = HttpClientContext.create();
	}
	
	private void setHttpProperties(final HttpPost post, final Map<String, String> properties){
		for(Map.Entry<String, String> property : properties.entrySet()){
			post.addHeader(property.getKey(), property.getValue());
		}
	}
	
	/**
	 * Invoke service.
	 *
	 * @param request the request
	 * @return the t
	 * @throws SOAPException the SOAP exception
	 * @throws ClientProtocolException the client protocol exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws E 
	 */
	public void invokeService(final String request) throws IOException {

		CloseableHttpResponse httpResponse = null;

		try {
			LOGGER.info("Request: " + request);
			final HttpEntity entity = new ByteArrayEntity(request.getBytes(StandardCharsets.UTF_8));
			post.setEntity(entity);
			httpResponse = building.getHttpclient().execute(post, context);
			_resultMessage = EntityUtils.toString(httpResponse.getEntity(), StandardCharsets.ISO_8859_1);
			_httpResponseCode = httpResponse.getStatusLine().getStatusCode();
			_httpResponseDescription = httpResponse.getStatusLine().getReasonPhrase();
			
		} finally {
			if (httpResponse != null) {
				httpResponse.close();
			}
		}
	}
	
	public int getHttpResponseCode(){
		return _httpResponseCode;
	}
	
	public String getHttpDescription(){
		return _httpResponseDescription;
	}
	
	public String getResultMessage() {
		return _resultMessage;
	}
	
}
