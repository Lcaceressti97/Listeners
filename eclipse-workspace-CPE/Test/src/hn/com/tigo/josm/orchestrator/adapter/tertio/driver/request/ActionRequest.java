package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ActionRequest implements Serializable{

	private static final long serialVersionUID = 1L;

	private List<ActionDescription> ActionDescription;

	public ActionRequest() {
	}

	public List<ActionDescription> getActionDescription() {
		if (ActionDescription == null) {
			ActionDescription = new ArrayList<>();
		}
		return ActionDescription;
	}

	public void setActionDescription(List<ActionDescription> ActionDescription) {
		this.ActionDescription = ActionDescription;
	}

	
}
