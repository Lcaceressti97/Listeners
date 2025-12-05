package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is a entityDTO for object ApplicationKeyValues.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:06:55 PM 2019
 */
public class ApplicationKeyValues implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine key. */
	private List<Key> key;

	/**
	 * Instantiates a new application key values.
	 */
	public ApplicationKeyValues() {
	}

	/**
	 * Gets the key.
	 *
	 * @return the key
	 */
	public List<Key> getkey() {
		if (key == null) {
			key = new ArrayList<>();
		}
		return key;
	}

	/**
	 * Sets the key.
	 *
	 * @param Key the new key
	 */
	public void setkey(List<Key> Key) {
		this.key = Key;
	}
}
