package hn.com.tigo.ebs.utils;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

import javax.xml.ws.BindingProvider;

import hn.com.tigo.ebs.service.uvcservices.ModifyVoucherActbyRangeRequestMsg;
import hn.com.tigo.ebs.service.uvcservices.ModifyVoucherActbyRangeResultMsg;
import hn.com.tigo.ebs.service.uvcservices.UvcServices;
import hn.com.tigo.ebs.service.uvcservices.UvcServicsBindingQSService;

/**
 * 
 * @author Laurent G. Caceres
 * @since 13/12/2024
 * @version 1.0.0
 *
 */
public class CbsServiceProvider {

	private String endPoint;
	private final URL url;
	UvcServicsBindingQSService webService = null;
	UvcServices webServicePort = null;

	/**
	 * 
	 * @param endPoint
	 * @throws MalformedURLException
	 */
	public CbsServiceProvider(String endPoint) throws MalformedURLException {
		this.endPoint = endPoint;
		this.url = new URL(endPoint + "?wsdl");
		webService = new UvcServicsBindingQSService(this.url);
		webServicePort = webService.getUvcServicsBindingQSPort();
		Map<String, Object> ctx = ((BindingProvider) webServicePort).getRequestContext();
		ctx.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endPoint);
	}

	public ModifyVoucherActbyRangeResultMsg modifyVoucherActbyRange(
			ModifyVoucherActbyRangeRequestMsg modifyVoucherActbyRangeRequestMsg) {
		return webServicePort.modifyVoucherActbyRange(modifyVoucherActbyRangeRequestMsg);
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
