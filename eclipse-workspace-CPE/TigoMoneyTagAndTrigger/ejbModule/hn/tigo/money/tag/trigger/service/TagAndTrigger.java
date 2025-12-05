package hn.tigo.money.tag.trigger.service;

import hn.com.tigo.money.service.dto.ParameterType;
import java.util.UUID;
import hn.com.tigo.money.service.dto.TagAndTriggerRequestType;
import hn.com.tigo.money.service.dto.TagAndTriggerResponseType;
import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;
import hn.tigo.money.tag.trigger.util.TagAndTriggerContext;
import javax.ejb.EJB;
import javax.jws.WebMethod;
import javax.jws.WebService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.ejb.Stateless;

import weblogic.javaee.TransactionTimeoutSeconds;

@WebService()
@Stateless(mappedName = "TagAndTrigger")
@TransactionTimeoutSeconds(70)
public class TagAndTrigger {
	
	private String uuid;

    @EJB
    private TagAndTriggerDriver driver;

    private static final Logger log = LoggerFactory.getLogger(TagAndTrigger.class);
    
    @WebMethod
    public TagAndTriggerResponseType execute(
            final TagAndTriggerRequestType request)
            throws TagAndTriggerException {
    	uuid = UUID.randomUUID().toString();
        TagAndTriggerResponseType response;
        try {
            if (driver == null) {
                driver = TagAndTriggerContext.getDriver();
                if (driver == null) {
                    driver = new TagAndTriggerDriver();
                }
            }
            boolean async = false;
            try {
                if (request.getParameters() != null) {
                    for (ParameterType p : request.getParameters().getParameter()) {
                        if (p.getName() != null && p.getName().equalsIgnoreCase("NOASYNC")) {
                            async = p.getValue() != null && p.getValue().equalsIgnoreCase("false");
                            break;
                        }
                    }
                }
            } catch (Exception ex) {

            }
            response = driver.execute(request, async, uuid);
        } catch (Exception ex) {        	
        	response = new TagAndTriggerResponseType();
            response.setCode("-1");
            response.setMessage("La solicitud no ha podido ser procesada");
            response.setTransactionId(uuid);            
        }
        return response;
    }
}
