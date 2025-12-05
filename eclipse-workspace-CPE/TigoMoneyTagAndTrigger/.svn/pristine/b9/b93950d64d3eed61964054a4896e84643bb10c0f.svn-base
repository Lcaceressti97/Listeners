package hn.tigo.money.tag.trigger.facade;

import javax.xml.ws.BindingProvider;
import hn.com.tigo.api.schemas.josm.adapter.v1.ExecuteTaskRequestType;
import hn.com.tigo.api.schemas.josm.adapter.v1.ExecuteTaskResponseType;
import hn.com.tigo.api.schemas.josm.commons.v1.ArrayOfParameterType;
import hn.com.tigo.josm.daemon.tagandtrigger.TagAndTriggerOnTheFlyTask;
import hn.com.tigo.josm.daemon.tagandtrigger.TagAndTriggerOnTheFlyTaskService;
import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;
import hn.tigo.money.tag.trigger.util.Constants;
import hn.tigo.money.tag.trigger.util.FactoryServices;

public class OnTheFlyServiceFacade {

    /**
     * Attribute that determine the transactionId field.
     */
    private final String transactionId;
      private static final int TIME_IN_MILLIS_REQUEST_TIMEOUT = 15000;
    private static final int TIME_IN_MILLIS_CONNECT_TIMEOUT = 3000;

    public OnTheFlyServiceFacade(String transactionId) throws TagAndTriggerException {
        this.transactionId = transactionId;
        
        /*try {
            //String endpoint = dbMethods.extractEndPointOnTheFly();
            this._service = (TagAndTriggerOnTheFlyTaskService) FactoryServices.getInstance(TagAndTriggerOnTheFlyTaskService.class);
            //this._service = new TagAndTriggerOnTheFlyTaskService(dbMethods.extractEndPointOnTheFly());
            if (this._service == null) {
                this._service = new TagAndTriggerOnTheFlyTaskService(new URL(GetProperties.getProperty(Constants.ON_THE_FLY)));
            }

        } catch (MalformedURLException e) {
            throw new TagAndTriggerException(
                    Constants.CODE_ERROR_CONEXION_SERVICE,
                    "TAG_AND_TRIGGER_ON_THE_FLY: ".concat(e.getMessage()));
        }
        this._port = this._service.getTagAndTriggerOnTheFlyTaskPort();*/
    }

    public boolean OnTheFlyServiceConsumer(final String msisdn, final String configurationId, final String productId) {
        String tigoMoneyExits = Constants.EMPTY;
        boolean receivedCash;

        TagAndTriggerOnTheFlyTask _port = null;
        TagAndTriggerOnTheFlyTaskService _service;
        try {
            _service = new TagAndTriggerOnTheFlyTaskService();
            _port = _service.getTagAndTriggerOnTheFlyTaskPort();
            ((BindingProvider) _port).getRequestContext().put("javax.xml.ws.service.endpoint.address", FactoryServices.getEndpoint(TagAndTriggerOnTheFlyTaskService.class.getSimpleName()));
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.connect.timeout", TIME_IN_MILLIS_CONNECT_TIMEOUT);
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.request.timeout", TIME_IN_MILLIS_REQUEST_TIMEOUT);
            ExecuteTaskResponseType response = _port.executeTask(createRequestJOSM(msisdn, configurationId, productId));
            if (response.getResultCode() == Constants.ON_THE_FLY_OK) {
                tigoMoneyExits = getParameter(response.getParameters(), Constants.ON_THE_FLY_RESULT);
            }

            if (response.getResultCode() == Constants.ON_THE_FLY_ERROR) {
                tigoMoneyExits = Constants.PARAMETER_ON_THE_FLY_ERROR;
            }

            switch (tigoMoneyExits) {
                case "true":
                    receivedCash = true;
                    break;
                case "false":
                    receivedCash = false;
                    break;

                default:
                    receivedCash = true;
                    break;
            }
        } catch (Exception e) {
            receivedCash = true;

        } finally {
            if (_port != null) {
                try {
                    ((com.sun.xml.ws.Closeable) _port).close();
                } catch (Exception ex) {

                }
            }
        }

        return receivedCash;

    }

    /*public TaskRequestType createRequest(final String msisdn,final Long configurationId, final Long productId){
     TaskRequestType request = new TaskRequestType();
     request.setTransactionId(this.transactionId);
		
     ParameterType param = new ParameterType();
     param.setName(Constants.MSISDN);
     param.setValue(msisdn);
		
	
		
		
     ParameterArray array = new ParameterArray();
     array.getParameter().add(param);
     request.setParameters(array);
     return request;
     }*/
    public ExecuteTaskRequestType createRequestJOSM(final String msisdn, final String configurationId, final String productId) {
        ExecuteTaskRequestType request = new ExecuteTaskRequestType();
        request.setGlobalTransactionId(this.transactionId);

        hn.com.tigo.api.schemas.josm.commons.v1.ParameterType param = new hn.com.tigo.api.schemas.josm.commons.v1.ParameterType();
        param.setName(Constants.MSISDN);
        param.setValue(msisdn);

        hn.com.tigo.api.schemas.josm.commons.v1.ParameterType paramConfigId = new hn.com.tigo.api.schemas.josm.commons.v1.ParameterType();
        paramConfigId.setName(Constants.ON_THE_FLY_CONFIGID);
        paramConfigId.setValue(configurationId);

        hn.com.tigo.api.schemas.josm.commons.v1.ParameterType paramProductId = new hn.com.tigo.api.schemas.josm.commons.v1.ParameterType();
        paramProductId.setName(Constants.ON_THE_FLY_PRODUCTID);
        paramProductId.setValue(productId);

        ArrayOfParameterType array = new ArrayOfParameterType();
        array.getParameter().add(param);
        array.getParameter().add(paramConfigId);
        array.getParameter().add(paramProductId);
        request.setParameters(array);
        return request;
    }
    /*private String getParameter(final ParameterArray array, final String name) {
     String value = Constants.EMPTY;
     for (ParameterType param : array.getParameter()) {
     if (param.getName().equals(name)) {
     value = param.getValue();
     break;
     }
     }
     return value;
     }*/

    private String getParameter(final ArrayOfParameterType array, final String name) {
        String value = Constants.EMPTY;
        for (hn.com.tigo.api.schemas.josm.commons.v1.ParameterType param : array.getParameter()) {
            if (param.getName().equals(name)) {
                value = param.getValue();
                break;
            }
        }
        return value;
    }

}
