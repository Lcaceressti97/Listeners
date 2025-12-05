package hn.com.tigo.pia.ws.facade;

import hn.com.tigo.pia.dto.AppMenuDTO;
import hn.com.tigo.pia.dto.Logbook;
import hn.com.tigo.pia.dto.Session;
import hn.com.tigo.pia.dto.User;
import hn.com.tigo.pia.ws.dao.AppMenuDAO;
import hn.com.tigo.pia.ws.dao.ConfigIpDAO;
import hn.com.tigo.pia.ws.dao.DAOException;
import hn.com.tigo.pia.ws.dao.LogbookDAO;
import hn.com.tigo.pia.ws.dao.NotFoundException;
import hn.com.tigo.pia.ws.dao.SessionDAO;
import hn.com.tigo.pia.ws.dao.UserDAO;
import hn.com.tigo.pia.ws.db.ConnectionManager;
import hn.com.tigo.pia.ws.db.DBConnectionException;
import hn.com.tigo.pia.ws.model.AuthenticationToken;
import hn.com.tigo.pia.ws.model.LoginResult;
import hn.com.tigo.pia.ws.model.TokenData;
import hn.com.tigo.pia.ws.util.ContextProperties;
import hn.com.tigo.pia.ws.util.Encryption;

import java.sql.Connection;
import java.util.List;

import org.apache.log4j.Logger;
import org.apache.tomcat.util.codec.binary.Base64;

/**
 * The Class MainFacade.
 */
public class MainFacade {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(MainFacade.class);

	/** The Constant MESSAGE_ERROR_DB. */
	private static final String MESSAGE_ERROR_DB = "No se pudo establecer conexión con la base de datos.";

	/** The Constant MSG_ERROR_SESSION. */
	private static final String MSG_ERROR_SESSION = "Error al consultar la sesión";

	private static final String ERROR_USER= "El usuario '%s' no existe. ";


	/**
	 * Login.
	 *
	 * @param user the user
	 * @return the login result
	 * @throws TechnicalException the technical exception
	 * @throws InvalidUserException the invalid user exception
	 */
	public LoginResult login(User user) throws  InvalidUserException {
		Connection connection = null;
		List<AppMenuDTO> apps = null;
		try {
			connection = ConnectionManager.getEAFConnection();
			UserDAO userDao = new UserDAO(connection);
			User userResult = userDao.find(user);
			AppMenuDAO appDao = new AppMenuDAO(connection);
			apps = getApps(user, userResult,appDao);
			AuthenticationToken token = generateToken(user.getLogin(), user.getIpAdress(), connection);
			return new LoginResult(userResult, token, apps);
		} catch (DBConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new InvalidUserException(MESSAGE_ERROR_DB, e);
		} catch (NotFoundException e) {
			throw new InvalidUserException(String.format(ERROR_USER, user.getLogin()), e);
		} catch (DAOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new InvalidUserException("Error al consultar el usuario: " + user.getLogin(), e);
		} finally {
			ConnectionManager.closeConnection(connection);
		}
	}

	private List<AppMenuDTO> getApps(User user, User userResult, AppMenuDAO appDao) throws NotFoundException, DAOException,InvalidUserException {
		List<AppMenuDTO> apps=null;
		LdapFacade ldapFacade = new LdapFacade();
		Encryption encryption = new Encryption();
		if("E".equals(userResult.getType())) {
			if (userResult.getPassword() != null && userResult.getPassword().equals(encryption.encrypt(user.getPassword()))) {
				apps = appDao.findAppByUser(userResult);
			} else {
				throw new InvalidUserException("La contraseña es incorrecta.");
			}
		} else if ("L".equals(userResult.getType())){
			user.setIdPerfil(userResult.getIdPerfil());
			apps = autenticateUserLdap(user, ldapFacade, appDao);
		}
		return apps;
	}

	private List<AppMenuDTO> autenticateUserLdap(User user, LdapFacade ldapFacade, AppMenuDAO appDao) throws InvalidUserException {
		List<AppMenuDTO> apps=null ;
		try {
			String userDN = ldapFacade.authenticateUser(user.getLogin(),user.getPassword());
			if (userDN != null){
				apps = appDao.findAppByUser(user);
			}else{
				throw new InvalidUserException("No se pudo realizar la autenticación del usuario");
			}
		} catch (Exception e) {
			throw new InvalidUserException(e.getMessage(),e);
		}
		return apps;
	}

