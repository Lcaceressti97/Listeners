package hn.tigo.money.tag.trigger.util;

import hn.com.tigo.digital.josm.adapter.getclientinfo.GetClientInfoTaskService;
import hn.com.tigo.josm.adapter.tagtrigger.rulesengine.RulesTriggerExecuterTaskService;
import hn.com.tigo.josm.daemon.tagandtrigger.TagAndTriggerOnTheFlyTaskService;
import hn.com.tigo.josm.orchestrator.adapter.kannel.KannelSendSMSTaskService;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityCashInTaskService;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityCusRegTaskService;
import hn.com.tigo.josm.orchestrator.adapter.tigoapi.TigoApiQueryTaskService;
import java.net.URL;

import javax.xml.ws.Service;

import org.apache.log4j.Logger;

public class FactoryServices {

    private static final Logger log = Logger.getLogger(FactoryServices.class);
    //private static final Map<String, Object> map = new HashMap<>();
    private static DataBaseMethods dbMethods;

    @SuppressWarnings("unchecked")
    public static Object getInstance(Class template) {
        Object service = null;
        
        try {
            //if (!map.containsKey(template.getSimpleName())) {
            final URL endpoint = new URL(getEndpoint(template.getSimpleName()));
            service = template.asSubclass(Service.class).getConstructor(URL.class).newInstance(endpoint);
            /*    map.put(template.getSimpleName(), service);
            } else {
                final URL endpoint = new URL(getEndpoint(template.getSimpleName()));
                service = template.asSubclass(Service.class).getConstructor(URL.class).newInstance(endpoint);
            }*/
        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
        }
        return service;
    }
    
    public static String getEndpoint(String className){
        if (className.equalsIgnoreCase(GetClientInfoTaskService.class.getSimpleName())) {
            return GetProperties.getProperty(Constants.AS400);
        } else if (className.equalsIgnoreCase(KannelSendSMSTaskService.class.getSimpleName())) {
            return GetProperties.getProperty(Constants.KANNEL);
        } else if (className.equalsIgnoreCase(MobiquityCashInTaskService.class.getSimpleName())) {
            return GetProperties.getProperty(Constants.MOBIQUITY_CASH_IN);
        } else if (className.equalsIgnoreCase(MobiquityCusRegTaskService.class.getSimpleName())) {
            return GetProperties.getProperty(Constants.MOBIQUITY_CUS_REG);
        } else if (className.equalsIgnoreCase(TagAndTriggerOnTheFlyTaskService.class.getSimpleName())) {
            return GetProperties.getProperty(Constants.ON_THE_FLY);
        } else if (className.equalsIgnoreCase(RulesTriggerExecuterTaskService.class.getSimpleName())) {
            return GetProperties.getProperty(Constants.RULE_TRIGGER_EXECUTER);
        } else if (className.equalsIgnoreCase(TigoApiQueryTaskService.class.getSimpleName())) {
            return GetProperties.getProperty(Constants.TIGOAPI);
        }
        
        return "";
    }

    public static String endPointService(String simpleName) {
        dbMethods = new DataBaseMethods();
        return dbMethods.extractEndPointServices(simpleName);
    }

}
