package hn.tigo.money.tag.trigger.facade;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.ws.BindingProvider;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;
import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;
import hn.com.tigo.josm.orchestrator.adapter.kannel.AdapterException_Exception;
import hn.com.tigo.josm.orchestrator.adapter.kannel.KannelSendSMSTask;
import hn.com.tigo.josm.orchestrator.adapter.kannel.KannelSendSMSTaskService;
import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;
import hn.tigo.money.tag.trigger.util.Constants;
import hn.tigo.money.tag.trigger.util.DataBaseMethods;
import hn.tigo.money.tag.trigger.util.FactoryServices;
import hn.tigo.money.tag.trigger.util.RootKannelRequest;
import hn.tigo.money.tag.trigger.util.RootKannelResponse;

public class KannelAdapterFacade {

    /**
     * Attribute that determine the transactionId field.
     */
    private final String transactionId;
    /**
     * Attribute that determine the msisdn field.
     */
    private String msisdn;
    /**
     * Attribute that determine the message field.
     */
    private String message;
    /**
     * Attribute that determine the dbMehods.
     */
    private final DataBaseMethods dbMethods;
    private static final int TIME_IN_MILLIS_REQUEST_TIMEOUT = 5000;
    private static final int TIME_IN_MILLIS_CONNECT_TIMEOUT = 3000;

    public KannelAdapterFacade(final String transactionId) throws TagAndTriggerException {
        this.transactionId = transactionId;
        this.dbMethods = new DataBaseMethods();
        /*try {       
            this._service = (KannelSendSMSTaskService) FactoryServices.getInstance(KannelSendSMSTaskService.class);
            //this._service = new KannelSendSMSTaskService(dbMethods.extractEndPointKannel());
            if (this._service == null) {
                this._service = new KannelSendSMSTaskService(new URL(
                        GetProperties.getProperty(Constants.KANNEL)));
            }

        } catch (MalformedURLException e) {
            throw new TagAndTriggerException(
                    Constants.CODE_ERROR_CONEXION_SERVICE,
                    "MOBIQUITY_ADAPTER: ".concat(e.getMessage()));
        }
        this._port = this._service.getKannelSendSMSTaskPort();*/
    }

    public void kannelAdapterConsumer(final String msisdn, final String message) throws AdapterException_Exception {
    
        KannelSendSMSTask _port = null;
        KannelSendSMSTaskService _service;
        
        try {
            _service = new KannelSendSMSTaskService();
            _port = _service.getKannelSendSMSTaskPort();
            this.msisdn = msisdn;
            this.message = message;
            
            ((BindingProvider) _port).getRequestContext().put("javax.xml.ws.service.endpoint.address", FactoryServices.getEndpoint(KannelSendSMSTaskService.class.getSimpleName()));
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.connect.timeout", TIME_IN_MILLIS_CONNECT_TIMEOUT);
            ((BindingProvider) _port).getRequestContext().put("com.sun.xml.ws.request.timeout", TIME_IN_MILLIS_REQUEST_TIMEOUT);

            _port.executeTask(createRequest());
        } catch (Exception ex) {

        } finally {
            if (_port != null) {
                try {
                    ((com.sun.xml.ws.Closeable) _port).close();
                } catch (Exception ex) {

                }
            }
        }
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private TaskRequestType createRequest() {
        TaskRequestType request = new TaskRequestType();
        request.setTransactionId(this.transactionId);

        ParameterType paramFROM = new ParameterType();
        paramFROM.setName(Constants.FROM);
        //paramFROM.setValue(Constants.FROM_VALUE);
        paramFROM.setValue(dbMethods.extractFromValueKannelAdapter());

        ParameterType paramTO = new ParameterType();
        paramTO.setName(Constants.TO);
        paramTO.setValue(Constants.PREFIX_504.concat(this.msisdn));

        ParameterType paramMESSAGE = new ParameterType();
        paramMESSAGE.setName(Constants.MESSAGE);
        paramMESSAGE.setValue(this.message);

        ParameterArray array = new ParameterArray();
        array.getParameter().add(paramFROM);
        array.getParameter().add(paramTO);
        array.getParameter().add(paramMESSAGE);

        request.setParameters(array);
        return request;
    }

    private void printXMLRequest(TaskRequestType request) {
        try {
            JAXBContext context = JAXBContext.newInstance(RootKannelRequest.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            RootKannelRequest root = new RootKannelRequest();
            root.setReq(request);

            System.out.println("\n");
            System.out.println("*****Printing Request*****");
            marshaller.marshal(root, System.out);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void printXMLResponse(TaskResponseType response) {
        try {
            JAXBContext context = JAXBContext.newInstance(RootKannelResponse.class);
            Marshaller marshaller = context.createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            RootKannelResponse root = new RootKannelResponse();
            root.setRes(response);

            System.out.println("\n");
            System.out.println("*****Printing Response*****");
            marshaller.marshal(root, System.out);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
