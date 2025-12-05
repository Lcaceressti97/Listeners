/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.service.consumer.utils;

import hn.com.tigo.component.policypageresponse.v1.PolicyDetail;
import hn.com.tigo.josm.service.consumer.bean.PolicyInstanceBean;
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
 * @author Gary Gonzales
 * @version 1.0
 * @since 24/05/2016 08:19:16
 *
 */
@FacesConverter("policyInstanceUConverter")
public class PolicyInstanceUConverter implements Converter {

    /**
     * Gets the object.
     *
     * @param fc the current context
     * @param uic the UI component
     * @param value the String value of the list.
     * @return the object
     */
    @Override
    public Object getAsObject(
            final FacesContext fc,
            final UIComponent uic,
            final String value) {
        if (value != null && value.trim().length() > 0) {
            try {

                final PolicyInstanceBean service
                        = (PolicyInstanceBean) fc.getApplication()
                        .evaluateExpressionGet(fc, "#{policyInstanceBean}",
                                PolicyInstanceBean.class);
                if (service != null) {
                    return service.getPolicyMap().get(value);
                } else {
                    return null;
                }

            } catch (NumberFormatException e) {
                throw new ConverterException(
                        new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                "Conversion Error",
                                "Not a valid product."));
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
     * @return the String
     */
    @Override
    public String getAsString(
            final FacesContext fc,
            final UIComponent uic,
            final Object polObject) {
        if (polObject != null) {
            return String.valueOf(((PolicyDetail) polObject).getIdPolicy());
        } else {
            return null;
        }
    }
}
