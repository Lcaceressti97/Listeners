package com.millicom.rm.web.converter;

import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.web.beans.handler.HandlerEntityValues;
import com.millicom.rm.web.util.FacesUtil;

/**
 * @author gquinones
 *
 */
@FacesConverter(value = "entityConverter")
public class EntityConverter implements Converter{
	
	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(EntityConverter.class);

	/* (non-Javadoc)
	 * @see javax.faces.convert.Converter#getAsObject(javax.faces.context.FacesContext, javax.faces.component.UIComponent, java.lang.String)
	 */
	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {	
		
		if(value == null || Constants.NO_SELECTION.equals(value)){
			return null;
		}
		
		String[] idValue = value.split("_", 2);
		
		EntityBase selected = null;
		
		if(idValue != null){
			Long id = Long.valueOf(idValue[0]);
			Object obj =  null;
			
			try {
				Class<?> cls = Class.forName(idValue[1],true,Thread.currentThread().getContextClassLoader());
				obj = cls.newInstance();
				
			} catch (Exception e) {
				logger.error("Class not found or Error instancing object "+idValue[1], e);
				return null;
			}
			
			HandlerEntityValues handlerEntityValues = (HandlerEntityValues)FacesUtil.getBean(HandlerEntityValues.class, "handlerEntityValues");
			
			List<? extends EntityBase> listValues = handlerEntityValues.getList(obj,id);
			
			if(listValues != null){
				for(EntityBase entity : listValues){			
					if(entity.getId().equals(id)){
						selected = entity;
						break;
					}
				}
			}
		}
		
		return selected;
	}

	/* (non-Javadoc)
	 * @see javax.faces.convert.Converter#getAsString(javax.faces.context.FacesContext, javax.faces.component.UIComponent, java.lang.Object)
	 */
	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		
		if(value == null || Constants.NO_SELECTION.equals(value)){
			return null;
		}
		
		EntityBase entity = (EntityBase) value;
		String idEntity = String.valueOf(entity.getId()) + "_" + entity.getClass().getName();
		
		return idEntity;
	}

}
