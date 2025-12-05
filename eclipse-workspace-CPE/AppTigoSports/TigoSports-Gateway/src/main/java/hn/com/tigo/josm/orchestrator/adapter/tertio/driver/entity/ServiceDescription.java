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
 * @since 05-23-2019 02:15:10 PM 2019
 */
public class ServiceDescription implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine serviceTag. */
	private String serviceTag;

	/** Attribute that determine parameterDesc. */
	private List<ParameterDesc> parameterDesc;

	/** Attribute that determine personalisation. */
	private List<Personalisation> personalisation;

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
		return serviceTag;
	}

	/**
	 * Sets the service tag.
	 *
	 * @param serviceTag the new service tag
	 */
	public void setServiceTag(String serviceTag) {
		this.serviceTag = serviceTag;
	}

	/**
	 * Gets the parameter desc.
	 *
	 * @return the parameter desc
	 */
	public List<ParameterDesc> getParameterDesc() {
		if (parameterDesc == null) {
			parameterDesc = new ArrayList<>();
		}
		return parameterDesc;
	}

	/**
	 * Sets the parameter desc.
	 *
	 * @param ParameterDesc the new parameter desc
	 */
	public void setParameterDesc(List<ParameterDesc> ParameterDesc) {
		this.parameterDesc = ParameterDesc;
	}

	/**
	 * Gets the personalisation.
	 *
	 * @return the personalisation
	 */
	public List<Personalisation> getPersonalisation() {
		if (personalisation == null) {
			personalisation = new ArrayList<>();
		}
		return personalisation;
	}

	/**
	 * Sets the personalisation DTO.
	 *
	 * @param personalisation the new personalisation DTO
	 */
	public void setPersonalisationDTO(List<Personalisation> personalisation) {
		this.personalisation = personalisation;
	}

}
