/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.tigo.money.tag.trigger.util;

import hn.com.tigo.money.service.dto.TagAndTriggerResponseType;
import hn.tigo.money.tag.trigger.service.TagAndTriggerDriver;

import java.util.UUID;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author pgaldamez
 */
public class TagAndTriggerContext {
    private static String appName = "";
    private static final Logger log = LoggerFactory.getLogger(TagAndTriggerContext.class);
    
    public static TagAndTriggerDriver getDriver(){
        Context ic = null;
        TagAndTriggerDriver sctxLookup = null;
        try {
            ic = new InitialContext();
            String key = "java:global." + getAppName() 
                       + "." + TagAndTriggerDriver.class.getSimpleName() + "!" +
                        TagAndTriggerDriver.class.getName();
            key = String.format(key, TagAndTriggerDriver.class.getName());
            sctxLookup = (TagAndTriggerDriver) ic.lookup(key);
        } catch (Exception ex) {
            log.error(ex.getLocalizedMessage(), ex);
        } finally {
            if (ic != null) {
                try {
                    ic.close();
                } catch (NamingException ex) {
                    log.error(ex.getLocalizedMessage(), ex);
                }
            }
        }
        return sctxLookup;
    }
    
    public static String getAppName() {
        Context ctx = null;
        try {
            if (appName.isEmpty()) {
                ctx = new InitialContext();
                appName = (String) ctx.lookup("java:app/AppName");
            }
        } catch (Exception ex) {

        } finally {
            if (ctx != null){
                try {
                    ctx.close();
                } catch (NamingException ex) {
                    
                }
            }
        }
        return appName;
    }   
    
    public static TagAndTriggerResponseType getGenericResponse(int code, String message, String uuid){
        TagAndTriggerResponseType response = new TagAndTriggerResponseType();
        response.setCode(String.valueOf(code));
        response.setMessage(message);
        response.setTransactionId(uuid);
        return response;
    }
}
