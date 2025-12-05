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
 * @since 05-23-2019 06:06:47 PM 2019
 */
public class ActionDescription implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine ActionTag. */
	private String ActionTag;
	
	/** Attribute that determine Operation. */
	private String Operation;
	
	/** Attribute that determine SequenceNumber. */
	private String SequenceNumber;
	
	/** Attribute that determine ParameterDesc. */
	private List<ParameterDesc> ParameterDesc;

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
		if (ParameterDesc == null) {
			ParameterDesc = new ArrayList<>();
		}
		return ParameterDesc;
	}

	/**
	 * Sets the parameter desc.
	 *
	 * @param parameterDesc the new parameter desc
	 */
	public void setParameterDesc(List<ParameterDesc> parameterDesc) {
		this.ParameterDesc = parameterDesc;
	}

	/**
	 * Gets the action tag.
	 *
	 * @return the action tag
	 */
	public String getActionTag() {
		return ActionTag;
	}

	/**
	 * Sets the action tag.
	 *
	 * @param actionTag the new action tag
	 */
	public void setActionTag(String actionTag) {
		ActionTag = actionTag;
	}

	/**
	 * Gets the operation.
	 *
	 * @return the operation
	 */
	public String getOperation() {
		return Operation;
	}

	/**
	 * Sets the operation.
	 *
	 * @param operation the new operation
	 */
	public void setOperation(String operation) {
		Operation = operation;
	}

	/**
	 * Gets the sequence number.
	 *
	 * @return the sequence number
	 */
	public String getSequenceNumber() {
		return SequenceNumber;
	}

	/**
	 * Sets the sequence number.
	 *
	 * @param sequenceNumber the new sequence number
	 */
	public void setSequenceNumber(String sequenceNumber) {
		SequenceNumber = sequenceNumber;
	}
}
