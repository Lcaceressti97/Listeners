package hn.tigo.money.tag.trigger.service;

import hn.com.tigo.josm.orchestrator.adapter.kannel.AdapterException_Exception;
import hn.com.tigo.money.service.dto.ParameterType;
import hn.com.tigo.money.service.dto.TagAndTriggerRequestType;
import hn.com.tigo.money.service.dto.TagAndTriggerResponseType;
import weblogic.javaee.TransactionTimeoutSeconds;
import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;
import hn.tigo.money.tag.trigger.facade.AS400AdapterFacade;
import hn.tigo.money.tag.trigger.facade.KannelAdapterFacade;
import hn.tigo.money.tag.trigger.facade.MobiquityAdapterFacade;
import hn.tigo.money.tag.trigger.facade.OnTheFlyServiceFacade;
import hn.tigo.money.tag.trigger.facade.RulesTriggerExecuterFacade;
import hn.tigo.money.tag.trigger.facade.TigoApiAdapterFacade;
import hn.tigo.money.tag.trigger.util.Constants;
import hn.tigo.money.tag.trigger.util.DataBaseMethods;
import hn.tigo.money.tag.trigger.util.DateUtil;

import java.util.logging.Logger;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import org.slf4j.LoggerFactory;

import com.google.gson.Gson;

@TransactionTimeoutSeconds(30)
public class TagAndTriggerMethods {
    private static final org.slf4j.Logger LOG = LoggerFactory.getLogger(TagAndTriggerMethods.class);
	
	private String transactionID;
    private final String msisdn;
    private final String productId;
    private final String serviceType;
    private Double amount;
    private Object[] configuration = null;
    private Object[] event = null;
    private String codeResponse;
    private String messageResponse;
    private final DataBaseMethods dbMethods;
    private TagAndTriggerRequestType tagAndTriggerRequestType;
    private String requestJson;
    private String pdvTT;
    private List<ParameterType> parameters;

    /**
     * Method that instanciate the class TagAndTriggerMethods
     *
     * @param request Request of the service
     * @param uuid 
     * @throws TagAndTriggerException
     */
    public TagAndTriggerMethods(final TagAndTriggerRequestType request, String uuid) throws TagAndTriggerException {
    	this.transactionID=uuid;
    	this.tagAndTriggerRequestType=request;
        this.msisdn = request.getSubscriberID();
        this.productId = request.getProductID();
        if (request.getAmount()!=null && !request.getAmount().isEmpty()){
        	this.amount= Double.parseDouble(request.getAmount());
        }
        this.serviceType=request.getServiceType();
        this.dbMethods = new DataBaseMethods();
        this.requestJson=new Gson().toJson(request);
        this.parameters = request.getParameters().getParameter();
        
        if(this.serviceType.equals("ASTERISCO_DAR")) {
        	this.pdvTT = getValueFor("DESTINATARY");
        }else {
        	this.pdvTT = getValueFor("SENDER_MSISDN");
        }        
      
    }

    private String getValueFor(String name) {
		String value = "";
		for( ParameterType parameter: this.parameters ) {
			if(parameter.getName().trim().equals(name)) {
				value = parameter.getValue().trim();
			}
		}
		return value;
	}

	/**
     *
     * @return
     */
    public TagAndTriggerResponseType execute() {
        TagAndTriggerResponseType response;

        try {
            if (!validateServiceTTActivated()) {
                response = createResponse(this.codeResponse, this.messageResponse,
                        this.transactionID);
                return response;
            }
            if (!validateActiveConfiguration()) {
                response = createResponse(
                        Integer.toString(Constants.CODE_ERROR_CONFIGURATION_NO_ACTIVE),
                        Constants.MESSAGE_CONFIGURATION_NO_ACTIVE, transactionID);
                return response;
            }
            if (!validateEvent()) {
                response = createResponse(this.codeResponse, this.messageResponse,
                        this.transactionID);
                return response;
            }
            if (!validateAssociatedRules()) {
                response = createResponse(
                        Integer.toString(Constants.CODE_ERROR_ASSOCIATED_RULES),
                        Constants.MESSAGE_ERROR_ASSOCIATED_RULES, transactionID);
                return response;
            }
            if (!sendPromotion()) {
                response = createResponse(this.codeResponse, this.messageResponse,
                        this.transactionID);
                return response;
            }

            response = createResponse(Constants.CODE_OK, Constants.MESSAGE_OK,
                    transactionID);
        } catch (TagAndTriggerException e) {
            response = createResponse(Constants.CODE_ERROR, e.getMessage(), transactionID);
        }

        return response;
    }

