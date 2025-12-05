/**
 * 
 */
package com.millicom.rm.sync.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import com.millicom.rm.api.dto.MCServiceDTO;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * @author aportiz@stefanini.com
 *
 */
public class MCServiceClient {

    private static RMLogger logger = RMLoggerFactory.getLogger(MaterialTypeService.class);

    public void createUpdateServices(List<MCServiceDTO> services) throws Exception {
	String user = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameterStringValue(EnumSystemParameterName.FS_PROXY_USER_NAME);
	String password = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameterStringValue(EnumSystemParameterName.FS_PROXY_PASSWORD);
	String url = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameterStringValue(EnumSystemParameterName.FS_PROXY_EXECUTEMULTIPLEOPERATIONS_URL);

	String request = createEnvelope();
	request = request.replaceAll("#header", createSecurityUsernameToken(user, password));
	request = request.replaceAll("#body", createPayload("UpdateOrCreate", false, true, services));

	logger.debug("New work order process, mc services request " + request);
	logger.debug("New work order process, consuming execute multiple operations ws " + url);
	HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
	connection.setRequestMethod("POST");
	connection.setDoOutput(true);
	connection.connect();
	OutputStream out = connection.getOutputStream();
	out.write(request.getBytes());
	out.close();

	BufferedReader br = new BufferedReader(new InputStreamReader(connection.getInputStream()));
	StringBuilder sb = new StringBuilder();
	String line = null;
	while ((line = br.readLine()) != null) {
	    sb.append(line);
	}
	logger.debug("New work order process, execute multiple operations response " + sb.toString());
    }

    private String createEnvelope() {
	return "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\"><soapenv:Header>#header</soapenv:Header><soapenv:Body>#body</soapenv:Body></soapenv:Envelope>";
    }

    private String createSecurityUsernameToken(String user, String password) {
	return "<wsse:Security 	 xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\"><wsse:UsernameToken wsu:Id=\"UsernameToken-5C8BF14418FEF1712B141331437731258\"><wsse:Username>"
		+ user
		+ "</wsse:Username><wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\">"
		+ password + "</wsse:Password></wsse:UsernameToken></wsse:Security>";
    }

    private String createPayload(String action, boolean oneTransaction, boolean continueOnError,
	    List<MCServiceDTO> services) {
	StringBuilder sb = new StringBuilder(
		"<clic:ExecuteMultipleOperations xmlns:clic=\"http://www.clicksoftware.com\"><clic:Operations>");
	for (MCServiceDTO service : services) {
	    sb.append("<clic:Operation><clic:Action>" + action
		    + "</clic:Action><clic:Object><clic:MCServices><clic:ExternalRefID>" + service.getExternalRefId()
		    + "</clic:ExternalRefID><clic:ServiceName>" + service.getServiceName()
		    + "</clic:ServiceName></clic:MCServices></clic:Object></clic:Operation>");
	}
	sb.append("</clic:Operations><clic:OneTransaction>" + oneTransaction
		+ "</clic:OneTransaction><clic:ContinueOnError>" + continueOnError
		+ "</clic:ContinueOnError></clic:ExecuteMultipleOperations>");

	return sb.toString();
    }

    public static void main(String args[]) {

	List<MCServiceDTO> services = new ArrayList<MCServiceDTO>();
	services.add(new MCServiceDTO("Test01", "Test01"));
	try {
	    new MCServiceClient().createUpdateServices(services);
	} catch (Exception e) {
	    System.out.println(e);
	}

    }
}
