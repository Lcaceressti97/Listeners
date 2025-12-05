package hn.com.tigo.pia.ws.model;

import hn.com.tigo.pia.dto.AppMenuDTO;
import hn.com.tigo.pia.dto.User;

import java.io.Serializable;
import java.util.List;

/**
 * The Class LoginResult.
 *
 */
public class LoginResult implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -5969641159909154153L;

	/** The user. */
	private User user;

	/** The authentication token. */
	private AuthenticationToken authenticationToken;

	/** The applications. */
	private List<AppMenuDTO> applications;

	/**
	 * Instantiates a new login result.
	 */
	public LoginResult() {
	}

	/**
	 * Instantiates a new login result.
	 *
	 * @param user the user
	 * @param authenticationToken the authentication token
	 * @param authorizedApplications the authorized applications
	 */
	public LoginResult(User user, AuthenticationToken authenticationToken, List<AppMenuDTO> authorizedApplications) {
		this.user = user;
		this.authenticationToken = authenticationToken;
		this.applications = authorizedApplications;
	}

	/**
	 * Gets the authentication token.
	 *
	 * @return the authentication token
	 */
	public AuthenticationToken getAuthenticationToken() {
		return authenticationToken;
	}

	/**
	 * Sets the authentication token.
	 *
	 * @param authenticationToken the new authentication token
	 */
	public void setAuthenticationToken(AuthenticationToken authenticationToken) {
		this.authenticationToken = authenticationToken;
	}

	/**
	 * Gets the authorized applications.
	 *
	 * @return the authorized applications
	 */
	public List<AppMenuDTO> getAuthorizedApplications() {
		return applications;
	}

	/**
	 * Sets the authorized applications.
	 *
	 * @param authorizedApplications the new authorized applications
	 */
	public void setAuthorizedApplications(List<AppMenuDTO> authorizedApplications) {
		this.applications = authorizedApplications;
	}

	/**
	 * Gets the user.
	 *
	 * @return the user
	 */
	public User getUser() {
		return user;
	}

	/**
	 * Sets the user.
	 *
	 * @param user the new user
	 */
	public void setUser(User user) {
		this.user = user;
	}
}