	/**
	 * Find user.
	 *
	 * @param user the user
	 * @return the user
	 * @throws TechnicalException the technical exception
	 * @throws InvalidUserException the invalid user exception
	 */
	public User findUser(User user) throws DAOException {
		Connection connection = null;
		try {
			connection = ConnectionManager.getEAFConnection();
			return getUserResult(user, connection);
		} catch (DBConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException(MESSAGE_ERROR_DB, e);
		} catch (NotFoundException e) {
			throw new DAOException(String.format(ERROR_USER, user.getLogin()), e);
		} catch (DAOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException("Error al consultar el usuario: " + user.getLogin(), e);
		} finally {
			ConnectionManager.closeConnection(connection);
		}
	}

	private User getUserResult(User user, Connection connection)throws NotFoundException, DAOException {
		UserDAO userDao = new UserDAO(connection);
		User userResult = userDao.find(user);
		userResult.setPassword(ContextProperties.getProperty("empty"));
		return userResult;
	}

	/**
	 * @throws  
	 * Gets the url portal.
	 *
	 * @param ip the ip
	 * @return the url portal
	 * @throws DAOException 
	 * @throws  
	 */
	public String getUrlPortal(final String ip) throws DAOException{
		Connection connection = null;
		try {
			connection = ConnectionManager.getEAFConnection();
			ConfigIpDAO configIpDao = new ConfigIpDAO(connection);
			return configIpDao.getUrlByIp(ip);
		} catch (DBConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new DAOException(MESSAGE_ERROR_DB, e);
		} catch (NotFoundException e) {
			throw new DAOException("La ip '"+ip +"' no se encuentra configurada", e);
		} finally {
			ConnectionManager.closeConnection(connection);
		}
	}

	/**
	 * Find session.
	 *
	 * @param token the token
	 * @return true, if successful
	 * @throws TechnicalException the technical exception
	 */
	public boolean findSession(String token) throws TechnicalException {
		Connection connection = null;
		try {
			connection = ConnectionManager.getEAFConnection();
			SessionDAO sessionDao = new SessionDAO(connection);
			return sessionDao.findSession(token);
		} catch (DBConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new TechnicalException(MESSAGE_ERROR_DB, e);
		} catch (DAOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new TechnicalException(MSG_ERROR_SESSION , e);
		} finally {
			ConnectionManager.closeConnection(connection);
		}
	}

	/**
	 * Delete session.
	 *
	 * @param token the token
	 * @return true, if successful
	 * @throws TechnicalException the technical exception
	 * @throws InvalidTokenException the invalid token exception
	 */
	public boolean deleteSession(String token) throws InvalidTokenException {
		Connection connection = null;
		try {
			connection = ConnectionManager.getEAFConnection();
			SessionDAO sessionDao = new SessionDAO(connection);
			int res = sessionDao.delete(token);
			if(res < 1)
				throw new InvalidTokenException("No se encontró el token");
			ConnectionManager.commit(connection);
			return true;
		} catch (DBConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new InvalidTokenException(MESSAGE_ERROR_DB, e);
		} catch (DAOException e) {
			ConnectionManager.rollback(connection);
			LOGGER.error(e.getMessage(), e);
			throw new InvalidTokenException(MSG_ERROR_SESSION , e);
		} finally {
			ConnectionManager.closeConnection(connection);
		}
	}

	/**
	 * Delete expired sessions.
	 *
	 * @return the int
	 * @throws TechnicalException the technical exception
	 */
	public int deleteExpiredSessions() throws TechnicalException {
		Connection connection = null;
		try {
			connection = ConnectionManager.getEAFConnection();
			SessionDAO sessionDao = new SessionDAO(connection);
			int deletedSessions = sessionDao.deleteExpiredSessions();
			ConnectionManager.commit(connection);
			return deletedSessions;
		} catch (DBConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new TechnicalException(MESSAGE_ERROR_DB, e);
		} catch (DAOException e) {
			ConnectionManager.rollback(connection);
			LOGGER.error(e.getMessage(), e);
			throw new TechnicalException(MSG_ERROR_SESSION , e);
		} finally {
			ConnectionManager.closeConnection(connection);
		}
	}

	/**
	 * Encargado de gestionar el llamado la funcion para la inserción de
	 * logs
	 * @param logbookDTO
	 * @return
	 * @throws TechnicalException
	 */
	public boolean log(Logbook logbook) throws TechnicalException { 
		Connection connection = null;
		boolean result = false;
		try {
			if ( logbook!= null) {
				connection = ConnectionManager.getEAFConnection();
				LogbookDAO logDao = new LogbookDAO(connection);
				result = logDao.create(logbook);
				ConnectionManager.commit(connection);
				return result;
			} 
		} catch (DBConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new TechnicalException(MESSAGE_ERROR_DB, e);
		} catch (DAOException e) {
			ConnectionManager.rollback(connection);
			LOGGER.error(e.getMessage(), e);
			throw new TechnicalException("Error insertando log.", e);
		} finally {
			ConnectionManager.closeConnection(connection);
		}
		return true;
	}

