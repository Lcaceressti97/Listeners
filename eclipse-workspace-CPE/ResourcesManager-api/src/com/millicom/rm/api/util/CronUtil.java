package com.millicom.rm.api.util;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

/**
 *  
 * @author gquinones
 *
 */
public final class CronUtil {

	private static final String INCREMENT_DELIM = "/";

	private static final String CRON_DELIM = " ";

	private final static CronUtil instance = new CronUtil();
	
	/**
	 * Expression cron year
	 */
	private static final String PATTERN_VALIDATE_YEAR_CRON = "\\*|(\\d){4}((\\-|\\/)((\\d){4}))?|(\\d){4}((\\,)((\\d){4}))+";
	
	/**
	 * Expression cron days week
	 */
	private static final String PATTERN_VALIDATE_DAYS_WEEK_CRON = "\\*|\\?|(\\d){1,2}((\\-|\\/)((\\d){0,2}))?|(\\d){1,2}((\\,)((\\d){0,2}))+";
	
	/**
	 * Expression cron month
	 */
	private static final String PATTERN_VALIDATE_MONTH_CRON = "\\*|(\\d){1,2}((\\-|\\/)((\\d){0,2}))?|(\\d){1,2}((\\,)((\\d){0,2}))+";
	
	/**
	 * Expression cron days month
	 */
	private static final String PATTERN_VALIDATE_DAYS_MONTH_CRON = "\\*|\\?|(\\d){1,2}((\\-|\\/)((\\d){0,2}))?|(\\d){1,2}((\\,)((\\d){0,2}))+";
	
	/**
	 * Expression cron hour
	 */
	private static final String PATTERN_VALIDATE_HOUR_CRON = "\\*|(\\d){1,2}((\\-|\\/)((\\d){0,2}))?|(\\d){1,2}((\\,)((\\d){0,2}))+";
	
	/**
	 * Expression cron minute
	 */
	private static final String PATTERN_VALIDATE_MINUTE_CRON = "\\*|(\\d){1,2}((\\-|\\/)((\\d){0,2}))?|(\\d){1,2}((\\,)((\\d){0,2}))+";
	
	/**
	 * Expression cron second
	 */
	private static final String PATTERN_VALIDATE_SECOND_CRON = "\\*|(\\d){1,2}((\\-|\\/)((\\d){0,2}))?|(\\d){1,2}((\\,)((\\d){0,2}))+";

	
	/**
	 * 
	 */
	private CronUtil(){}
	
	/**
	 * 
	 * @return
	 */
	public static CronUtil getInstance() {
		return instance;
	}
	
	/**
	 * 
	 * @param cron
	 * @return
	 */
	public boolean isValidExpressionCron(String cron){
		List<String> sections= new ArrayList<String>();
		StringTokenizer sectionsCron = new StringTokenizer(cron,CRON_DELIM);
		
		if(sectionsCron.countTokens()>=6 && sectionsCron.countTokens()<=7){
			
			while(sectionsCron.hasMoreElements()){
				sections.add(sectionsCron.nextToken());
			}
			
			for(int numberSection=0; numberSection <=sections.size()-1;numberSection++){
				switch (numberSection + 1) {
					//si es la primera seccion, se validan los segundos
					case 1: if(!validateSecondCron(sections.get(numberSection))){
								return false;
							}
							break;
					//si es la segunda seccion, se validan los minutos
					case 2: if(!validateMinuteCron(sections.get(numberSection))){
								return false;
							}
							break;
					//si es la tercera seccion, se validan las horas		
					case 3: if(!validateHourCron(sections.get(numberSection))){
								return false;
							}
							break;
					//si es la cuarta seccion, se validan los dia del mes		
					case 4: if(!validateDaysMonthCron(sections.get(numberSection))){
								return false;
							}
							break;
					//si es la quinta seccion, se validan los meses
					case 5: if(!validateMonthCron(sections.get(numberSection))){
								return false;
							}
							break;
					//si es la sexta seccion, se validan los dias de la semana
					case 6: if(!validateDaysWeekCron(sections.get(numberSection))){
								return false;
							}
							break;
					//si es la septima seccion, se valida el year	
					case 7: if(!validateYearCron(sections.get(numberSection))){
								return false;
							}
							break;
				}
			}
		} else {
			return false;
		}

		return true;
	}
	
