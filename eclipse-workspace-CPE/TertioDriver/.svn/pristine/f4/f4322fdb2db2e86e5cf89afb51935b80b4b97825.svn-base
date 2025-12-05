package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is a entityDTO for object ServiceDescription.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 06:03:46 PM 2019
 */
public class ServiceDescription implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine ServiceTag. */
	private String ServiceTag;
	
	/** Attribute that determine Delete. */
	private String Delete;

	/** Attribute that determine ParameterDesc. */
	private List<ParameterDesc> ParameterDesc;

	/** Attribute that determine Personalisation. */
	private List<Personalisation> Personalisation;

	/**
	 * Instantiates a new service description.
	 */
	public ServiceDescription() {
	}

	/**
	 * Gets the service tag.
	 *
	 * @return the service tag
	 */
	public String getServiceTag() {
		return ServiceTag;
	}

	/**
	 * Sets the service tag.
	 *
	 * @param serviceTag the new service tag
	 */
	public void setServiceTag(String serviceTag) {
		this.ServiceTag = serviceTag;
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

	/**
	 * Gets the personalisation.
	 *
	 * @return the personalisation
	 */
	public List<Personalisation> getPersonalisation() {
		if (Personalisation == null) {
			Personalisation = new ArrayList<>();
		}
		return Personalisation;
	}

	/**
	 * Sets the personalisation DTO.
	 *
	 * @param personalisation the new personalisation DTO
	 */
	public void setPersonalisationDTO(List<Personalisation> personalisation) {
		this.Personalisation = personalisation;
	}
	
	/**
	 * Gets the delete.
	 *
	 * @return the delete
	 */
	public String getDelete() {
		return Delete;
	}

	/**
	 * Sets the delete.
	 *
	 * @param delete the new delete
	 */
	public void setDelete(String delete) {
		Delete = delete;
	}

}
