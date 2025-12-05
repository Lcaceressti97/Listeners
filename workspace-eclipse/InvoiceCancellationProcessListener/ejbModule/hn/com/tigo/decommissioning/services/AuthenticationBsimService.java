package hn.com.tigo.decommissioning.services;

import hn.com.tigo.decommissioning.manager.InvoiceCancellationProcessManager;
import hn.com.tigo.decommissioning.response.AuthenticationBsimResponse;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJB;
import hn.com.tigo.josm.persistence.core.ServiceSessionEJBLocal;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import javax.ws.rs.BadRequestException;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;


public class AuthenticationBsimService {

	public AuthenticationBsimResponse getAccessToken() throws PersistenceException {
		InvoiceCancellationProcessManager manager = null;

		ServiceSessionEJBLocal<InvoiceCancellationProcessManager> serviceSession = ServiceSessionEJB.getInstance();
		manager = (InvoiceCancellationProcessManager) serviceSession
				.getSessionDataSource(InvoiceCancellationProcessManager.class, "asdcmmssi");
		final HashMap<String, String> params = manager.listAllParamByIdApplication(30410);

		// Extraer los parámetros necesarios
		String endpoint = params.get("ENDPOINT");
		String grantType = params.get("GRANT_TYPE");
		String clientId = params.get("CLIENT_ID");
		String clientSecret = params.get("CLIENT_SECRET");
		String username = params.get("USERNAME");
		String password = params.get("PASSWORD");

		System.out.println("PARAMETERS URL AUTENTICATION: " + endpoint);
		// Crear el cliente REST
		Client client = ClientBuilder.newClient();
		String authUrl = endpoint;

		// Crear el cuerpo de la solicitud
		String formData = "grant_type=" + grantType + "&client_id=" + clientId + "&client_secret=" + clientSecret
				+ "&username=" + username + "&password=" + password;

		// Realizar la solicitud POST
		Response response = client.target(authUrl).request(MediaType.APPLICATION_FORM_URLENCODED)
				.post(Entity.entity(formData, MediaType.APPLICATION_FORM_URLENCODED));

		
		if (response.getStatus() == Response.Status.OK.getStatusCode()) {
			try {
				// Convertir la respuesta a un objeto AuthenticationBsimResponse
				AuthenticationBsimResponse authResponse = response.readEntity(AuthenticationBsimResponse.class);
				return authResponse;
			} catch (Exception e) {
				throw new BadRequestException("Error getting authentication response", e);
			}
		} else {
			throw new BadRequestException("Error getting authentication token");
		}
	}
}