package hn.tigo.money.tag.trigger.util;

import hn.tigo.money.tag.trigger.util.Constants;
import hn.tigo.money.tag.trigger.util.ValidationType;

public enum ValidationType {
	
    NUMBER(ValidationType.CONSTANT_NUMBER, "Validation for numeric or decimal values"),

    /**
     * Constant that defines the code LGI_ERROR.
     */
    NUMERIC(ValidationType.CONSTANT_NUMERIC, "Validation for numeric values"),
    /**
     * Constant that defines the code UNKNOWN_ERROR.
     */
    DECIMAL(ValidationType.CONSTANT_DECIMAL, "Validation for decimal values"),
    /**
     * Constant that defines the code UNKNOWN_ERROR.
     */
    ALFANUMERIC(ValidationType.CONSTANT_ALFANUMERIC, "Validation for alfanumeric values"),
    /**
     * Constant that defines the code UNKNOWN_ERROR.
     */
    ALFANUMERIC_EXTENDED(ValidationType.CONSTANT_ALFANUMERIC_EXTENDED, "Validation for alfanumeric values with some special characters"),
    /**
     * Constant that defines alfanumeric all type.
     */
    ALFANUMERIC_ALL(ValidationType.CONSTANT_ALFANUMERIC_ALL, "Validation for alfanumeric values with any special characters"),
    /**
     * Attribute that determine BOOLEAN.
     */
    BOOLEAN(ValidationType.CONSTANT_BOOLEAN, "Validation for boolean values"),
    
    /** The param values. */
    PARAM_VALUE(ValidationType.CONSTANT_PARAM_VALUE, "Validation for param value parameters values"),
    
    /** The param names. */
    PARAM_NAME(ValidationType.CONSTANT_PARAM_NAME, "Validation for param name parameters values"),
    
    /** The param channelid. */
    CHANNELID(ValidationType.CONSTANT_CHANNEL_ID, "Validation for channel id value"),
    
    /** The param transactioid. */
    TRANSACTIONID(ValidationType.CONSTANT_TRANSACCTIONID, "Validation for transactionId value");
    /**
     * Constant that defines the code CONSTANT_NUMERIC.
     */
    private static final int CONSTANT_NUMERIC = 1;

    /**
     * Constant that defines the code CONSTANT_DECIMAL.
     */
    private static final int CONSTANT_DECIMAL = 2;

    /**
     * Constant that defines the code CONSTANT_DECIMAL.
     */
    private static final int CONSTANT_ALFANUMERIC = 3;

    /**
     * Constant that defines the code CONSTANT_DECIMAL.
     */
    private static final int CONSTANT_ALFANUMERIC_EXTENDED = 4;

    private static final int CONSTANT_ALFANUMERIC_ALL = 5;

    /**
     * Attribute that determine a Constant of CONSTANT_BOOLEAN.
     */
    private static final int CONSTANT_BOOLEAN = 6;
    
    private static final int CONSTANT_NUMBER = 7;
    
    private static final int CONSTANT_PARAM_NAME=8;
    
    private static final int CONSTANT_PARAM_VALUE=9;
    
    private static final int CONSTANT_CHANNEL_ID=10;
    
    private static final int CONSTANT_TRANSACCTIONID=11;
    
    

    /**
     * Attribute that stores _error.
     */
    private int _code;

    /**
     * Attribute that stores _message.
     */
    private String _description;

    private ValidationType(final int code, final String description) {
        _code = code;
        _description = description;
    }

    /**
     * @return the code
     */
    public int getCode() {
        return _code;
    }

    /**
     * @param code the code to set
     */
    public void setCode(int code) {
        this._code = code;
    }

    /**
     * @return the description
     */
    public String getDescription() {
        return _description;
    }

    /**
     * @param description the description to set
     */
    public void setDescription(String description) {
        this._description = description;
    }

    public String getValidationExpression() {
        String res = "";
        switch (this._code) {
        	case CONSTANT_NUMBER:
        		res=GetProperties.getProperty("regex.number");
        		//res = Constants.NUMBER;
        		break;
            case CONSTANT_NUMERIC:
            	res=GetProperties.getProperty("regex.numeric");
               // res = Constants.NUMERIC;
                break;
            case CONSTANT_DECIMAL:
            	res=GetProperties.getProperty("regex.decimal");
              //  res = Constants.DECIMAL;
                break;
            case CONSTANT_ALFANUMERIC:
            	res=GetProperties.getProperty("regex.alfanumeric");
             //  res = Constants.ALFANUMERIC;
                break;
            case CONSTANT_ALFANUMERIC_EXTENDED:
            	res = Constants.ALFANUMERIC_EXTENDED;
                break;
            case CONSTANT_BOOLEAN:
                res = Constants.BOOLEAN;
                
            case CONSTANT_TRANSACCTIONID:
            	res=GetProperties.getProperty("regex.transactionid");
                break;
            case CONSTANT_CHANNEL_ID:
            	res=GetProperties.getProperty("regex.channel.id");
                break;
            case CONSTANT_PARAM_VALUE:
            	res=GetProperties.getProperty("regex.param.value");
                break;
            case CONSTANT_PARAM_NAME:
            	res=GetProperties.getProperty("regex.param.name");
                break;
        }
        return res;
    }
}
