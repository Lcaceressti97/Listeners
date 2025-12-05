package hn.com.tigo.pia.ws;

import hn.com.tigo.pia.ws.EnterpriseApplicationFramework;
import hn.com.tigo.pia.dto.Logbook;
import hn.com.tigo.pia.dto.User;
import hn.com.tigo.pia.ws.conf.TokenCache;
import hn.com.tigo.pia.ws.dao.DAOException;
import hn.com.tigo.pia.ws.err.InvalidTokenFaultException;
import hn.com.tigo.pia.ws.err.InvalidTokenFaultInfo;
import hn.com.tigo.pia.ws.err.InvalidUserFaultException;
import hn.com.tigo.pia.ws.err.InvalidUserFaultInfo;
import hn.com.tigo.pia.ws.facade.BusinessException;
import hn.com.tigo.pia.ws.facade.InvalidTokenException;
import hn.com.tigo.pia.ws.facade.InvalidUserException;
import hn.com.tigo.pia.ws.facade.MainFacade;
import hn.com.tigo.pia.ws.facade.TechnicalException;
import hn.com.tigo.pia.ws.model.LoginResult;
import hn.com.tigo.pia.ws.model.TokenData;

import java.util.Date;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.xml.ws.WebServiceException;

import org.apache.log4j.Logger;
import org.apache.tomcat.util.codec.binary.Base64;

/**
 * The Class EnterpriseApplicationFramework.
 */
@WebService
public class EnterpriseApplicationFramework {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger("PIA_WS");

	/** The Constant MSG_IP_INVALID. */
	private static final String MSG_IP_INVALID = "La dirección IP de la petición no coincide con la de la sesión iniciada.";

