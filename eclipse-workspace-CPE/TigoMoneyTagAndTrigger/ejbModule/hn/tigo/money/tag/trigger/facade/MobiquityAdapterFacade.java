package hn.tigo.money.tag.trigger.facade;

import javax.xml.ws.BindingProvider;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.AdapterException_Exception;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityCashInTask;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityCashInTaskService;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityCusRegTask;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityCusRegTaskService;
import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;
import hn.tigo.money.tag.trigger.util.Constants;
import hn.tigo.money.tag.trigger.util.DataBaseMethods;
import hn.tigo.money.tag.trigger.util.FactoryServices;
import org.apache.commons.lang.RandomStringUtils;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MobiquityAdapterFacade {
    private static final Logger LOG = LoggerFactory.getLogger(MobiquityAdapterFacade.class);
    private final String transactionId;
    private String idMobiquity;
    private String msisdnMobiquity;
    private final String subscriber;
    private final DataBaseMethods dbMethods;
    /*private MobiquityCusRegTask _portCusReg;
    private MobiquityCusRegTaskService _serviceCusReg;
    private MobiquityCashInTask _portCashIn;
    private MobiquityCashInTaskService _serviceCashIn;*/
    private static final int TIME_IN_MILLIS_REQUEST_TIMEOUT = 30000;
    private static final int TIME_IN_MILLIS_CONNECT_TIMEOUT = 3000;

    public MobiquityAdapterFacade(final String transactionId,
            final String msisdn) throws TagAndTriggerException {
        this.transactionId = transactionId;
        this.subscriber = msisdn;
        this.dbMethods = new DataBaseMethods();

        /*try {
            this._serviceCashIn = (MobiquityCashInTaskService) FactoryServices.getInstance(MobiquityCashInTaskService.class);
            if (this._serviceCashIn == null) {
                this._serviceCashIn = new MobiquityCashInTaskService(new URL(
                        GetProperties.getProperty(Constants.MOBIQUITY_CASH_IN)));
            }

            this._serviceCusReg = (MobiquityCusRegTaskService) FactoryServices.getInstance(MobiquityCusRegTaskService.class);
            if (this._serviceCusReg.equals(Constants.EMPTY)) {
                this._serviceCusReg = new MobiquityCusRegTaskService(new URL(
                        GetProperties.getProperty(Constants.MOBIQUITY_CUS_REG)));
            }

        } catch (Exception e) {
            throw new TagAndTriggerException(
                    Constants.CODE_ERROR_CONEXION_SERVICE,
                    "MOBIQUITY_ADAPTER: ".concat(e.getMessage()));
        }
        this._portCashIn = this._serviceCashIn.getMobiquityCashInTaskPort();
        this._portCusReg = this._serviceCusReg.getMobiquityCusRegTaskPort();*/

    }

    private TaskRequestType createCashInRequest(final String msisdn,
            final String msisdn3, final String amount, final String pin) {
        TaskRequestType request = new TaskRequestType();
        request.setTransactionId(this.transactionId);

        ParameterType paramMSISDN = new ParameterType();
        paramMSISDN.setName(Constants.MSISDN);
        paramMSISDN.setValue(msisdn);

        ParameterType paramMSISDN2 = new ParameterType();
        paramMSISDN2.setName(Constants.MSISDN2);
        paramMSISDN2.setValue(this.msisdnMobiquity);

        ParameterType paramMSISDN3 = new ParameterType();
        paramMSISDN3.setName(Constants.MSISDN3);
        paramMSISDN3.setValue(msisdn3);

        ParameterType paramREQUESTORID = new ParameterType();
        paramREQUESTORID.setName(Constants.REQUESTORID);
        paramREQUESTORID.setValue(this.idMobiquity);

        ParameterType paramAMOUNT = new ParameterType();
        paramAMOUNT.setName(Constants.AMOUNT);
        paramAMOUNT.setValue(amount);

        ParameterType paramPIN = new ParameterType();
        paramPIN.setName(Constants.PIN);
        paramPIN.setValue(pin);

        ParameterArray array = new ParameterArray();
        array.getParameter().add(paramMSISDN);
        array.getParameter().add(paramMSISDN2);
        array.getParameter().add(paramMSISDN3);
        array.getParameter().add(paramREQUESTORID);
        array.getParameter().add(paramAMOUNT);
        array.getParameter().add(paramPIN);

        request.setParameters(array);

        return request;
    }

    private TaskRequestType createCusRegRequest(final String firstName,
            final String lastName, final String pdv, final String birthDate,
            final String pin, final String documentID) {
        TaskRequestType request = new TaskRequestType();
        request.setTransactionId(this.transactionId);

        ParameterType paramFNAME = new ParameterType();
        paramFNAME.setName(Constants.FNAME);
        paramFNAME.setValue(firstName);

        ParameterType paramLNAME = new ParameterType();
        paramLNAME.setName(Constants.LNAME);
        paramLNAME.setValue(lastName);

        ParameterType paramMSISDN = new ParameterType();
        paramMSISDN.setName(Constants.MSISDN);
        paramMSISDN.setValue(pdv);

        ParameterType paramMSISDN2 = new ParameterType();
        paramMSISDN2.setName(Constants.MSISDN2);
        paramMSISDN2.setValue(this.subscriber);

        ParameterType paramIDNUMBER = new ParameterType();
        paramIDNUMBER.setName(Constants.IDNUMBER);
        paramIDNUMBER.setValue(documentID);

        ParameterType paramGENDER = new ParameterType();
        paramGENDER.setName(Constants.GENDER);
        paramGENDER.setValue(extractGender());

        ParameterType paramPIN = new ParameterType();
        paramPIN.setName(Constants.PIN);
        paramPIN.setValue(pin);

        ParameterType paramDOB = new ParameterType();
        paramDOB.setName(Constants.DOB);
        paramDOB.setValue(birthDate);

        ParameterArray array = new ParameterArray();
        array.getParameter().add(paramFNAME);
        array.getParameter().add(paramLNAME);
        array.getParameter().add(paramMSISDN);
        array.getParameter().add(paramMSISDN2);
        array.getParameter().add(paramIDNUMBER);
        array.getParameter().add(paramGENDER);
        array.getParameter().add(paramPIN);
        array.getParameter().add(paramDOB);
        request.setParameters(array);
        return request;
    }

    public String executeCashIn(final String msisdn, final String msisdn3,
            final String amount, final String pin)
            throws AdapterException_Exception, NullPointerException {
        MobiquityCashInTask _portCashIn = null;
        MobiquityCashInTaskService _serviceCashIn;
        String result = Constants.EMPTY;

        try {
            _serviceCashIn = new MobiquityCashInTaskService();
            _portCashIn = _serviceCashIn.getMobiquityCashInTaskPort();
            generateSubscriberAndID(); 
            int codeCashIn = Constants.ZERO;
            String messageCashIn = Constants.EMPTY;

            //Set WSDL
            ((BindingProvider) _portCashIn).getRequestContext().put("javax.xml.ws.service.endpoint.address", FactoryServices.getEndpoint(MobiquityCashInTaskService.class.getSimpleName()));
            //Set timeout until a connection is established
            ((BindingProvider) _portCashIn).getRequestContext().put("com.sun.xml.ws.connect.timeout", TIME_IN_MILLIS_CONNECT_TIMEOUT);
            //Set timeout until the response is received
            ((BindingProvider) _portCashIn).getRequestContext().put("com.sun.xml.ws.request.timeout", TIME_IN_MILLIS_REQUEST_TIMEOUT);
             
            TaskResponseType response = _portCashIn.executeTask(createCashInRequest(msisdn,
                    msisdn3, amount, pin));

            codeCashIn = response.getResponseCode();
            messageCashIn = response.getResponseDescription();
            result = Integer.toString(codeCashIn) + "," + messageCashIn;

        } catch (Exception e) {
            LOG.error(e.getLocalizedMessage(), e);
            result = "10," +  Constants.MESSAGE_GENERIC_ERROR_FACADE;
        } finally {
             if (_portCashIn != null) {
                try {
                    ((com.sun.xml.ws.Closeable) _portCashIn).close();
                } catch (Exception ex) {

                }
            }
        }

        return result;
    }

    public String executeCusReg(final String firstName, final String lastName,
            final String pdv, final String birthDate, final String pin,
            final String documentID) throws AdapterException_Exception {
        String result = Constants.EMPTY;
        MobiquityCusRegTask _portCusReg = null;
        MobiquityCusRegTaskService _serviceCusReg;

        try {
            _serviceCusReg = new MobiquityCusRegTaskService();
            _portCusReg = _serviceCusReg.getMobiquityCusRegTaskPort();
            int codeCusReg = Constants.ZERO;
            String messageCusReg = Constants.EMPTY;
            //Set WSDL
            ((BindingProvider) _portCusReg).getRequestContext().put("javax.xml.ws.service.endpoint.address", FactoryServices.getEndpoint(MobiquityCusRegTaskService.class.getSimpleName()));
            //Set timeout until a connection is established
            ((BindingProvider) _portCusReg).getRequestContext().put("com.sun.xml.ws.connect.timeout", TIME_IN_MILLIS_CONNECT_TIMEOUT);
            //Set timeout until the response is received
            ((BindingProvider) _portCusReg).getRequestContext().put("com.sun.xml.ws.request.timeout", TIME_IN_MILLIS_REQUEST_TIMEOUT);
            TaskResponseType response = _portCusReg.executeTask(createCusRegRequest(
                    firstName, lastName, pdv, birthDate, pin, documentID));

            codeCusReg = response.getResponseCode();
            messageCusReg = response.getResponseDescription();
            result = Integer.toString(codeCusReg) + "," + messageCusReg;
        } catch (Exception e) {
            result ="10,"+ Constants.MESSAGE_GENERIC_ERROR_FACADE;
        } finally {
            if (_portCusReg != null) {
                try {
                    ((com.sun.xml.ws.Closeable) _portCusReg).close();
                } catch (Exception ex) {

                }
            }
        }

        return result;
    }

    private void generateSubscriberAndID() {
        int mobiquityCel = extractMobiquityCel();
        int length = (int) (Math.log10(mobiquityCel) + 1);
        int mobiquityBaseNumber = obtenerBaseNumber(length);

        String randomPhoneSufix = RandomStringUtils
                .randomNumeric(mobiquityBaseNumber);
        this.msisdnMobiquity = mobiquityCel + randomPhoneSufix;
        this.idMobiquity = Constants.MOBIQUITY_REQUESTORID
                + this.msisdnMobiquity + "1";
    }

    private String extractGender() {
        return dbMethods.extractGender();
    }

    private int extractMobiquityCel() {
        String sMobiquityCel = dbMethods.extractMobiquityCel();
        int mobiquityCel = 0;

        try {
            if ((sMobiquityCel != null)
                    && (!sMobiquityCel.equals(Constants.EMPTY))
                    && (!sMobiquityCel.equals(Constants.ZERO))
                    && (!sMobiquityCel.equals("0"))) {
                mobiquityCel = Integer.parseInt(sMobiquityCel);
            } else {
                mobiquityCel = 2;
            }
        } catch (Exception e) {
            mobiquityCel = 0;
        }

        return mobiquityCel;

    }

    private int obtenerBaseNumber(int lengthMobiquityCel) {
        int baseNumber = 0;
        switch (lengthMobiquityCel) {
            case 1:
                baseNumber = 7;
                break;
            case 2:
                baseNumber = 6;
                break;
            case 3:
                baseNumber = 5;
                break;
            default:
                baseNumber = 6;
                break;
        }
        return baseNumber;

    }
}
