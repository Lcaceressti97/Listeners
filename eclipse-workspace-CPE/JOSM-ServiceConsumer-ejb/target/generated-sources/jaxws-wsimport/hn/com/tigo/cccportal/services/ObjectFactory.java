
package hn.com.tigo.cccportal.services;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the hn.com.tigo.cccportal.services package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _PersistLogResponse_QNAME = new QName("http://services.cccportal.tigo.com.hn/", "persistLogResponse");
    private final static QName _ActionsByTab_QNAME = new QName("http://services.cccportal.tigo.com.hn/", "actionsByTab");
    private final static QName _ValidateSessionResponse_QNAME = new QName("http://services.cccportal.tigo.com.hn/", "validateSessionResponse");
    private final static QName _ActionsByTabResponse_QNAME = new QName("http://services.cccportal.tigo.com.hn/", "actionsByTabResponse");
    private final static QName _PersistLog_QNAME = new QName("http://services.cccportal.tigo.com.hn/", "persistLog");
    private final static QName _ValidateSession_QNAME = new QName("http://services.cccportal.tigo.com.hn/", "validateSession");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: hn.com.tigo.cccportal.services
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link PersistLogResponse }
     * 
     */
    public PersistLogResponse createPersistLogResponse() {
        return new PersistLogResponse();
    }

    /**
     * Create an instance of {@link ValidateSessionResponse }
     * 
     */
    public ValidateSessionResponse createValidateSessionResponse() {
        return new ValidateSessionResponse();
    }

    /**
     * Create an instance of {@link PersistLog }
     * 
     */
    public PersistLog createPersistLog() {
        return new PersistLog();
    }

    /**
     * Create an instance of {@link ValidateSession }
     * 
     */
    public ValidateSession createValidateSession() {
        return new ValidateSession();
    }

    /**
     * Create an instance of {@link GeneralResponse }
     * 
     */
    public GeneralResponse createGeneralResponse() {
        return new GeneralResponse();
    }

    /**
     * Create an instance of {@link ActionsByTabResponse }
     * 
     */
    public ActionsByTabResponse createActionsByTabResponse() {
        return new ActionsByTabResponse();
    }

    /**
     * Create an instance of {@link ActionsByTab }
     * 
     */
    public ActionsByTab createActionsByTab() {
        return new ActionsByTab();
    }

    /**
     * Create an instance of {@link TabServiceResponse }
     * 
     */
    public TabServiceResponse createTabServiceResponse() {
        return new TabServiceResponse();
    }

    /**
     * Create an instance of {@link TabServiceDTO }
     * 
     */
    public TabServiceDTO createTabServiceDTO() {
        return new TabServiceDTO();
    }

    /**
     * Create an instance of {@link PersistLogResponse.Return }
     * 
     */
    public PersistLogResponse.Return createPersistLogResponseReturn() {
        return new PersistLogResponse.Return();
    }

    /**
     * Create an instance of {@link ValidateSessionResponse.Return }
     * 
     */
    public ValidateSessionResponse.Return createValidateSessionResponseReturn() {
        return new ValidateSessionResponse.Return();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PersistLogResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://services.cccportal.tigo.com.hn/", name = "persistLogResponse")
    public JAXBElement<PersistLogResponse> createPersistLogResponse(PersistLogResponse value) {
        return new JAXBElement<PersistLogResponse>(_PersistLogResponse_QNAME, PersistLogResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActionsByTab }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://services.cccportal.tigo.com.hn/", name = "actionsByTab")
    public JAXBElement<ActionsByTab> createActionsByTab(ActionsByTab value) {
        return new JAXBElement<ActionsByTab>(_ActionsByTab_QNAME, ActionsByTab.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ValidateSessionResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://services.cccportal.tigo.com.hn/", name = "validateSessionResponse")
    public JAXBElement<ValidateSessionResponse> createValidateSessionResponse(ValidateSessionResponse value) {
        return new JAXBElement<ValidateSessionResponse>(_ValidateSessionResponse_QNAME, ValidateSessionResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActionsByTabResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://services.cccportal.tigo.com.hn/", name = "actionsByTabResponse")
    public JAXBElement<ActionsByTabResponse> createActionsByTabResponse(ActionsByTabResponse value) {
        return new JAXBElement<ActionsByTabResponse>(_ActionsByTabResponse_QNAME, ActionsByTabResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link PersistLog }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://services.cccportal.tigo.com.hn/", name = "persistLog")
    public JAXBElement<PersistLog> createPersistLog(PersistLog value) {
        return new JAXBElement<PersistLog>(_PersistLog_QNAME, PersistLog.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ValidateSession }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://services.cccportal.tigo.com.hn/", name = "validateSession")
    public JAXBElement<ValidateSession> createValidateSession(ValidateSession value) {
        return new JAXBElement<ValidateSession>(_ValidateSession_QNAME, ValidateSession.class, null, value);
    }

}
