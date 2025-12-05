/**
 * 
 */
package com.millicom.rm.ws;

import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

import com.millicom.rm.api.dto.TaskDurationTimeRequestDTO;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ResourcesManagerWSException;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.sun.xml.ws.developer.SchemaValidation;

/**
 * @author aportiz@stefanini.com
 *
 */
@SchemaValidation
@WebService(name = "TaskDurationTime", serviceName = "TaskDurationTime", targetNamespace = "http://rm.ws.TaskDurationTime")
public class TaskDurationTimeWS {

    @WebResult(name = "taskDurationTime", partName = "response", targetNamespace = "http://rm.ws.TaskDurationTime")
    public int getTaskDurationTime(
	    @WebParam(name = "taskInfo", targetNamespace = "http://rm.ws.TaskDurationTime") TaskDurationTimeRequestDTO request)
	    throws ResourcesManagerWSException {
	int duration = 0;
	try {
	    TaskType taskType = HandlerLookupEjb.getTaskTypeManager().getTaskTypeByName(request.getTaskTypeName());
	    int mcServiceDuration = 60 * Integer.valueOf(HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameter(EnumSystemParameterName.MC_SERVICES_DURATION_TIME).getValue());

	    duration += (taskType.getDuration()
		    + ((request.getServices() != null & request.getServices().getService() != null
			    ? request.getServices().getService().size()
			    : 0) * mcServiceDuration));

	} catch (BasePersistenceException e) {
	    throw new ResourcesManagerWSException("1", e.getMessage());
	}
	return duration;
    }
}