	/**
	 * @param section
	 * @return
	 */
	private boolean validateYearCron(String section) {
		if(Pattern.matches(PATTERN_VALIDATE_YEAR_CRON, section)){
			//Si se definieron todos los valores
			if(section.equals("*")){
				return true;
			}
			//Si se definio un rago
			else if(section.contains("-")){
				return isValidRange(section, 1970, 2099);
			}
			//Se se definieron varios valores con coma
			else if(section.contains(",")){
				return isValidListValues(section, 1970, 2099);
			}
			//Se se definieron valores con incrementos
			else if(section.contains(INCREMENT_DELIM)){
				return isValidIncrementValue(section, 1970, 2099);
			}
			//Si se definio un unico valor valida
			else if(isValidNumberRangeBetween(section, 1970, 2099)){
				return true;
			}
		}
		
		return false;
	}

	/**
	 * @param section
	 * @return
	 */
	private boolean validateDaysWeekCron(String section) {
		if(Pattern.matches(PATTERN_VALIDATE_DAYS_WEEK_CRON, section)){
			//Si se definieron todos los valores
			if(section.equals("*")){
				return true;
			}
			//Si se definio cualquier valor
			else if(section.contains("?")){
				return true;
			}
			//Si se definio un rago
			else if(section.contains("-")){
				return isValidRange(section, 1, 7);
			}
			//Se se definieron varios valores con coma
			else if(section.contains(",")){
				return isValidListValues(section, 1, 7);
			}
			//Se se definieron valores con incrementos
			else if(section.contains(INCREMENT_DELIM)){
				return isValidIncrementValue(section, 1, 7);
			}
			//Si se definio un unico valor valida
			else if(isValidNumberRangeBetween(section, 1, 7)){
				return true;
			}
		}
		
		return false;
	}

	/**
	 * @param section
	 * @return
	 */
	private boolean validateMonthCron(String section) {
		if(Pattern.matches(PATTERN_VALIDATE_MONTH_CRON, section)){
			//Si se definieron todos los valores
			if(section.equals("*")){
				return true;
			}
			//Si se definio un rago
			else if(section.contains("-")){
				return isValidRange(section, 1, 12);
			}
			//Se se definieron varios valores con coma
			else if(section.contains(",")){
				return isValidListValues(section, 1, 12);
			}
			//Se se definieron valores con incrementos
			else if(section.contains(INCREMENT_DELIM)){
				return isValidIncrementValue(section, 1, 12);
			}
			//Si se definio un unico valor valida
			else if(isValidNumberRangeBetween(section, 1, 12)){
				return true;
			}
		}
		
		return false;
	}

	/**
	 * @param section
	 * @return
	 */
	private boolean validateDaysMonthCron(String section) {
		if(Pattern.matches(PATTERN_VALIDATE_DAYS_MONTH_CRON, section)){
			//Si se definieron todos los valores
			if(section.equals("*")){
				return true;
			}
			//Si se definio cualquier valor
			else if(section.contains("?")){
				return true;
			}
			//Si se definio un rago
			else if(section.contains("-")){
				return isValidRange(section, 1, 31);
			}
			//Se se definieron varios valores con coma
			else if(section.contains(",")){
				return isValidListValues(section, 1, 31);
			}
			//Se se definieron valores con incrementos
			else if(section.contains(INCREMENT_DELIM)){
				return isValidIncrementValue(section, 1, 31);
			}
			//Si se definio un unico valor valida
			else if(isValidNumberRangeBetween(section, 1, 31)){
				return true;
			}
		}
		
		return false;
	}

	/**
	 * @param section
	 * @return
	 */
	private boolean validateHourCron(String section) {
		if(Pattern.matches(PATTERN_VALIDATE_HOUR_CRON, section)){
			//Si se definieron todos los valores
			if(section.equals("*")){
				return true;
			}
			//Si se definio un rago
			else if(section.contains("-")){
				return isValidRange(section, 0, 23);
			}
			//Se se definieron varios valores con coma
			else if(section.contains(",")){
				return isValidListValues(section, 0, 23);
			}
			//Se se definieron valores con incrementos
			else if(section.contains(INCREMENT_DELIM)){
				return isValidIncrementValue(section, 0, 23);
			}
			//Si se definio un unico valor valida
			else if(isValidNumberRangeBetween(section, 0, 23)){
				return true;
			}
		}
		
		return false;
	}

