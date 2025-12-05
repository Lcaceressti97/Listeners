package hn.com.tigo.josm.orchestrator.ms.driver.config;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class instantiates a new profile detail and obtains a list of the attributes linked to the profile.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 20/06/2018 11:36:08 AM 2018
 */
public class ProfileDetail implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine atributeList. */
	private final List<AttributeDetail> atributeList;

	/**
	 * Instantiates a new profile detail.
	 */
	public ProfileDetail() {
		this.atributeList = new ArrayList<>();
	}

	/**
	 * Gets the atribute list.
	 *
	 * @return the atribute list
	 */
	public List<AttributeDetail> getAtributeList() {
		return atributeList;
	}

}
