package hn.tigo.money.tag.trigger.facade;

import java.util.List;
import javax.xml.ws.BindingProvider;
import hn.com.tigo.api.schemas.josm.adapter.v1.ExecuteTaskRequestType;
import hn.com.tigo.api.schemas.josm.adapter.v1.ExecuteTaskResponseType;
import hn.com.tigo.api.schemas.josm.commons.v1.ArrayOfParameterType;
import hn.com.tigo.api.schemas.josm.commons.v1.ParameterType;
import hn.com.tigo.josm.adapter.tagtrigger.rulesengine.RulesTriggerExecuterTask;
import hn.com.tigo.josm.adapter.tagtrigger.rulesengine.RulesTriggerExecuterTaskService;
import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;
import hn.tigo.money.tag.trigger.util.Constants;
import hn.tigo.money.tag.trigger.util.FactoryServices;

public class RulesTriggerExecuterFacade {

    /**
     * Attribute that determine the transactionId field.
     */
    private final String transactionId;
  
    private static final int TIME_IN_MILLIS_REQUEST_TIMEOUT = 20000;
    private static final int TIME_IN_MILLIS_CONNECT_TIMEOUT = 3000;

    public RulesTriggerExecuterFacade(String transactionId) throws TagAndTriggerException {
        this.transactionId = transactionId;
        
        /*try {
            this._service = (RulesTriggerExecuterTaskService) FactoryServices.getInstance(RulesTriggerExecuterTaskService.class);
            if (this._service == null) {
                this._service = new RulesTriggerExecuterTaskService(new URL(GetProperties.getProperty(Constants.RULE_TRIGGER_EXECUTER)));
            }

        } catch (MalformedURLException e) {
            throw new TagAndTriggerException(
                    Constants.CODE_ERROR_CONEXION_SERVICE,
                    "TAG_AND_TRIGGER_RULES_TRIGGER: ".concat(e.getMessage()));
        }
        this._port = this._service.getRulesTriggerExecuterTaskPort();*/
    }

    public boolean RulesTriggerServiceConsumer(List<String> lstRules) {
        String resulService = Constants.EMPTY;
        boolean resultRuleTrigger;

        RulesTriggerExecuterTask _port = null;
    
        RulesTriggerExecuterTaskService _service;

        try {
            _service = new RulesTriggerExecuterTaskService();
            _port = _service.getRulesTriggerExecuterTaskPort();
            
              ((BindingProvider) _port).getRequestContext().put("javax.xml.ws.service.endpoint.address", FactoryServices.getEndpoint(RulesTriggerExecuterTaskService.class.getSimpleName()));
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.connect.timeout", TIME_IN_MILLIS_CONNECT_TIMEOUT);
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.request.timeout", TIME_IN_MILLIS_REQUEST_TIMEOUT);
            ExecuteTaskResponseType response = _port.executeTask(createRequest(lstRules));
            if (response.getResultCode() == Constants.RULE_TRIGGER_EXECUTER_OK) {
                resulService = getParameter(response.getParameters(), Constants.RULE_TRIGGER_EXECUTER_RESULT);
            }

            if (response.getResultCode() == Constants.RULE_TRIGGER_EXECUTER_ERROR) {
                resulService = Constants.PARAMETER_RULE_TRIGGER_EXECUTER_ERROR;
            }

            switch (resulService) {
                case "true":
                    resultRuleTrigger = true;
                    break;
                case "false":
                    resultRuleTrigger = false;
                    break;

                default:
                    resultRuleTrigger = false;
                    break;
            }
        } catch (Exception e) {
            resultRuleTrigger = false;
        } finally {
            if (_port != null) {
                try {
                    ((com.sun.xml.ws.Closeable) _port).close();
                } catch (Exception ex) {

                }
            }
        }

        return resultRuleTrigger;
    }

    public ExecuteTaskRequestType createRequest(List<String> lstRules) {
        final String msisdn = lstRules.get(0);
        final String configurationId = lstRules.get(1);
        final String productId = lstRules.get(2);

        ExecuteTaskRequestType request = new ExecuteTaskRequestType();
        request.setGlobalTransactionId(this.transactionId);

        ParameterType paramMSISDN = new ParameterType();
        paramMSISDN.setName(Constants.MSISDN);
        paramMSISDN.setValue(msisdn);

        ParameterType paramConfigId = new ParameterType();
        paramConfigId.setName(Constants.ON_THE_FLY_CONFIGID);
        paramConfigId.setValue(configurationId);

        ParameterType paramProductId = new ParameterType();
        paramProductId.setName(Constants.ON_THE_FLY_PRODUCTID);
        paramProductId.setValue(productId);

        ParameterType paramType = new ParameterType();
        paramType.setName(Constants.PARAMETER_RULE_TRIGGER_TYPE);

        ArrayOfParameterType array = new ArrayOfParameterType();
        array.getParameter().add(paramMSISDN);
        array.getParameter().add(paramConfigId);
        array.getParameter().add(paramProductId);

        if (lstRules.size() > 3) {
            ParameterType paramFName = new ParameterType();
            paramFName.setName(Constants.PARAMETER_RULE_TRIGGER_FNAME);
            paramFName.setValue(lstRules.get(3));

            ParameterType paramLName = new ParameterType();
            paramLName.setName(Constants.PARAMETER_RULE_TRIGGER_LNAME);
            paramLName.setValue(lstRules.get(4));

            ParameterType paramIdNumber = new ParameterType();
            paramIdNumber.setName(Constants.PARAMETER_RULE_TRIGGER_IDNUMBER);
            paramIdNumber.setValue(lstRules.get(5));

            ParameterType paramDOB = new ParameterType();
            paramDOB.setName(Constants.PARAMETER_RULE_TRIGGER_DOB);
            paramDOB.setValue(lstRules.get(6));

            paramType.setValue(Constants.VALUE_RULE_TRIGGER_TYPE_REG);

            array.getParameter().add(paramFName);
            array.getParameter().add(paramLName);
            array.getParameter().add(paramIdNumber);
            array.getParameter().add(paramDOB);
        } else {

            paramType.setValue(Constants.VALUE_RULE_TRIGGER_TYPE);
        }

        array.getParameter().add(paramType);
        request.setParameters(array);
        return request;

    }

    private String getParameter(final ArrayOfParameterType array, final String name) {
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
