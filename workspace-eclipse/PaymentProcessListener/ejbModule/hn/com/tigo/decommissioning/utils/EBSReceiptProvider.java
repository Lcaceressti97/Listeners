package hn.com.tigo.decommissioning.utils;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

import javax.xml.ws.BindingProvider;

import com.tigo.tigoebs.ebsreceipt.ebsreceipt.EBSReceipt;
import com.tigo.tigoebs.ebsreceipt.ebsreceipt.ExecutePtt;
import com.tigo.tigoebs.ebsreceipt.ebsreceipt.FaultMessage;

/**
 * 
 * @author Laurent G. Caceres
 * @version 1.0.0
 *
 */
public class EBSReceiptProvider {

	private String endPoint;
	private final URL url;
	EBSReceipt webService = null;
	ExecutePtt webServicePort = null;

	/**
	 * 
	 * @param endPoint
	 * @throws MalformedURLException
	 */
	public EBSReceiptProvider(String endPoint) throws MalformedURLException {
		this.endPoint = endPoint;
		this.url = new URL(endPoint + "?wsdl");
		webService = new EBSReceipt(this.url);
		webServicePort = webService.getExecutePt();
		Map<String, Object> ctx = ((BindingProvider) webServicePort).getRequestContext();
		ctx.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endPoint);
	}

	public com.tigo.xsd.ebsreceipt.CreateReceiptResponse createReceipt(
			com.tigo.xsd.ebsreceipt.CreateReceiptRequest requestMessage) throws FaultMessage {
		return webServicePort.createReceipt(requestMessage);
	}

	/**
	 * @return the url
	 */
	public URL getUrl() {
		return url;
	}

	/**
	 * @return the endPoint
	 */
	public String getEndPoint() {
		return endPoint;
	}

	/**
	 * @param endPoint the endPoint to set
	 */
	public void setEndPoint(String endPoint) {
		this.endPoint = endPoint;
	}
}