    /**
     * Verify if Tag And Trigger Service is activated
     *
     * @return (true)|(false)
     *
     * @throws TagAndTriggerException
     */
    private boolean validateServiceTTActivated() throws TagAndTriggerException {
        boolean isValid = true;
        String isActive = this.dbMethods.isServiceTTActivated();
        if (isActive.equals(Constants.MESSAGE_INVALID_TIGOMONEY_ACTIVE)) {
            this.insertLogs(Constants.ZERO, Constants.EMPTY,
                    Constants.MESSAGE_INVALID_TIGOMONEY_ACTIVE, Constants.ERROR, amount,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
        }
        if (isActive.equals(Constants.MESSAGE_ERROR_TIGOMONEY_ACTIVE)) {
            this.codeResponse = Integer
                    .toString(Constants.CODE_ERROR_TIGOMONEY_ACTIVE);
            this.messageResponse = Constants.MESSAGE_ERROR_TIGOMONEY_ACTIVE;
            this.insertLogs(Constants.ZERO, Constants.EMPTY,
                    Constants.MESSAGE_ERROR_TIGOMONEY_ACTIVE, Constants.ERROR, amount,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
            isValid = false;
        }
        return isValid;
    }

    /**
     *
     * @return @throws TagAndTriggerException
     */
    private boolean validateActiveConfiguration() throws TagAndTriggerException {
        boolean isValid = true;
        try {
            extractConfiguration();
            String isConfigurationActive = this.configuration[Constants.COLUMN_ACTIVE]
                    .toString();
            if (!isConfigurationActive
                    .equals(Constants.CONFIGURATION_PRODUCT_ACTIVE)) {
                this.insertLogs(Constants.COLUMN_CONFIGURATION_ID, Constants.EMPTY,
                        Constants.MESSAGE_CONFIGURATION_NO_ACTIVE, Constants.ERROR, amount,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                isValid = false;
            }
        } catch (Exception e) {
            isValid = false;
        }

        return isValid;
    }

    /**
     * Method to validate the configuration associated rules
     *
     * @return
     * @throws TagAndTriggerException
     */
    private boolean validateAssociatedRules() throws TagAndTriggerException {
        String executeRules = event[Constants.COLUMN_EVENT_RULES].toString();
        
        boolean resultRules = true;
        
        if (executeRules.equals(Constants.EXECUTE_RULES)) {
            try {
                if (existRulesTrigger(msisdn)) {
                    resultRules = true;
                } else {
                    resultRules = false;
                    this.insertLogs(
                            Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                    .toString()), null,
                            "Rules have not been completed.", Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                }

            } catch (Exception e) {
                resultRules = false;
                this.insertLogs(
                        Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                .toString()), null,
                        "Rules have not been completed.", Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
            }
        }
        
        return resultRules;

    }

    private boolean existRulesTrigger(String msisdn) throws TagAndTriggerException {
        RulesTriggerExecuterFacade rulesTriggerExecuter = new RulesTriggerExecuterFacade(this.transactionID);
        List<String> listaRulesTrigger = new ArrayList<>();
        listaRulesTrigger.add(msisdn);
        listaRulesTrigger.add(Long.toString(Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                .toString())));
        listaRulesTrigger.add(Long.toString(Long.valueOf(this.configuration[Constants.COLUMN_PRODUCT_ID]
                .toString())));

        return rulesTriggerExecuter.RulesTriggerServiceConsumer(listaRulesTrigger);

    }

    private void validatePreviousMessage() {
        String previousMessage = this.configuration[Constants.COLUMN_PREVIOUS_MESSAGE]
                .toString();
        if ((previousMessage != null) && (!previousMessage.equals(Constants.EMPTY))
                && (!previousMessage.equals(String.valueOf(Constants.ZERO))) && (!previousMessage.equals("0"))) {
            sendSMS(this.msisdn, previousMessage);
        }
    }

    /**
     *
     * @return @throws TagAndTriggerException
     */
    private boolean validateEvent() throws TagAndTriggerException {

        String eventName = this.configuration[Constants.COLUMN_CONFIGURATION_TYPE]
                .toString();
        if (eventName == null || eventName.equals(Constants.EMPTY)
                || eventName.equals(Constants.ZERO_STRING)) {
            this.insertLogs(
                    Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                            .toString()), null,
                    Constants.MESSAGE_EVENTNAME_IS_EMPTY_NULL, Constants.ERROR, amount,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
            this.codeResponse = Integer
                    .toString(Constants.CODE_EVENTNAME_IS_EMPTY_NULL);
            this.messageResponse = Constants.MESSAGE_EVENTNAME_IS_EMPTY_NULL;
            return false;
        }

        this.event = dbMethods.extractEvent(eventName);
        if (event == null || event.length == Constants.ZERO) {
            this.insertLogs(
                    Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                            .toString()), null,
                    Constants.MESSAGE_EVENTNAME_NOT_RELATED, Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
            this.codeResponse = Integer
                    .toString(Constants.CODE_EVENTNAME_NOT_RELATED);
            this.messageResponse = Constants.MESSAGE_EVENTNAME_NOT_RELATED;
            return false;
        }
               
        
        if ((event[Constants.COLUMN_VALIDATE_SUBSCRIBER].toString().equals(Constants.VALIDATE_SUBSCRIBER_ACTIVE))
                && (event[Constants.COLUMN_ADD_REGISTER].toString().equals(Constants.ADD_REGISTER))) {
            if (validateSubscriberInTigoMoneyExists()) {
                return registerSubscriberInTigoMoney();
            } else {
                return false;
            }
        }
        
        if ((event[Constants.COLUMN_VALIDATE_SUBSCRIBER].toString().equals(Constants.VALIDATE_SUBSCRIBER_ACTIVE))
                && (event[Constants.COLUMN_EVENT_LOG].toString().equals(Constants.EVENT_LOG))) {
            if (validateSubscriberInTigoMoneyExists()) {
                this.insertLogs(
                    Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                            .toString()), null,
                    event[Constants.COLUMN_EVENT_DESCRIPTION].toString(), Constants.NOTEXISTS, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                return true;
            }
            return false;
        } else if (event[Constants.COLUMN_EVENT_LOG].toString().equals(
                Constants.EVENT_LOG)) {
            this.insertLogs(
                Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                        .toString()), null,
                event[Constants.COLUMN_EVENT_DESCRIPTION].toString(), Constants.INFO, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
        }
                
        if (event[Constants.COLUMN_VALIDATE_SUBSCRIBER].toString().equals(
                Constants.VALIDATE_SUBSCRIBER_ACTIVE)) {
            return validateSubscriberInTigoMoneyExists();
        }

        if (event[Constants.COLUMN_ADD_REGISTER].toString().equals(
                Constants.ADD_REGISTER)) {
            return registerSubscriberInTigoMoney();
        }
        
        return true;
    }

    /**
     *
     * @return (true)|(false) depending if subscriber exists in TigoMoney or not
     * @throws TagAndTriggerException
     */
    private boolean validateSubscriberInTigoMoneyExists()
            throws TagAndTriggerException {
        String existsInTigoMoney;
        TigoApiAdapterFacade tigoApifacade;
        try {
            tigoApifacade = new TigoApiAdapterFacade(this.transactionID);
            existsInTigoMoney = tigoApifacade
                    .TigoApiAdapterConsumer(msisdn);
            if (!existsInTigoMoney.equals(subscriberNotFoundParameter())) {
                this.insertLogs(
                        Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                .toString()), null,
                        Constants.MESSAGE_SUBSCRIBER_EXISTS, Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                this.codeResponse = Integer
                        .toString(Constants.CODE_SUBSCRIBER_EXISTS);
                this.messageResponse = Constants.MESSAGE_SUBSCRIBER_EXISTS;
                return false;
            }
        } catch (hn.com.tigo.josm.orchestrator.adapter.tigoapi.AdapterException_Exception e) {

            this.insertLogs(
                    Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                            .toString()), null, "TIGOAPI:"
                    + e.getFaultInfo().getMessage(), Constants.ERROR, amount,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
            messageResponse = e.getFaultInfo().getMessage();

        }
        return true;
    }

    /**
     * Method to register subscriber in TigoMoney
     *
     * @return (true)|(false) if operation is success or not
     */
    private boolean registerSubscriberInTigoMoney() throws TagAndTriggerException {
        long configurationId = Long
                .valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                        .toString());
        HashMap<String, String> array;
        AS400AdapterFacade as400facade = new AS400AdapterFacade(this.transactionID);
        MobiquityAdapterFacade mobiquityfacade = new MobiquityAdapterFacade(this.transactionID, this.msisdn);
        array = as400facade.AS400AdapterConsumer(this.msisdn);
        if (array != null) {
            String firstName = array.get(Constants.FIRSTNAME);
            String lastName = array.get(Constants.LASTNAME);
            String birthDate = array.get(Constants.BIRTHDATE);
            String documentId = array.get(Constants.DOCUMENTID);
            String pin = this.configuration[Constants.COLUMN_PIN].toString();
            String pdv = this.configuration[Constants.COLUMN_MSISDN_PDV]
                    .toString();
            String CusRegResult;
            firstName = validateDeleteSpaceFNAME(firstName);
            lastName = validateDeleteSpaceLNAME(lastName);
            birthDate = validateChangeFormatDOB(birthDate);

            try {
                if (validateRulesTriggerCusReg(msisdn, firstName, lastName, documentId, birthDate)) {
                    CusRegResult = mobiquityfacade.executeCusReg(firstName,
                            lastName, pdv, birthDate, pin, documentId);
                    String[] cusReg = CusRegResult.split(",");
                    int codeCusRegResult = Integer.parseInt(cusReg[0]);
                    String messageCusRegResult = cusReg[1];
                    this.insertLogs(configurationId, "MOBIQUITY_CUSREG:"
                            .concat(Integer.toString(codeCusRegResult) + ":"
                                    + messageCusRegResult), Constants.MESSAGE_OK,
                            Constants.OK, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                } else {
                    if ((event[Constants.COLUMN_VALIDATE_SEND_CASH].toString()).equals(Constants.NOT_SEND_CASH)) {
                        this.codeResponse = Integer
                                .toString(Constants.CODE_ERROR_ASSOCIATED_RULES);
                        this.messageResponse = Constants.MESSAGE_ERROR_ASSOCIATED_RULES;
                        this.insertLogs(configurationId, null,
                                Constants.MESSAGE_ERROR_ASSOCIATED_RULES,
                                Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                        return false;
                    }
                }

            } catch (Exception e) {
                this.insertLogs(configurationId, "MOBIQUITY_CUSREG:"
                        .concat(e.getLocalizedMessage() + ":"
                                + e.getMessage()), null, Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
            }
        } else {

            this.insertLogs(configurationId, null,
                    Constants.MESSAGE_SUBSCRIBER_NO_INFORMATION,
                    Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);

        }
        return true;
    }

    public boolean validateRulesTriggerCusReg(String msisdn, String firstName, String lastName, String documentId, String birthDate) throws TagAndTriggerException {
        RulesTriggerExecuterFacade rulesTriggerExecuter = new RulesTriggerExecuterFacade(this.transactionID);
        List<String> listaRulesTrigger = new ArrayList<>();
        listaRulesTrigger.add(msisdn);
        listaRulesTrigger.add(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                .toString());
        listaRulesTrigger.add(this.configuration[Constants.COLUMN_PRODUCT_ID]
                .toString());
        listaRulesTrigger.add(firstName);
        listaRulesTrigger.add(lastName);
        listaRulesTrigger.add(documentId);
        listaRulesTrigger.add(birthDate);

        return rulesTriggerExecuter.RulesTriggerServiceConsumer(listaRulesTrigger);
    }

    /**
     * @param	firstName
     * @return	firstName
     *
     */
    public String validateDeleteSpaceFNAME(String firstName) {

        if (dbMethods.validateDeleteSpaceFNAME().trim()
                .equals(Constants.DELETE_SPACE_FNAME_CUSREG)) {
            firstName = firstName.replace(" ", "");
        }

        return firstName;
    }

    /**
     * @param	lastName
     * @return	lastName
     *
     */
    public String validateDeleteSpaceLNAME(String lastName) {

        if (dbMethods.validateDeleteSpaceLNAME().trim()
                .equals(Constants.DELETE_SPACE_LNAME_CUSREG)) {
            lastName = lastName.replace(" ", "");
        }

        return lastName;
    }

    /**
     * @param	birthDate
     * @return	birthDate
     *
     */
    public String validateChangeFormatDOB(String birthDate) {

        if (dbMethods.validateChageFormarDOB().trim()
                .equals(Constants.CHANGE_FORMAT_DOB)) {
            if (birthDate == null || birthDate.equals(Constants.EMPTY)) {
                /*SimpleDateFormat sdf = new SimpleDateFormat("dd/M/yyyy");
                 String date = sdf.format(new Date()); */
                try {
                    birthDate = DateUtil.toFormat(birthDate, "ddMMyyyy");
                } catch (ParseException e) {
                    birthDate = "01011985";

                }
            } else {
                try {
                    birthDate = DateUtil.toFormat(birthDate, "ddMMyyyy");
                } catch (ParseException e) {
                    birthDate = "01011985";
                }
            }

        }

        return birthDate;
    }

    /**
     *
     * @return @throws TagAndTriggerException
     */
    private boolean sendPromotion() throws TagAndTriggerException {
        boolean result = true;
        String enviarPromo = event[Constants.COLUMN_VALIDATE_SEND_CASH].toString();

        if ((event[Constants.COLUMN_VALIDATE_SEND_SMS].toString().equals(Constants.SEND_SMS))
                && (enviarPromo.equals(Constants.NOT_SEND_CASH))
                && (event[Constants.COLUMN_ADD_REGISTER].toString().equals(Constants.NOT_ADD_REGISTER))
                && (event[Constants.COLUMN_VALIDATE_SUBSCRIBER].toString().equals(Constants.NOT_VALIDATE_SUBSCRIBER))
                && (event[Constants.COLUMN_VALIDATE_ON_FLY].toString().equals(Constants.NOT_VALIDATE_ON_THE_FLY))) {
            validatePreviousMessage();
        }

        if (enviarPromo.equals(Constants.SEND_CASH)) {
            if (validateOnTheFly()) {
                try {
                    if (!receivedCashSuscriber(this.msisdn)) {
                        result = sendCash();
                    } else {
                        result = false;
                        this.codeResponse = Integer
                                .toString(Constants.CODE_ERROR_SEND_PROMOTION);
                        this.messageResponse = Constants.MESSAGE_ERROR_SEND_PROMOTION;
                        this.insertLogs(
                                Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                        .toString()), null,
                                "Subscriber has on the Fly value", Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                    }
                } catch (Exception e1) {
                    result = false;
                    this.codeResponse = Integer
                            .toString(Constants.CODE_ERROR_SEND_PROMOTION);
                    this.messageResponse = Constants.MESSAGE_ERROR_SEND_PROMOTION;
                    this.insertLogs(
                            Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                    .toString()), null, "ON_THE_FLY_SERVICE: "
                            + e1,
                            Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);

                }
            } else {
                result = sendCash();
            }
        }

        return result;
    }

    private boolean validateOnTheFly() throws TagAndTriggerException {
        boolean validacion;

        switch (event[Constants.COLUMN_VALIDATE_ON_FLY].toString()) {
            case Constants.ON_THE_FLY_ACTIVE:
                validacion = true;
                break;

            case Constants.ON_THE_FLY_INACTIVE:
                validacion = false;
                break;

            default:
                this.insertLogs(
                        Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                .toString()), null,
                        Constants.MESSAGE_THE_FLY_EXISTS, Constants.ERROR, amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                validacion = true;

            /*throw new TagAndTriggerException(
             Constants.CODE_ERROR_ON_THE_FLY_EXISTS,
             Constants.MESSAGE_THE_FLY_EXISTS);*/
        }

        return validacion;
    }

    private boolean sendCash() throws TagAndTriggerException {
        boolean resultCash = true;
        validatePreviousMessage();
        MobiquityAdapterFacade mobiquityfacade = new MobiquityAdapterFacade(this.transactionID, this.msisdn);
        String pin = this.configuration[Constants.COLUMN_PIN].toString();
        String pdv = this.configuration[Constants.COLUMN_MSISDN_PDV].toString();
        String amount = this.configuration[Constants.COLUMN_AMOUNT].toString();
        String formattedAmount = String.format(Locale.US, "%.2f", this.configuration[Constants.COLUMN_AMOUNT]);
        
        long configurationId = Long
                .valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                        .toString());

        String CashInResult;
        try {
            CashInResult = mobiquityfacade.executeCashIn(pdv, this.msisdn,
                    formattedAmount, pin);
            String message = Constants.EMPTY;
            String[] cashIn = CashInResult.split(",");
            int codeCashInResult = Integer.parseInt(cashIn[0]);
            String messageCashInResult = cashIn[1];
            int cashInResult = extractCashInResult();
            if (codeCashInResult == cashInResult) {
                message = this.configuration[Constants.COLUMN_FINAL_MESSAGE]
                        .toString();
                insertSubscriberPromotion();
                this.insertLogs(configurationId, "MOBIQUITY_CASHIN:"
                        .concat(Integer.toString(codeCashInResult) + ":"
                                + messageCashInResult), Constants.MESSAGE_OK,
                        Constants.OK, this.amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);

            } else {
                checkError(codeCashInResult, messageCashInResult);
                message = this.configuration[Constants.COLUMN_ERROR_MESSAGE]
                        .toString();
                resultCash = false;
            }
            validateNotificationSuccess(message);
        } catch (hn.com.tigo.josm.orchestrator.adapter.mobiquity.AdapterException_Exception e) {
            this.insertLogs(configurationId, null, "MOBIQUITY_CASHIN:"
                    + e.getFaultInfo().getMessage(), Constants.ERROR, this.amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
        } catch (NullPointerException np) {
            this.insertLogs(configurationId, null, "MOBIQUITY_CASHIN:"
                    + np.getMessage(), Constants.ERROR, this.amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
        }

        return resultCash;
    }

    private boolean receivedCashSuscriber(String msisdn) throws TagAndTriggerException {
        OnTheFlyServiceFacade onTheFlyService = new OnTheFlyServiceFacade(this.transactionID);
        
        return onTheFlyService.OnTheFlyServiceConsumer(msisdn,
                Long.toString(Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                .toString())),
                Long.toString(Long.valueOf(this.configuration[Constants.COLUMN_PRODUCT_ID]
                                .toString())));
    }

    /**
     *
     * @param codeCashInResult
     * @throws TagAndTriggerException
     */
    private void checkError(final int codeCashInResult,
            final String messageCashInResult) throws TagAndTriggerException {
        try {
            Object[] error = dbMethods.extractMoquityError(codeCashInResult);
            if (error == null) {
                //this.codeResponse = Integer.toString(Constants.CODE_ERROR_MOBIQUITY_ERROR);
                this.codeResponse = Integer.toString(codeCashInResult);
                //this.messageResponse = Constants.MESSAGE_INVALID_MOBIQUITY_ERROR;
                this.messageResponse = messageCashInResult;

                this.insertLogs(
                        Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                .toString()), messageCashInResult,
                        Constants.MESSAGE_INVALID_MOBIQUITY_ERROR, Constants.ERROR, this.amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);

            } else {
                String generalError = error[Constants.COLUMN_MOBIQUITY_ERROR_GENERAL_ERROR]
                        .toString();
                String configurationError = error[Constants.COLUMN_MOBIQUITY_ERROR_CONFIGURATION_ERROR]
                        .toString();
                if (generalError.equals(Constants.GENERAL_ERROR)) {
                    inactivateServiceTT();
                    this.insertLogs(
                            Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                    .toString()), messageCashInResult,
                            Constants.MESSAGE_GENERAL_ERROR, Constants.ERROR, this.amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                    String messageNotification = extractMessageErrorGeneral();
                    if (!messageNotification.equals(Constants.EMPTY)) {
                        sendNotificationError(messageNotification);
                    }
                }
                if (configurationError.equals(Constants.CONFIGURATION_ERROR)) {
                    inactivateConfiguration();
                    this.insertLogs(
                            Long.valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                                    .toString()), messageCashInResult,
                            Constants.MESSAGE_CONFIGURATION_ERROR, Constants.ERROR, this.amount,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
                    String messageNotification = extractMessageErrorConfiguration();
                    if (!messageNotification.equals(Constants.EMPTY)) {
                        sendNotificationError(messageNotification);
                    }
                }
                //this.codeResponse = Integer.toString(Constants.CODE_ERROR_MOBIQUITY_ERROR);
                this.codeResponse = (String) error[Constants.COLUMN_MOBIQUITY_ERROR_ID];
                Integer.toString(Constants.CODE_ERROR_MOBIQUITY_ERROR);
                this.messageResponse = (String) error[Constants.COLUMN_MOBIQUITY_ERROR_DESCRIPTION];
            }

        } catch (Exception e) {
            this.codeResponse = Integer.toString(codeCashInResult);
            this.messageResponse = messageCashInResult != null ? messageCashInResult : "Error procesando peticion";
        }
    }

    private void sendNotificationError(final String message) {
        HashMap<Integer, String> notificationNumbers = new HashMap<>();
        notificationNumbers = dbMethods.extractNotificationErrorMessage();
        if (notificationNumbers != null) {
            for (int i = 0; i < notificationNumbers.size(); i++) {
                sendSMS(notificationNumbers.get(i), message);
            }
        }

    }

    private String extractMessageErrorConfiguration() {
        return dbMethods.extractMessageErrorConfiguration();
    }

    private String extractMessageErrorGeneral() {
        return dbMethods.extractMessageErrorGeneral();
    }

    /**
     *
     */
    private void inactivateServiceTT() {
        dbMethods.updateServiceTT();
    }

    /**
     *
     */
    private void inactivateConfiguration() {
        long idConfig = Long
                .valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                        .toString());
        dbMethods.updateConfiguration(idConfig);
    }

    /**
     *
     */
    private void insertSubscriberPromotion() {
        dbMethods.insertSubscriberPromotion(Long.valueOf(msisdn), Long
                .valueOf(this.configuration[Constants.COLUMN_CONFIGURATION_ID]
                        .toString()));
    }

    /**
     * Validate if NOTIFICATION_SUCCESS is Active to send a SMS to subscriber
     *
     * @param message
     */
    private void validateNotificationSuccess(final String message) {
        String notification = dbMethods.extractNotificationSuccess();
        /*
         if (notification.equals(Constants.NOTIFICATION_SUCESS)) {
         sendSMS(this.msisdn, message);
         }
         */
        if (message != null && !message.equals(Constants.EMPTY)
                && !message.equals(String.valueOf(Constants.ZERO))) {
            if (notification.equals(Constants.NOTIFICATION_SUCESS)) {
                sendSMS(this.msisdn, message);
            }
        }

    }

    /**
     *
     * @return @throws TagAndTriggerException
     */
    private String subscriberNotFoundParameter() throws TagAndTriggerException {
        String param = dbMethods.subscriberNotFoundParameter();
        if (param.equals(Constants.MESSAGE_INVALID_SUBSCRIBER_NOT_FOUND)) {

            this.insertLogs(Constants.CODE_ERROR_SUBSCRIBER_NOT_FOUND, Constants.EMPTY,
                    Constants.MESSAGE_INVALID_SUBSCRIBER_NOT_FOUND, Constants.ERROR, this.amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);

        }
        return param;
    }

    /**
     *
     * @return @throws TagAndTriggerException
     */
    private int extractCashInResult() throws TagAndTriggerException {
        String result = dbMethods.extractCashInResult();
        if (result.equals(Constants.MESSAGE_INVALID_CASH_IN_RESULT)) {
            this.insertLogs(Constants.ZERO, Constants.EMPTY,
                    Constants.MESSAGE_INVALID_CASH_IN_RESULT, Constants.ERROR, this.amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
        }
        return Integer.parseInt(result);
    }

    /**
     * Extract the related configuration of the productID
     *
     * @throws TagAndTriggerException
     */
    private void extractConfiguration() throws TagAndTriggerException {
        this.configuration = dbMethods.extractConfiguration(Long
                .valueOf(this.productId));
        if (this.configuration == null) {
            this.insertLogs(Constants.ZERO, Constants.EMPTY,
                    Constants.MESSAGE_CONFIGURATION_NOT_EXISTS, Constants.ERROR, this.amount ,transactionID, tagAndTriggerRequestType.getTransactionID(),Integer.parseInt(tagAndTriggerRequestType.getChannelID()),requestJson, this.pdvTT);
        }
    }

    /**
     * Method to send a SMS
     *
     * @param msisdn Subscriber to send SMS
     * @param message Message to send via SMS
     */
    private void sendSMS(final String msisdn, final String message) {
        try {
            if ((message != null) && (!message.equals(Constants.EMPTY))
                    && (!message.equals(String.valueOf(Constants.ZERO))) && (!message.equals("0"))) {
                
                try {
                    KannelAdapterFacade kannelfacade = new KannelAdapterFacade(this.transactionID);
                    kannelfacade.kannelAdapterConsumer(msisdn, message);
                } catch (TagAndTriggerException ex) {
                    Logger.getLogger(TagAndTriggerMethods.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

        } catch (AdapterException_Exception e) {
            System.out.println(e.getLocalizedMessage());
        }
    }

    private void insertLogs(final long configurationId,
            final String mobiquityResult, final String finalResult,
            final String state,final Double amount ,final String transIdResponse, final String transIdRequest, final int channelId, final String jsonRequest, final String pdv ) {
    	dbMethods.insertTagTriggerLog(Long.valueOf(this.msisdn),
                Long.valueOf(this.productId), configurationId, mobiquityResult,
                finalResult, state,amount, serviceType, transIdResponse,  transIdRequest,  channelId, jsonRequest,tagAndTriggerRequestType.getParameters(), pdv  );
    }

    /**
     * Replace the TOKEN < MSISDN > into field string
     *
     * @param string Query to use
     * @param param Msisdn to replace into the query(if apply)
     * @return
     */
    /*private String replaceParam(final String string, final String param) {
     String result = string;
     result = result.replaceAll("<MSISDN>", param);
     return result;
     }*/
    /**
     *
     * @param code Code of operation
     * @param message User message
     * @param transactionId ID of the operation
     * @return
     */
    private TagAndTriggerResponseType createResponse(final String code,
            final String message, final String transactionId) {
        TagAndTriggerResponseType response = new TagAndTriggerResponseType();
        response.setCode(code);
        response.setMessage(message);
        response.setTransactionId(transactionId);
        return response;
    }
}
