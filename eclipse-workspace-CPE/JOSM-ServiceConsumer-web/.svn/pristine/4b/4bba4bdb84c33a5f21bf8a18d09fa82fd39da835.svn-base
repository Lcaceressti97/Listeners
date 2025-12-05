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
 *
 * Converts the value of the xhtml list to an object and to a string when
 * needed.
 *
 * @author Saul Villasenor
 * @version 1.0
 * @since 19/05/2016 15:26:15
 *
 */
@FacesConverter("policyConverter")
public class PolicyConverter implements Converter {

    /**
     * Gets the object.
     *
     * @param fc the current context
     * @param uic the UI component
     * @return the object
     */
    @Override
    public Object getAsObject(final FacesContext fc, final UIComponent uic, final String val) {
        if (val != null && val.trim().length() > 0) {
            try {

                final PolicyInstanceBean service = (PolicyInstanceBean) fc.getApplication().evaluateExpressionGet(fc,
                        "#{policyInstanceBean}", PolicyInstanceBean.class);
                if (service != null) {
                    return service.getPolicyMap().get(val);
                } else {
                    return null;
                }

            } catch (NumberFormatException e) {
                throw new ConverterException(new FacesMessage(FacesMessage.SEVERITY_ERROR, "Conversion Error",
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
    public String getAsString(final FacesContext fc, final UIComponent uic, final Object obj1) {
        if (obj1 != null) {
            return String.valueOf(((PolicyDetail) obj1).getIdPolicy());
        } else {
            return null;
        }
    }
}