	/**
	 * Insert user dealer.
	 *
	 * @param name the name
	 * @param email the email
	 * @return true, if successful
	 * @throws TechnicalException the technical exception
	 * @throws BusinessException the business exception
	 */
	public boolean insertUserDealer(String name, String email) throws BusinessException {

		Connection connection = null;
		boolean result = false;
		try {
			if (name != null && email != null) {
				connection = ConnectionManager.getEAFConnection();
				UserDAO userDao = new UserDAO(connection);
				result = userDao.insertUserDealer(name, email);
				ConnectionManager.commit(connection);
				return result;
			} else {
				throw new BusinessException("El parámetro 'name' y 'email' no debe ser nulo.");
			}
		} catch (DBConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BusinessException(e.getMessage(), e);
		} catch (DAOException e) {
			ConnectionManager.rollback(connection);
			LOGGER.error(e.getMessage(), e);
			throw new BusinessException("Error insertando usuario.",e);
		} finally {
			ConnectionManager.closeConnection(connection);
		}
	}

	/**
	 * Update password.
	 *
	 * @param login the login
	 * @param newPassword the new password
	 * @return true, if successful
	 * @throws TechnicalException the technical exception
	 * @throws BusinessException the business exception
	 */
	public boolean updatePassword(String login, String newPassword) throws BusinessException {

		Connection connection = null;
		boolean result = false;
		try {
			if (login != null && newPassword != null) {
				connection = ConnectionManager.getEAFConnection();
				UserDAO userDao = new UserDAO(connection);
				result = userDao.updatePassword(login, newPassword);
				ConnectionManager.commit(connection);
				return result;
			} else {
				throw new BusinessException("El parámetro 'login' y 'newPassword' no debe ser nulo.");
			}
		} catch (DAOException e) {
			ConnectionManager.rollback(connection);
			LOGGER.error(e.getMessage(), e);
			throw new BusinessException("Error actualizando contraseña de usuario.",e);
		} catch (DBConnectionException e) {
			LOGGER.error(e.getMessage(), e);
			throw new BusinessException(e.getMessage(), e);
		} finally {
			ConnectionManager.closeConnection(connection);
		}
	}

	/**
	 * Validate user password.
	 *
	 * @param login the login
	 * @param newPassword the new password
	 * @return true, if successful
	 * @throws TechnicalException the technical exception
	 * @throws InvalidUserException the invalid user exception
	 */
	public boolean validateUserPassword(String login, String newPassword)  throws InvalidUserException {
		Connection connection = null;
		boolean result = false;
		Encryption encryp = new Encryption();
		try {
				connection = ConnectionManager.getEAFConnection();
				UserDAO userDao = new UserDAO(connection);
				if(userDao.findUserPassword(login).equals(encryp.encrypt(newPassword))) {
					result = true;
				}
				return result;
			} catch (DBConnectionException e) {
				LOGGER.error(e.getMessage(), e);
				throw new InvalidUserException(e.getMessage(), e);
			} catch (NotFoundException e) {
				throw new InvalidUserException(String.format(ERROR_USER, login), e);
			} catch (DAOException e) {
				ConnectionManager.rollback(connection);
				LOGGER.error(e.getMessage(), e);
				throw new InvalidUserException("Error actualizando contraseña de usuario.",e);
			}
	}

	/**
	 * Generate token.
	 *
	 * @param username the username
	 * @param ipAddress the ip address
	 * @param connection the connection
	 * @return the authentication token
	 * @throws DAOException the DAO exception
	 */
	private AuthenticationToken generateToken(String username, String ipAddress, Connection connection) throws DAOException {
		Long lifetime = new Long(ContextProperties.getProperty("session.lifetime"));
		Long currentTime = System.currentTimeMillis();
		Long expirationTime = currentTime + (lifetime * 60 * 1000);
		TokenData tokenData= new TokenData(username, ipAddress, expirationTime);
		Base64 encoder = new Base64();
		String token = encoder.encodeAsString(tokenData.toString().getBytes());

		Session session = new Session();
		session.setToken(token);
		session.setCreatedMillis(currentTime);
		session.setExpirationMillis(expirationTime);
		SessionDAO sessionDao = new SessionDAO(connection);
		sessionDao.create(session);

		return new AuthenticationToken(tokenData.getExpirationDateAsDate(), token);
	}

}
