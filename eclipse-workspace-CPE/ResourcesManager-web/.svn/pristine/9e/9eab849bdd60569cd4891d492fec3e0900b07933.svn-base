/**
 * 
 */
package com.millicom.rm.ws;

import java.util.List;

import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

import com.millicom.rm.api.dto.NodeRequestDTO;
import com.millicom.rm.api.dto.NodeResponseDTO;
import com.millicom.rm.api.dto.NodeUpdateRequestDTO;
import com.millicom.rm.api.exceptions.ResourcesManagerWSException;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;

/**
 * @author aportiz@stefanini.com
 *
 */
@WebService(name = "Node", serviceName = "Node", targetNamespace = "http://rm.ws.node")
public class NodeWS {

	@WebResult(name = "node", partName = "response", targetNamespace = "http://rm.ws.node")
	public List<NodeResponseDTO> query(
			@WebParam(name = "filters", targetNamespace = "http://rm.ws.node") NodeRequestDTO node) {

		return HandlerLookupEjb.getNodeManager().dynamicQuery(node);
	}

	@WebResult(name = "status", partName = "response", targetNamespace = "http://rm.ws.node")
	public String update(@WebParam(name = "node", targetNamespace = "http://rm.ws.node") NodeUpdateRequestDTO node)
			throws ResourcesManagerWSException {

		HandlerLookupEjb.getNodeManager().insertNodeHistory(node);

		return "Node updated successfully";

	}

}
