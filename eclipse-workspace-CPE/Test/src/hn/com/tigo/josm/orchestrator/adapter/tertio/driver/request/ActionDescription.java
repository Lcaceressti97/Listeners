package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ActionDescription implements Serializable{

	private static final long serialVersionUID = 1L;

	private String ActionTag;
	private String Operation;
	private String SequenceNumber;
	private List<ParameterDesc> ParameterDesc;
	public ActionDescription() {
	}
	
	public List<ParameterDesc> getParameterDesc() {
		if (ParameterDesc == null) {
			ParameterDesc = new ArrayList<>();
		}
		return ParameterDesc;
	}

	public void setParameterDesc(List<ParameterDesc> parameterDesc) {
		this.ParameterDesc = parameterDesc;
	}

	public String getActionTag() {
		return ActionTag;
	}

	public void setActionTag(String actionTag) {
		ActionTag = actionTag;
	}

	public String getOperation() {
		return Operation;
	}

	public void setOperation(String operation) {
		Operation = operation;
	}

	public String getSequenceNumber() {
		return SequenceNumber;
	}

	public void setSequenceNumber(String sequenceNumber) {
		SequenceNumber = sequenceNumber;
	}
}
