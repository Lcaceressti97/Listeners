/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.money.tag.trigger.service;

import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;
import hn.com.tigo.money.service.dto.ParameterType;
import hn.com.tigo.money.service.dto.TagAndTriggerResponseType;
import hn.com.tigo.money.service.dto.TagAndTriggerRequestType;
import hn.tigo.money.tag.trigger.util.GetProperties;
import hn.tigo.money.tag.trigger.util.TagAndTriggerContext;
import hn.tigo.money.tag.trigger.util.ValidationType;
import weblogic.javaee.TransactionTimeoutSeconds;
import hn.tigo.money.tag.trigger.util.Constants;

import javax.annotation.Resource;
import javax.ejb.SessionContext;

import org.slf4j.LoggerFactory;

import javax.ejb.Asynchronous;
import javax.ejb.Stateless;

import org.slf4j.Logger;

import java.util.List;
import java.util.UUID;

/**
 *
 * @author pgaldamez
 */
@Stateless
@TransactionTimeoutSeconds(65)
public class TagAndTriggerDriver {
    private static final Logger log = LoggerFactory.getLogger(TagAndTriggerDriver.class);
    
    @Resource
    private SessionContext ctx;
    

    @Asynchronous
    public void executeAsync(TagAndTriggerRequestType request, String uuid) {
        execute(request,uuid);
    }
    
    public TagAndTriggerResponseType execute(TagAndTriggerRequestType request, boolean async, String uuid) {
        TagAndTriggerResponseType response;
        try {
            if (async) {
                ctx.getBusinessObject(TagAndTriggerDriver.class).executeAsync(request,uuid);
                response = TagAndTriggerContext.getGenericResponse(Constants.ZERO, Constants.OK + " - Operacion en proceso.", uuid);
            } else {
                response = execute(request, uuid);
            }
        } catch (Exception ex) {
            response = TagAndTriggerContext.getGenericResponse(Constants.CODE_ERROR_CONEXION_SERVICE, "Session Context - En este momento no se puede procesar tu solicitud.", uuid);
        }

        return response;
    }
    
    private TagAndTriggerResponseType execute(TagAndTriggerRequestType request, String uuid) {
        TagAndTriggerResponseType response = null;

        try {
            isValidRequest(request);
            log.info("send request: \n"+request.toString());

            TagAndTriggerMethods service = new TagAndTriggerMethods(request, uuid);
            response = service.execute();
        } catch (TagAndTriggerException ex) {
            response = new TagAndTriggerResponseType();
            response.setCode(String.valueOf(ex.getErrorCode()));
            response.setMessage(ex.getMessage());
            response.setTransactionId(uuid);
        } catch (Exception ex) {
            response = new TagAndTriggerResponseType();
            response.setCode("-1");
            response.setMessage("La solicitud no ha podido ser procesada");
            response.setTransactionId(uuid);
        }
        return response;
    }
    
    /**
     * Verify if the request is a valid one
     *
     * @param request fields sends by webservice
     */
    private void isValidRequest(final TagAndTriggerRequestType request)
            throws TagAndTriggerException {
        validateParameter(Constants.PARAM_TRANSACTIONID,
                request.getTransactionID(), ValidationType.TRANSACTIONID, true);

        validateParameter(Constants.PARAM_CHANNELID, request.getChannelID(),
                ValidationType.CHANNELID, true);

        validateParameter(Constants.PARAM_SUBSCRIBERID,
                request.getSubscriberID(), ValidationType.NUMERIC, true);

        validateParameter(Constants.PARAM_PRODUCTID, request.getProductID(),
                ValidationType.NUMERIC, true);
        
        if (request.getAmount()!=null && !request.getAmount().isEmpty()){
        	validateParameter(Constants.PARAM_AMOUNT, request.getAmount(),
                    ValidationType.NUMBER, false);
        }
        
        if (request.getParameters()!=null && request.getParameters().getParameter()!=null){
        	List<ParameterType> paramemterRequest = request.getParameters().getParameter();
        	for (ParameterType parameterType : paramemterRequest) {
        		if (!parameterType.getName().matches(ValidationType.PARAM_NAME.getValidationExpression())){
        		 throw new TagAndTriggerException(Constants.CODE_ERROR_PARAMETERS,
                         String.format(GetProperties.getProperty("message.error.name.param"), parameterType.getName()));
        		}
        		if (!parameterType.getValue().matches(ValidationType.PARAM_VALUE.getValidationExpression())){
           		 throw new TagAndTriggerException(Constants.CODE_ERROR_PARAMETERS,
                            String.format(GetProperties.getProperty("message.error.value.param"), parameterType.getValue()));
           		}
			}
        }
        
       
        
    }

    /**
     *
     * @param param
     * @param validation
     * @param required
     */
    private void validateParameter(final String paramName,
            final String paramValue, final ValidationType validation,
            final boolean required) throws TagAndTriggerException {

        if (required && paramValue == null) {
            throw new TagAndTriggerException(Constants.CODE_ERROR_PARAMETERS,
                    String.format(GetProperties.getProperty("message.error.missing.param"), paramName));
        }

        if (required && paramValue.isEmpty()) {
            throw new TagAndTriggerException(Constants.CODE_ERROR_PARAMETERS,
                    String.format(GetProperties.getProperty("message.error.invalid.param"), paramName));
        }
        if (paramValue != null
                && !paramValue.matches(validation.getValidationExpression())) {
            throw new TagAndTriggerException(Constants.CODE_ERROR_PARAMETERS,
                    String.format(GetProperties.getProperty("message.error.invalid.param"), paramName));
        }

        if (paramName == null ? Constants.PARAM_SUBSCRIBERID == null : paramName.equals(Constants.PARAM_SUBSCRIBERID)) {
            if (paramValue != null && paramValue.length() != Constants.LENGTH_SUBSCRIBER) {
                throw new TagAndTriggerException(Constants.CODE_ERROR_PARAMETERS,
                        String.format(GetProperties.getProperty("message.error.invalid.param"), paramName));
            }
        }
    }
    

    private void printXMLRequest(TagAndTriggerRequestType request) {
        try {
            /*JAXBContext context = JAXBContext.newInstance(RootRequest.class);
             Marshaller marshaller = context.createMarshaller();
             marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
             RootRequest root = new RootRequest();
             root.setReq(request);

             System.out.println("\n");
             System.out.println("*****Printing Request*****");
             marshaller.marshal(root, System.out);*/
        } catch (Exception e) {
            //System.out.println(e.getMessage());
        }
    }

    private void printXMLResponse(TagAndTriggerResponseType response) {
        try {
            /*JAXBContext context = JAXBContext.newInstance(RootResponse.class);
             Marshaller marshaller = context.createMarshaller();
             marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
             RootResponse root = new RootResponse();
             root.setResp(response);
             System.out.println("\n");
             System.out.println("*****Printing Response*****");
             marshaller.marshal(root, System.out);*/
        } catch (Exception e) {
            //System.out.println(e.getMessage());
        }
    }
}
