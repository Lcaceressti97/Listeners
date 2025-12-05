package com.huawei.oss.webservice.bss.services;

import com.huawei.crm.bss.basetype.ResponseHeader;

import hn.com.tigo.ne.common.converter.PipeConverterForCBS;
import hn.com.tigo.ne.common.handler.app.NEStreamSourceCRMCBS;
//import hn.com.tigo.ne.common.util.NEConstant;
import hn.com.tigo.ocep.event.CBSOcepEvent;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

import javax.xml.bind.annotation.XmlSeeAlso;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

@WebService(name = "CRMForBSSPortType", targetNamespace = "http://oss.huawei.com/webservice/bss/services",
            serviceName = "CRMForBSS", portName = "CRMForBSSSOAP11port_http",
            wsdlLocation = "/META-INF/CRMForBSS.wsdl")
@SOAPBinding(parameterStyle = SOAPBinding.ParameterStyle.BARE)
@XmlSeeAlso({ ObjectFactory.class, com.huawei.crm.bss.basetype.ObjectFactory.class })
public class CRMForBSSPortTypeImpl extends NEStreamSourceCRMCBS {
        
    public CRMForBSSPortTypeImpl() {
    }
    
    private static final Log LOGGER = LogFactory.getFactory().getInstance(CRMForBSSPortTypeImpl.class);
    
    @WebResult(name = "ChangeSubscriberStatusResult", partName = "part1",
               targetNamespace = "http://oss.huawei.com/webservice/bss/services")
    @WebMethod(operationName = "ChangeSubscriberStatus", action = "ChangeSubscriberStatus")
    public ChangeSubscriberStatusResult changeSubscriberStatus(@WebParam(name = "ChangeSubscriberStatusRequest",
                                                                         partName = "part1",
                                                                         targetNamespace =
                                                                         "http://oss.huawei.com/webservice/bss/services")
                                                               ChangeSubscriberStatusRequest part1) {
        return null;
    }

    @WebResult(name = "ActiveSubscriberResult", partName = "part1",
               targetNamespace = "http://oss.huawei.com/webservice/bss/services")
    @WebMethod(operationName = "ActiveSubscriber", action = "ActiveSubscriber")
    public ActiveSubscriberResult activeSubscriber(@WebParam(name = "ActiveSubscriberRequest", partName = "part1",
                                                             targetNamespace =
                                                             "http://oss.huawei.com/webservice/bss/services")
                                                   ActiveSubscriberRequest part1) {
        return null;
    }

    @WebResult(name = "ChangeOfferingStatusResult", partName = "part1",
               targetNamespace = "http://oss.huawei.com/webservice/bss/services")
    @WebMethod(operationName = "ChangeOfferingStatus", action = "ChargeOfferingStatus")
    public ChangeOfferingStatusResult changeOfferingStatus(@WebParam(name = "ChangeOfferingStatusRequest",
                                                                     partName = "part1",
                                                                     targetNamespace =
                                                                     "http://oss.huawei.com/webservice/bss/services")
                                                           ChangeOfferingStatusRequest part1) {
        return null;
    }

    @WebResult(name = "NotifyBulkLoadResult", partName = "part1",
               targetNamespace = "http://oss.huawei.com/webservice/bss/services")
    @WebMethod(operationName = "NotifyBulkLoadResult", action = "urn:#NotifyBulkLoadResult")
    public NotifyBulkLoadResult notifyBulkLoadResult(@WebParam(name = "NotifyBulkLoadRequest", partName = "part1",
                                                               targetNamespace =
                                                               "http://oss.huawei.com/webservice/bss/services")
                                                     NotifyBulkLoadRequest part1) {
        return null;
    }

    @WebResult(name = "ConsumptionLimitNotifyResult", partName = "part1",
               targetNamespace = "http://oss.huawei.com/webservice/bss/services")
    @WebMethod(operationName = "ConsumptionLimitNotify", action = "ConsumptionLimitNotify")
    public ConsumptionLimitNotifyResult consumptionLimitNotify(@WebParam(name = "ConsumptionLimitNotifyRequest",
                                                                         partName = "part1",
                                                                         targetNamespace =
                                                                         "http://oss.huawei.com/webservice/bss/services")
                                                               ConsumptionLimitNotifyRequest part1) {
        return null;
    }

    @WebResult(name = "CreditLimitNotifyResult", partName = "part1",
               targetNamespace = "http://oss.huawei.com/webservice/bss/services")
    @WebMethod(operationName = "CreditLimitNotify", action = "CreditLimitNotify")
    public CreditLimitNotifyResult creditLimitNotify(@WebParam(name = "CreditLimitNotifyRequest", partName = "part1",
                                                               targetNamespace =
                                                               "http://oss.huawei.com/webservice/bss/services")
                                                     CreditLimitNotifyRequest part1) {
        return null;
    }

    @WebResult(name = "CreditLimitSubscriberNotifyResult", partName = "part1",
               targetNamespace = "http://oss.huawei.com/webservice/bss/services")
    @WebMethod(operationName = "CreditLimitSubscriberNotify", action = "CreditLimitSubscriberNotify")
    public CreditLimitSubscriberNotifyResult creditLimitSubscriberNotify(@WebParam(name =
                                                                                   "CreditLimitSubscriberNotifyRequest",
                                                                                   partName = "part1",
                                                                                   targetNamespace =
                                                                                   "http://oss.huawei.com/webservice/bss/services")
                                                                         CreditLimitSubscriberNotifyRequest part1) {
        return null;
    }

    @WebResult(name = "TagTriggerResult", partName = "part1",
               targetNamespace = "http://oss.huawei.com/webservice/bss/services")
    @WebMethod(operationName = "TagTrigger", action = "TagTrigger")
    public TagTriggerResult tagTrigger(@WebParam(name = "TagTriggerRequest", partName = "part1",
                                                 targetNamespace = "http://oss.huawei.com/webservice/bss/services")
                                       TagTriggerRequest part1) {
        
        
        LOGGER.info("chain :: " +part1.getTagTrigger().getContent());
                                
        CBSOcepEvent event = PipeConverterForCBS.obtainCBSEvent(part1.getTagTrigger().getContent());
        ResponseHeader responseHeader = new ResponseHeader();
        
        if (event == null){
            responseHeader = new ResponseHeader();
            
            //todo: 500
            responseHeader.setRetCode("503");    
            responseHeader.setRetMsg("Format no valid, valid format is for example : 'Subscriber_Number=99999999|PrimaryOffering_Name=COS20XX|Notification_Type=New_Notification|Core_Balance=0.99' ");
        }else{
            streamSender.sendInsertEvent(event);
            responseHeader.setRetCode("0");    
            responseHeader.setRetMsg("OK");      
        }   
        TagTriggerResult tagTriggerResult = new TagTriggerResult();  
        tagTriggerResult.setResponseHeader(responseHeader);
        return tagTriggerResult;
    }
    /*
    public static void main(String[] args){
    obtainstem.out.println(PipeConverter.obteinCBSEvent("Recharge Notification request from CBS"));
    }
*/
}