	/**
	 * Instantiates a new enterprise application framework.
	 */
	public EnterpriseApplicationFramework() {
		try {
			Class.forName("hn.com.tigo.eaf.ws.db.ConnectionManager");
		} catch (ClassNotFoundException e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/**
	 * Login.
	 *
	 * @param user the user
	 * @param password the password
	 * @param ipAddress the ip address
	 * @return the login result
	 * @throws InvalidUserFaultException the invalid user fault exception
	 */
	@WebMethod(operationName = "login")
	public LoginResult login(@WebParam(name = "user") String user,
			@WebParam(name = "password") String password,
			@WebParam(name = "ipAddress") String ipAddress)
			throws InvalidUserFaultException {
		MainFacade facade = new MainFacade();
		User dto = new User();
		dto.setLogin(user);
		dto.setPassword(password);
		dto.setIpAdress(ipAddress);

		try {
			return facade.login(dto);
		} catch (InvalidUserException e) {
			LOGGER.error(e.getMessage(), e);
			InvalidUserFaultInfo faultInfo = new InvalidUserFaultInfo(user, new Date(System.currentTimeMillis()), e.getMessage());
			throw new InvalidUserFaultException(faultInfo);
		}
	}

	/**
	 * Gets the user data.
	 *
	 * @param token the token
	 * @param ipAddress the ip address
	 * @return the user data
	 * @throws InvalidTokenFaultException the invalid token fault exception
	 * @throws InvalidUserFaultException the invalid user fault exception
	 */
	@WebMethod(operationName = "getUserData")
	public User getUserData (@WebParam(name = "token") String token, @WebParam(name = "ipAddress") String ipAddress) throws InvalidUserFaultException {
		TokenData tokenData = null;
		User dto=null;
		try {
			tokenData = processToken(token);
			if ( !ipAddress.equals(tokenData.getIpAddress())) {
				InvalidUserFaultInfo faultInfo = new InvalidUserFaultInfo(token, new Date(System.currentTimeMillis()), MSG_IP_INVALID);
				throw new InvalidUserFaultException(faultInfo);
			}
			MainFacade facade = new MainFacade();
			dto= findUser(tokenData, facade);
		} catch (InvalidTokenFaultException e) {
			LOGGER.error(e.getMessage(), e);
			InvalidUserFaultInfo faultInfo = new InvalidUserFaultInfo(token, new Date(System.currentTimeMillis()), MSG_IP_INVALID);
			throw new InvalidUserFaultException(faultInfo);
		}
		return dto;
	}

	/**
	 * Find user.
	 *
	 * @param tokenData the token data
	 * @param facade the facade
	 * @return the user
	 * @throws InvalidUserFaultException the invalid user fault exception
	 */
	private User findUser(final TokenData tokenData,final  MainFacade facade) throws InvalidUserFaultException {
		User dto = new User();
		try {
			dto.setLogin(tokenData.getUsername());
			return facade.findUser(dto);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			throw new WebServiceException(e.getMessage(), e);
		}
	}

	/**
	 * Find user.
	 *
	 * @param tokenData the token data
	 * @param facade the facade
	 * @return the user
	 * @throws DAOException 
	 * @throws InvalidUserFaultException the invalid user fault exception
	 */
	@WebMethod(operationName = "getUrl")
	public String getUrlPortal(@WebParam(name = "ipAddress") String ip) throws InvalidUserFaultException  {
		MainFacade facade = new MainFacade();
		try {
			return facade.getUrlPortal(ip);
		} catch (DAOException e) {
			LOGGER.error(e.getMessage(), e);
			InvalidUserFaultInfo faultInfo = new InvalidUserFaultInfo(ip, new Date(System.currentTimeMillis()), "La dirección IP de la petición no se enccuentra configurada para el portal de integración");
			throw new InvalidUserFaultException(faultInfo);
		}
	}


	/**
	 * Logout.
	 *
	 * @param token the token
	 * @return true, if successful
	 * @throws InvalidTokenFaultException the invalid token fault exception
	 */
	@WebMethod(operationName = "logout")
	public boolean logout(@WebParam(name = "token") String token) throws InvalidTokenFaultException {
		TokenData tokenData = processToken(token);
		MainFacade facade = new MainFacade();
		try {
			facade.deleteSession(token);
			TokenCache.getInstance().addToken(tokenData);
		} catch (InvalidTokenException e) {
			LOGGER.error(e.getMessage(), e);
			InvalidTokenFaultInfo faultInfo = new InvalidTokenFaultInfo(token, new Date(System.currentTimeMillis()), "No existe sesión para el token especificado.");
			throw new InvalidTokenFaultException(faultInfo);
		}
		return true;
	}

	/**
	 * Log.
	 *
	 * @param token the token
	 * @param type the type
	 * @param message the message
	 * @param appId the app id
	 * @return true, if successful
	 * @throws InvalidTokenFaultException the invalid token fault exception
	 */
	@WebMethod(operationName = "log")
	public boolean log(@WebParam(name = "token") String token,
			@WebParam(name = "type") String type,
			@WebParam(name = "message") String message,
			@WebParam(name = "appId") long appId) throws InvalidTokenFaultException {

		TokenData tokenData = processToken(token);
		MainFacade facade = new MainFacade();
		Logbook logbook = new Logbook();
		logbook.setUser(tokenData.getUsername());
		logbook.setIpAddress(tokenData.getIpAddress());
		logbook.setType(type);
		logbook.setMessage(message);
		logbook.setLogAppId(appId);
		try {
			return facade.log(logbook);
		} catch (TechnicalException e) {
			LOGGER.error(e.getMessage(), e);
			throw new WebServiceException(e.getMessage(), e);
		}
	}


	/**
	 * Find session.
	 *
	 * @param token the token
	 * @param ipAddress the ip address
	 * @return true, if successful
	 * @throws InvalidTokenFaultException the invalid token fault exception
	 */
	@WebMethod(operationName="findSession")
	public boolean findSession(@WebParam(name="token") String token,@WebParam (name="ipAddress") String ipAddress ) throws InvalidTokenFaultException {
		TokenData tokenData = processToken(token);
		if ( !ipAddress.equals(tokenData.getIpAddress())) {
			InvalidTokenFaultInfo faultInfo = new InvalidTokenFaultInfo(token, new Date(System.currentTimeMillis()), MSG_IP_INVALID);
			throw new InvalidTokenFaultException(faultInfo);
		}
		try{
			MainFacade facade=new MainFacade();
			return facade.findSession(token);
		}catch (TechnicalException e) {
			LOGGER.error(e.getMessage(), e);
			throw new WebServiceException(e.getMessage(), e);
		}
	}

	/**
	 * Insert user dealer.
	 *
	 * @param name the name
	 * @param email the email
	 * @return true, if successful
	 * @throws InvalidUserFaultException the invalid user fault exception
	 */
	@WebMethod(operationName = "insertUserDealer")
	public boolean insertUserDealer(@WebParam(name = "name") String name, @WebParam(name = "email") String email)
			throws InvalidUserFaultException {
		try {
			MainFacade facade = new MainFacade();
			return facade.insertUserDealer(name, email);
		} catch (BusinessException e) {
			LOGGER.error(e.getMessage(), e);
			InvalidUserFaultInfo faultInfo = new InvalidUserFaultInfo(name, new Date(System.currentTimeMillis()), e.getMessage());
			throw new InvalidUserFaultException(faultInfo);
		}
	}

	/**
	 * Update password.
	 *
	 * @param login the login
	 * @param newPassword the new password
	 * @return true, if successful
	 * @throws InvalidUserFaultException the invalid user fault exception
	 */
	@WebMethod(operationName = "updatePassword")
	public boolean updatePassword(@WebParam(name = "login") String login, @WebParam(name = "newPassword") String newPassword)
			throws InvalidUserFaultException {
		try {
			MainFacade facade = new MainFacade();
			return facade.updatePassword(login, newPassword);
		}catch (BusinessException e) {
			LOGGER.error(e.getMessage(), e);
			InvalidUserFaultInfo faultInfo = new InvalidUserFaultInfo(login, new Date(System.currentTimeMillis()), e.getMessage());
			throw new InvalidUserFaultException(faultInfo);
		}
	}

	/**
	 * Validate user password.
	 *
	 * @param login the login
	 * @param newPassword the new password
	 * @return true, if successful
	 * @throws InvalidUserFaultException the invalid user fault exception
	 */
	@WebMethod(operationName = "validateUserPassword")
	public boolean validateUserPassword(@WebParam(name = "login") String login, @WebParam(name = "newPassword") String newPassword)
			throws InvalidUserFaultException {
		try {
			MainFacade facade = new MainFacade();
			return facade.validateUserPassword(login, newPassword);
		} catch (InvalidUserException e) {
			LOGGER.error(e.getMessage(), e);
			InvalidUserFaultInfo faultInfo = new InvalidUserFaultInfo(login, new Date(System.currentTimeMillis()), e.getMessage());
			throw new InvalidUserFaultException(faultInfo);
		}
	}

	/**
	 * Process token.
	 *
	 * @param token the token
	 * @return the token data
	 * @throws InvalidTokenFaultException the invalid token fault exception
	 */
	private TokenData processToken(String token) throws InvalidTokenFaultException {
		TokenData tokenData=null;
		try {
			if (token == null) {
				InvalidTokenFaultInfo faultInfo = new InvalidTokenFaultInfo(token, new Date(System.currentTimeMillis()), "El token no debe ser nulo.");
				throw new InvalidTokenFaultException(faultInfo);
			}
			Base64 decoderBase = new Base64();
			String tokenDecoded = new String(decoderBase.decode(token));
			String[] tokenElements = tokenDecoded.split("\\|");
			tokenData = new TokenData(tokenElements[1], tokenElements[2], new Long(tokenElements[0]));

			if (TokenCache.getInstance().isClosedToken(tokenData)) {
				InvalidTokenFaultInfo faultInfo = new InvalidTokenFaultInfo(token, new Date(System.currentTimeMillis()), "La sesión para el token ya se ha cerrado.");
				throw new InvalidTokenFaultException(faultInfo);
			}
			if(tokenData.getExpirationDate() < System.currentTimeMillis() ) {
				InvalidTokenFaultInfo faultInfo = new InvalidTokenFaultInfo(token, new Date(System.currentTimeMillis()), "El token ha expirado.");
				throw new InvalidTokenFaultException(faultInfo);
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			LOGGER.error(e.getMessage(), e);
			InvalidTokenFaultInfo faultInfo = new InvalidTokenFaultInfo(token, new Date(System.currentTimeMillis()), "Token Inválido.");
			throw new InvalidTokenFaultException(faultInfo);
		}
		return tokenData;
	}
}
