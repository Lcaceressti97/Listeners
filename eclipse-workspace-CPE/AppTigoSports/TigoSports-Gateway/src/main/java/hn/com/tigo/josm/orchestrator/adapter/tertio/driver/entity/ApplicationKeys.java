package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is a entityDTO for object ApplicationKeys.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:06:19 PM 2019
 */
public class ApplicationKeys implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine applicationKey. */
	private List<ApplicationKey> applicationKey;

	/**
	 * Instantiates a new application keys.
	 */
	public ApplicationKeys() {
	}

	/**
	 * Gets the application key.
	 *
	 * @return the application key
	 */
	public List<ApplicationKey> getApplicationKey() {
		if (applicationKey == null) {
			applicationKey = new ArrayList<>();
		}
		return applicationKey;
	}

	/**
	 * Sets the application key.
	 *
	 * @param ApplicationKey the new application key
	 */
	public void setApplicationKey(List<ApplicationKey> ApplicationKey) {
		this.applicationKey = ApplicationKey;
	}
}
