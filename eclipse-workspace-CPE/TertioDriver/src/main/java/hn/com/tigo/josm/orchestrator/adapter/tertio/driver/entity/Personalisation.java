package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is a entityDTO for object Personalisation.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 06:04:46 PM 2019
 */
public class Personalisation implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine PersonalisationTag. */
	private String PersonalisationTag;
	
	/** Attribute that determine ParameterDesc. */
	private List<ParameterDesc> ParameterDesc;

	/**
	 * Instantiates a new personalisation.
	 */
	public Personalisation() {
	}

	/**
	 * Gets the personalisation tag.
	 *
	 * @return the personalisation tag
	 */
	public String getPersonalisationTag() {
		return PersonalisationTag;
	}

	/**
	 * Sets the personalisation tag.
	 *
	 * @param personalisationTag the new personalisation tag
	 */
	public void setPersonalisationTag(String personalisationTag) {
		this.PersonalisationTag = personalisationTag;
	}

	/**
	 * Gets the parameter desc.
	 *
	 * @return the parameter desc
	 */
	public List<ParameterDesc> getParameterDesc() {
		if (ParameterDesc == null) {
			ParameterDesc = new ArrayList<>();
		}
		return ParameterDesc;
	}

	/**
	 * Sets the parameter desc.
	 *
	 * @param ParameterDesc the new parameter desc
	 */
	public void setParameterDesc(List<ParameterDesc> ParameterDesc) {
		this.ParameterDesc = ParameterDesc;
	}
}