	/**
	 * @param section
	 * @return
	 */
	private boolean validateMinuteCron(String section) {
		if(Pattern.matches(PATTERN_VALIDATE_MINUTE_CRON, section)){
			//Si se definieron todos los valores
			if(section.equals("*")){
				return true;
			}
			//Si se definio un rago
			else if(section.contains("-")){
				return isValidRange(section, 0, 59);
			}
			//Se se definieron varios valores con coma
			else if(section.contains(",")){
				return isValidListValues(section, 0, 59);
			}
			//Se se definieron valores con incrementos
			else if(section.contains(INCREMENT_DELIM)){
				return isValidIncrementValue(section, 0, 59);
			}
			//Si se definio un unico valor valida
			else if(isValidNumberRangeBetween(section, 0, 59)){
				return true;
			}
		}
		
		return false;
	}

	/**
	 * @param section
	 * @return
	 */
	private boolean validateSecondCron(String section) {
		if(Pattern.matches(PATTERN_VALIDATE_SECOND_CRON, section)){
			//Si se definieron todos los valores
			if(section.equals("*")){
				return true;
			}
			//Si se definio un rago
			else if(section.contains("-")){
				return isValidRange(section, 0, 59);
			}
			//Se se definieron varios valores con coma
			else if(section.contains(",")){
				return isValidListValues(section, 0, 59);
			}
			//Se se definieron valores con incrementos
			else if(section.contains(INCREMENT_DELIM)){
				return isValidIncrementValue(section, 0, 59);
			}
			//Si se definio un unico valor valida
			else if(isValidNumberRangeBetween(section, 0, 59)){
				return true;
			}
		}
		
		return false;
	}
	
	/**
	 * 
	 * @param number
	 * @param minimum
	 * @param maximum
	 */
	private boolean isValidNumberRangeBetween(String number, Integer minimum, Integer maximum){
		try{
			Long numberLong = Long.parseLong(number);
			return numberLong>=minimum && numberLong<=maximum;
		}catch(NumberFormatException nfex){
			return false;
		}
	}
	
	/**
	 * 
	 * @param section
	 * @param lowerRange
	 * @param higherRange
	 * @return
	 */
	private boolean isValidRange(String section, Integer lowerRange, Integer higherRange){
		StringTokenizer ranges = new StringTokenizer(section, "-");
		
		int countTokens = ranges.countTokens();
		
		//Si no tiene dos valores, esta mal
		if(countTokens!=2){
			return false;
		}else{
			String rangeToken1 = ranges.nextToken();
			String rangeToken2 = ranges.nextToken();
			
			return isValidNumberRangeBetween(rangeToken1, lowerRange, higherRange) && isValidNumberRangeBetween(rangeToken2, lowerRange, higherRange);
		}
	}
	
	/**
	 * 
	 * @param section
	 * @param lowerRange
	 * @param higherRange
	 * @return
	 */
	private boolean isValidListValues(String section, Integer lowerRange, Integer higherRange){
		StringTokenizer ranges = new StringTokenizer(section, ",");
		
		//Lista para almacenar los valores encontrados en la cadena
		List<Byte> numbersInput = new ArrayList<Byte>();
		
		//Se mira que todos los valores se numbers validos y no esten repetidos
		while(ranges.hasMoreElements()){
			String stringNumber = ranges.nextToken();
			
			if(!isValidNumberRangeBetween(stringNumber, lowerRange, higherRange)){
				return false;
			}else{
				Byte number = Byte.parseByte(stringNumber);
				
				//Se revisa si el number ya esta contenido en la cadena
				if(numbersInput.contains(number)){
					return false;
				}
				//Si no se agrega a la lista
				else{
					numbersInput.add(number);
				}
			}
		}
		return true;
	}
	
	/**
	 * 
	 * @param section
	 * @param lowerRange
	 * @param higherRange
	 * @return
	 */
	public boolean isValidIncrementValue(String section, Integer lowerRange, Integer higherRange){
		StringTokenizer ranges = new StringTokenizer(section, INCREMENT_DELIM);
		
		int countTokens = ranges.countTokens();
		

		
		if(countTokens !=2 ){
			return false;
		}else{
			
			String rangeToken1 = ranges.nextToken();
			String rangeToken2 = ranges.nextToken();
			
			return isValidNumberRangeBetween(rangeToken1, lowerRange, higherRange) && isValidNumberRangeBetween(rangeToken2, lowerRange, higherRange);

		}
	}
}
