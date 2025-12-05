package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * This class is a entityDTO for object ActionDescription.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:02:53 PM 2019
 */
public class ActionDescription implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine actionTag. */
	private String actionTag;
	
	/** Attribute that determine operation. */
	private String operation;
	
	/** Attribute that determine sequenceNumber. */
	private String sequenceNumber;
	
	/** Attribute that determine parameterDesc. */
	private List<ParameterDesc> parameterDesc;

	/**
	 * Instantiates a new action description.
	 */
	public ActionDescription() {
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
	 * @param parameterDesc the new parameter desc
	 */
	public void setParameterDesc(List<ParameterDesc> parameterDesc) {
		this.parameterDesc = parameterDesc;
	}

	/**
	 * Gets the action tag.
	 *
	 * @return the action tag
	 */
	public String getActionTag() {
		return actionTag;
	}

	/**
	 * Sets the action tag.
	 *
	 * @param ActionTag the new action tag
	 */
	public void setActionTag(String ActionTag) {
		actionTag = ActionTag;
	}

	/**
	 * Gets the operation.
	 *
	 * @return the operation
	 */
	public String getOperation() {
		return operation;
	}

	/**
	 * Sets the operation.
	 *
	 * @param Operation the new operation
	 */
	public void setOperation(String Operation) {
		operation = Operation;
	}

	/**
	 * Gets the sequence number.
	 *
	 * @return the sequence number
	 */
	public String getSequenceNumber() {
		return sequenceNumber;
	}

	/**
	 * Sets the sequence number.
	 *
	 * @param SequenceNumber the new sequence number
	 */
	public void setSequenceNumber(String SequenceNumber) {
		sequenceNumber = SequenceNumber;
	}
}
