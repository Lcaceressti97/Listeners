package hn.com.tigo.josm.drivers.as400.core;

import java.beans.PropertyVetoException;
import java.io.IOException;
import java.math.BigDecimal;

import org.apache.log4j.Logger;

import com.ibm.as400.access.AS400;
import com.ibm.as400.access.AS400DataType;
import com.ibm.as400.access.AS400Message;
import com.ibm.as400.access.AS400PackedDecimal;
import com.ibm.as400.access.AS400SecurityException;
import com.ibm.as400.access.AS400Structure;
import com.ibm.as400.access.AS400Text;
import com.ibm.as400.access.ErrorCompletingRequestException;
import com.ibm.as400.access.ObjectDoesNotExistException;
import com.ibm.as400.access.ProgramCall;
import com.ibm.as400.access.ProgramParameter;
import com.ibm.as400.access.QSYSObjectPathName;

import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.exceptions.AS400ServiceErrors;
import hn.com.tigo.josm.drivers.as400.exceptions.AS400ServiceException;

/**
 * AbstractDriverExecuteProgram expose the execute method that concrete classes
 * can inherited and use for calling AS400 programs.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @since 30/04/2018 03:51:29 PM 2018
 */
public abstract class AbstractDriverExecuteProgram {
	
	/** Attribute that determine a Constant of LOGGER. */
	protected static final Logger LOGGER = Logger.getLogger(AbstractDriverExecuteProgram.class);

	/** Attribute that determine a Constant of DECIMAL. */
	private static final String DECIMAL = "decimal";

	/** Attribute that determine a Constant of STRING. */
	private static final String STRING = "string";

	/** Attribute that determine a Constant of PGM. */
	private static final String PGM = "PGM";

	/** Attribute that determine a Constant of DECIMAL_100. */
	private static final double DECIMAL_100 = 100.00;

	/** Attribute that determine request. */
	private final ExchangeAS400Request request;

	/** Attribute that determine as400. */
	protected AS400 as400;

	/**
	 * Instantiates a new abstract driver execute program.
	 *
	 * @param request
	 *            the request
	 */
	public AbstractDriverExecuteProgram(final ExchangeAS400Request request) {
		this.request = request;
		as400 = new AS400(this.request.getQueueIPAddress(), this.request.getQueueUser(),
				this.request.getQueuePassword());
	}

	/**
	 * Method responsible to execute AS400 programs.
	 *
	 * @param library
	 *            the library
	 * @param program
	 *            the program
	 * @param parameters
	 *            the parameters
	 * @return the a s400 execute program response
	 * @throws AS400ServiceException
	 *             the a s400 service exception
	 */
	protected final AS400ExecuteProgramResponse executeProgram(final String library, final String program,
			final AS400DTO[] parameters) throws AS400ServiceException {

		final AS400ExecuteProgramResponse response = new AS400ExecuteProgramResponse();
		boolean result = false;

		try {
			final ProgramParameter[] paramList = new ProgramParameter[parameters.length];
			for (int i = 0; i < parameters.length; i++) {
				if (parameters[i].isOut()) {
					paramList[i] = new ProgramParameter(parameters[i].getSize());
				} else {
					if (parameters[i].getType().equals(DECIMAL)) {
						final AS400PackedDecimal asDecimal = new AS400PackedDecimal(parameters[i].getSize(),
								parameters[i].getDecimals());
						final BigDecimal decimalValue = new BigDecimal(parameters[i].getValue().toString());
						final byte[] param = asDecimal.toBytes(decimalValue);
						paramList[i] = new ProgramParameter(param);
					} else {
						final AS400Text asText = new AS400Text(parameters[i].getSize());
						paramList[i] = new ProgramParameter(asText.toBytes(parameters[i].getValue()));
					}
				}
			}

			if (!as400.isConnected()) {
				as400.connectService(AS400.COMMAND);
			}

			final ProgramCall pgm = new ProgramCall(as400);
			pgm.setProgram(QSYSObjectPathName.toPath(library, program, PGM), paramList);
			result = pgm.run();

			if (result) {
				for (int i = 0; i < parameters.length; i++) {
					if (parameters[i].isOut()) {
						String param;
						Object value;
						if (parameters[i].getType().equals(STRING)) {
							param = getStringAS400OutParameter(paramList[i].getOutputData(),
									paramList[i].getOutputDataLength());
							parameters[i].setValue(param);
							response.getParameters().add(param);
						} else {
							value = getNumericAS400OutParameter(paramList[i].getOutputData(),
									paramList[i].getOutputDataLength(), parameters[i].getDecimals());
							parameters[i].setValue(value);
							param = String.valueOf(parameters[i].getValue());
							response.getParameters().add(param);
						}
					}
				}
			} else {
				final AS400Message[] messageList = pgm.getMessageList();
				final StringBuilder builder = new StringBuilder();
				for (int i = 0; i < messageList.length; i++) {
					builder.append(messageList[i].getText());
					builder.append("\n");
				}
				response.getParameters().add(builder.toString());
			}

		} catch (AS400SecurityException e) {
			throw new AS400ServiceException(AS400ServiceErrors.AS400SECURITY, e);
		} catch (IOException e) {
			throw new AS400ServiceException(AS400ServiceErrors.NETIO, e);
		} catch (PropertyVetoException e) {
			throw new AS400ServiceException(AS400ServiceErrors.PROPERTYVETO, e);
		} catch (ErrorCompletingRequestException e) {
			throw new AS400ServiceException(AS400ServiceErrors.REQUESTERROR, e);
		} catch (InterruptedException e) {
			throw new AS400ServiceException(AS400ServiceErrors.INTERRUPTED, e);
		} catch (ObjectDoesNotExistException e) {
			throw new AS400ServiceException(AS400ServiceErrors.NOOBJECT, e);
		} finally {
			as400.disconnectService(AS400.COMMAND);
		}

		response.setResult(result);

		return response;
	}

	/**
	 * Method responsible to gets the string a s400 out parameter.
	 *
	 * @param outAS400ParameterData
	 *            the out a s400 parameter data
	 * @param size
	 *            the size
	 * @return the string a s400 out parameter
	 */
	private String getStringAS400OutParameter(final byte[] outAS400ParameterData, final int size) {
		String retorno = "";

		final AS400Text charConverter = new AS400Text(size);
		final AS400DataType[] dataTypeArray = new AS400DataType[] { charConverter };
		final AS400Structure returnDataConverter = new AS400Structure(dataTypeArray);
		final Object[] info = (Object[]) returnDataConverter.toObject(outAS400ParameterData);
		retorno = info[0].toString();

		return retorno.trim();
	}

	/**
	 * Method responsible to get the AS400 numeric parameter when the return has
	 * decimals will return a Double object or else will return a Long object.
	 * 
	 * @param outAS400ParameterData
	 *            the out a s400 parameter data
	 * @param size
	 *            the size
	 * @param decimals
	 *            the decimals
	 * @return the numeric a s400 out parameter
	 */
	private Object getNumericAS400OutParameter(final byte[] outAS400ParameterData, final int size, final int decimals) {
		Double retorno = new Double(0);
		try {
			final AS400PackedDecimal floatConverter = new AS400PackedDecimal(size, decimals);
			retorno = floatConverter.toDouble(outAS400ParameterData);
			retorno = Math.round(retorno * DECIMAL_100) / DECIMAL_100;

			if (decimals == 0) {
				return retorno.longValue();
			}
		} catch (NumberFormatException e) {
			LOGGER.error(e);
			retorno = new Double(-1);
		}
		return retorno;
	}

	/**
	 * Execute AS400 programs operations in concrete classes.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

}
