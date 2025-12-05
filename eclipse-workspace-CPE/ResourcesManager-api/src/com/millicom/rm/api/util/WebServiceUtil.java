/**
 * 
 */
package com.millicom.rm.api.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.ws.BindingProvider;
import javax.xml.ws.handler.MessageContext;

import weblogic.wsee.security.unt.ClientUNTCredentialProvider;
import weblogic.xml.crypto.wss.provider.CredentialProvider;

/**
 * @author aportiz@stefanini.com
 *
 */
public class WebServiceUtil {

    public static void setSecurityHeader(BindingProvider bp, String user, String password) {

	Map<String, List<String>> map = new HashMap<String, List<String>>();
	map.put(BindingProvider.USERNAME_PROPERTY, Collections.singletonList(user));
	map.put(BindingProvider.PASSWORD_PROPERTY, Collections.singletonList(password));

	bp.getRequestContext().put(MessageContext.HTTP_REQUEST_HEADERS, map);

    }

    public static void setSecurityHeaderWeblogic(BindingProvider bp, String user, String password) {
	List<CredentialProvider> credentials = new ArrayList<CredentialProvider>();
	CredentialProvider credential = new ClientUNTCredentialProvider(user.getBytes(), password.getBytes());
	credentials.add(credential);
	bp.getRequestContext().put("weblogic.wsee.security.wss.CredentialProviderList", credentials);

    }

}
