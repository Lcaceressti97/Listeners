/**
 * 
 */
package hn.com.tigo.invoice.er.utils;

import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import javax.xml.soap.SOAPException;
import javax.xml.ws.BindingProvider;

import com.tigo.electronicbilling.service.exchangerate.v1.BasicExchangeRatePort;
import com.tigo.electronicbilling.service.exchangerate.v1.BasicExchangeRateService;
import com.tigo.electronicbilling.service.exchangerate.v1.MessageFaultMsg;
import com.tigo.electronicbilling.service.exchangerate.v1.schema.ExchangeResponseType;
import com.tigo.electronicbilling.service.exchangerate.v1.schema.ExchangeTypeG;




/**
 * 
 * @author Leonardo Vijil
 * @version 1.0.0
 *
 */
public class ExchangeRateServiceProvider extends AbstractDriver<ExchangeTypeG> {
	

	
	private HttpVoucher http;
	
	protected HashMap<String, String> parametros;
	
	/**
	 * 
	 * @param endPoint
	 * @throws MalformedURLException
	 * @throws SOAPException 
	 */
	public ExchangeRateServiceProvider(String endPoint, final HashMap<String, String> parametros) throws SOAPException{
		super();
		this.parametros = parametros;
		final Map<String, String> httpProperties = new HashMap<String, String>();
		httpProperties.put("Content-Type", "text/xml; charset=utf-8");
		httpProperties.put("Connection", "Keep-Alive");
		http = new HttpVoucher(endPoint+"?wsdl", httpProperties);
		this.setHttpVoucher(http);
	}
	
	
	public ExchangeResponseType callService(final ExchangeTypeG request) throws Exception {
		String requestStr = this.getRequest(request, ExchangeTypeG.class, "getExchange",parametros.get("USER_EXCHANGE_RATE"),parametros.get("PASS_EXCHANGE_RATE"));
		//requestStr = requestStr.replace("http://schemas.xmlsoap.org/soap/envelope/", "http://www.w3.org/2003/05/soap-envelope");
		String response = http.invoke(requestStr, StandardCharsets.UTF_8, null);
		if("-1".equals(response)) {
			throw new Exception("Error call service exchange rate");
		}
		response = response.replace("http://www.w3.org/2003/05/soap-envelope", "http://schemas.xmlsoap.org/soap/envelope/");
		return this.getResult(response, ExchangeResponseType.class);
	}

	
}
