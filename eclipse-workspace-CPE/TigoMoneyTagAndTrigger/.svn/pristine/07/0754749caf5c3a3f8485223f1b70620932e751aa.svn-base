package hn.tigo.money.tag.trigger.facade;

import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.tigoapi.AdapterException_Exception;
import hn.com.tigo.josm.orchestrator.adapter.tigoapi.TigoApiQueryTask;
import hn.com.tigo.josm.orchestrator.adapter.tigoapi.TigoApiQueryTaskService;
import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;
import hn.tigo.money.tag.trigger.util.Constants;
import hn.tigo.money.tag.trigger.util.FactoryServices;
import javax.xml.ws.BindingProvider;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;

public class TigoApiAdapterFacade {

    private final String transactionId;
    private static final int TIME_IN_MILLIS_REQUEST_TIMEOUT = 30000;
    private static final int TIME_IN_MILLIS_CONNECT_TIMEOUT = 3000;

    public TigoApiAdapterFacade(final String transactionId) throws TagAndTriggerException {
        this.transactionId = transactionId;
                
        /*try {
            this._service = (TigoApiQueryTaskService) FactoryServices.getInstance(TigoApiQueryTaskService.class);
            //this._service = new TigoApiQueryTaskService(dbMethods.extractEndPointMobiquityTigoApi());
            if (this._service == null) {
                this._service = new TigoApiQueryTaskService(
                        new URL(GetProperties.getProperty(Constants.TIGOAPI)));
            }

        } catch (MalformedURLException e) {
            throw new TagAndTriggerException(
                    Constants.CODE_ERROR_CONEXION_SERVICE,
                    "MOBIQUITY_ADAPTER: ".concat(e.getMessage()));
        }
        this._port = this._service.getTigoApiQueryTaskPort();*/
    }

    public String TigoApiAdapterConsumer(final String msisdn)
            throws AdapterException_Exception {
        String tigoMoneyExists = Constants.EMPTY;
        TigoApiQueryTask _port = null;
        TigoApiQueryTaskService _service;
        try {            
            _service = new TigoApiQueryTaskService();
            _port = _service.getTigoApiQueryTaskPort();
            //Set WSDL
            ((BindingProvider) _port).getRequestContext().put("javax.xml.ws.service.endpoint.address", FactoryServices.getEndpoint(TigoApiQueryTaskService.class.getSimpleName()));
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.connect.timeout", TIME_IN_MILLIS_CONNECT_TIMEOUT);
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.request.timeout", TIME_IN_MILLIS_REQUEST_TIMEOUT);
            TaskResponseType response = _port.executeTask(createRequest(msisdn));
           
            tigoMoneyExists = getParameter(response.getParameters(), Constants.TIGO_MONEY_EXISTS);
        
        } catch (Exception ex) {
            tigoMoneyExists = "true";
        } finally {
            if (_port != null) {
                try {
                    ((com.sun.xml.ws.Closeable) _port).close();
                } catch (Exception ex) {

                }
            }
        }

        return tigoMoneyExists;
    }

    private TaskRequestType createRequest(final String msisdn) {
        TaskRequestType request = new TaskRequestType();
        request.setTransactionId(this.transactionId);

        ParameterType param = new ParameterType();
        param.setName(Constants.SUBSCRIBER_ACCOUNT);
        param.setValue(msisdn);

        ParameterArray array = new ParameterArray();
        array.getParameter().add(param);
        request.setParameters(array);
        return request;
    }

    private String getParameter(final ParameterArray array, final String name) {
        String value = Constants.EMPTY;
        for (ParameterType param : array.getParameter()) {
            if (param.getName().equals(name)) {
                value = param.getValue();
                break;
            }
        }
        return value;
    }

}
