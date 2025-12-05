package hn.com.tigo.josm.service.consumer.ejb;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.xml.ws.BindingProvider;

import org.apache.log4j.Logger;

import com.tigo.commons.basicrequest.v1.schema.BasicRequestType;
import com.tigo.enterprise.businessentity.client.basic.v1.schema.ClientType;
import com.tigo.enterprise.businessentity.client.collection.schema.Clients;
import com.tigo.resource.tol.getroleuserrequest.v1.schema.GetRoleUserRequestType;
import com.tigo.resource.tol.getroleuserresponse.v1.schema.GetRoleUserResponseType;
import com.tigo.resource.tol.getroleuserresponse.v1.schema.RoleType;
import com.tigo.resource.tol.getroleuserservice.v1.GeneralResponseMsg;
import com.tigo.resource.tol.getroleuserservice.v1.GetRoleUserPort;
import com.tigo.resource.tol.getroleuserservice.v1.GetRoleUserSOAPQSService;

import hn.com.tigo.josm.component.interfaces.ValidationException;
import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;
import hn.com.tigo.josm.service.consumer.ejb.cache.FactoryCache;
import hn.com.tigo.josm.service.consumer.ejb.constants.ServiceConsumerConstants;

/**
 * The class RolEjb contains the <Usage of this class> for
 * JOSM-ServiceConsumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 19, 2017
 */
@Stateless(name = "RolEjb", mappedName = "ejb/RolEjb")
@LocalBean
public class RolEjb extends AbstractConsumerEjb<GetRoleUserPort> {

	/** Attribute that determines the Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;
	/**
	 * Attribute that determines the logger to use.
	 */
	private static final Logger LOGGER = Logger.getLogger(RolEjb.class);

	/**
	 * Instantiates a new rol ejb.
	 */
	public RolEjb() {
	}

	/**
	 * Gets the roll user.
	 *
	 * @param user
	 *            the user
	 * @return the roll user
	 * @throws ValidationException
	 *             the validation exception
	 * @throws CacheException
	 *             the cache exception
	 */
	public List<String> getRollUser(final String user) throws CacheException {

		List<String> response = null;
		try {			
			
			final GetRoleUserRequestType roleUserRequest = getRequest(user);
			final GetRoleUserPort getRolePort = getPort();
			final GetRoleUserResponseType roleUserReponse = getRolePort.getRoleUser(roleUserRequest);
			response = getRolelist(roleUserReponse);
		} catch (GeneralResponseMsg e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		return response;
	}
	
	private GetRoleUserRequestType getRequest(final String user) {
		final GetRoleUserRequestType roleRequest = new GetRoleUserRequestType();
		final Clients client = new Clients();
		final ClientType clientType = new ClientType();
		clientType.setID(user);
		clientType.setIdType(ServiceConsumerConstants.CLIENT_ID_TYPE);
		client.getClient().add(clientType);
		
		BasicRequestType basicRequest =  new  BasicRequestType(); 
		roleRequest.setBasicRequest(basicRequest);
		roleRequest.setClients(client);
		return roleRequest;
	}
	
	private List<String> getRolelist(final GetRoleUserResponseType response) {
		List<String> listRoles = null;
		if (response != null && (ServiceConsumerConstants.GENERAL_RESPONSE_STATUS.equals(response.getGeneralResponse().getStatus().getValue()))) {
			if (response.getRolesList().getRoles().size() > 0) {
				listRoles = new ArrayList<String>();
				for (RoleType roll : response.getRolesList().getRoles()) {
					listRoles.add(roll.getRole());
				}
			}
		}
		return listRoles;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.service.consumer.ejb.AbstractConsumerEjb#getPort()
	 */
	@Override
	public GetRoleUserPort getPort() throws CacheException {

		final String wsdl = (String) FactoryCache.getInstance().getCacheManager().retrieve().get(ServiceConsumerConstants.ROL_WSDL).toString();

		URL url = null;
		try {
			final URL baseUrl = GetRoleUserSOAPQSService.class.getResource(".");
			url = new URL(baseUrl, wsdl);
		} catch (MalformedURLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new CacheException(e.getMessage(), e);
		}
		final GetRoleUserSOAPQSService service = new GetRoleUserSOAPQSService(url);
		final GetRoleUserPort port = service.getGetRoleUserSOAPQSPort();
		final BindingProvider bp = (BindingProvider) port;
		bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, wsdl);
		bp.getRequestContext().put(ServiceConsumerConstants.REQUEST_TIMEOUT, ServiceConsumerConstants.REQUEST_TIMEOUT_VALUE);
		bp.getRequestContext().put(ServiceConsumerConstants.CONNECT_TIMEOUT, ServiceConsumerConstants.CONNECT_TIMEOUT_VALUE);

		return port;
	}

}
