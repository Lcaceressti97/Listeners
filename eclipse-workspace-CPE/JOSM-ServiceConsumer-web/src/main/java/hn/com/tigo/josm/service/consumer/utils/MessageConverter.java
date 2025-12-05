/**
 * MessageConverter.java
 * hn.com.tigo.josm.service.consumer.utils
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.service.consumer.utils;

import hn.com.tigo.component.messagebundlepageresponse.v1.MessageBundleDetail;
import hn.com.tigo.josm.service.consumer.bean.ProductMessageBean;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.ConverterException;
import javax.faces.convert.FacesConverter;

/**
 * Converts the value of the xhtml list to an object and to a string when
 * needed.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 19/04/2016 08:39:32
 *
 */
@FacesConverter("messageConverter")
public class MessageConverter implements Converter {

    /**
     * Gets the object.
     *
     * @param fc the current context
     * @param uic the UI component
     * @param value the String value of the list.
     * @return the object
     */
    @Override
    public Object getAsObject(final FacesContext fc, final UIComponent uic, final String value) {
        if (value != null && value.trim().length() > 0) {
            try {

                final ProductMessageBean service = (ProductMessageBean) fc.getApplication().evaluateExpressionGet(
                        fc, "#{productMessageBean}", ProductMessageBean.class);
                if (service != null) {
                    return service.getMessages().get(Long.valueOf(value));
                } else {
                    return null;
                }

            } catch (NumberFormatException e) {
                throw new ConverterException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "Conversion Error", "Not a valid Message."));
            }
        } else {
            return null;
        }
    }

    /**
     * Gets the String representation of the object.
     *
     * @param fc the current context
     * @param uic the ui component
     * @param object the object
     * @return the String
     */
    @Override
    public String getAsString(final FacesContext fc, final UIComponent uic, final Object object) {
        if (object != null) {
            return String.valueOf(((MessageBundleDetail) object).getIdMessage());
        } else {
            return null;
        }
    }
}
