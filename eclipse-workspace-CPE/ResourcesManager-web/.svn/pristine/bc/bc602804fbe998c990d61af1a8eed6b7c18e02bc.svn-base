package com.millicom.rm.web.beans.business.node;

import java.io.Serializable;

import com.millicom.rm.entity.business.Node;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class NodeList extends ListDataModelEditable<Node> implements Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<Node> getManagerPersistence() {
		return HandlerLookupEjb.getNodeManager();
	}
}
