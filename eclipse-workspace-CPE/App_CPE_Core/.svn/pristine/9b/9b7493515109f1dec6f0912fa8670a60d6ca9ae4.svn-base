package hn.com.tigo.ocep.common.converter.pipe;

import hn.com.tigo.ocep.exception.NotificationEngineException;

import java.util.regex.Pattern;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public abstract class PipeConverter<T> {

    private static final Log LOGGER = LogFactory.getFactory().getInstance(PipeConverter.class);
    
    private static final String EMPTY_PIPE = "Pipe input is empty";
    
    private static final String MALFORMED_PIPE = "Pipe input is malformed";
    
    private Class<T> clazz;
    
    public T convert(final String pipeString) throws NotificationEngineException {
        LOGGER.info("Input pipe :: " + pipeString);
        if (pipeString == null || pipeString.length() < 1) {
            LOGGER.error(EMPTY_PIPE);
            throw new NotificationEngineException(EMPTY_PIPE);
        }
        
        T outputObject;
		try {
			outputObject = clazz.newInstance();
		} catch (InstantiationException | IllegalAccessException e) {
			 LOGGER.error(e.getMessage());
	         throw new NotificationEngineException(e.getMessage(), e);
		} 
        
        for (String param : pipeString.split(Pattern.quote("|"))) {

        	final String[] keyValue = param.split("=");
            
            if (keyValue.length <= 1){
            	LOGGER.error(MALFORMED_PIPE);
                throw new NotificationEngineException(MALFORMED_PIPE);
            } 
            appendAttribute(keyValue, outputObject);
        }
        return outputObject;
    }
    
    
    protected abstract void appendAttribute(final String[] keyValue, final T objectToConvert);
}
