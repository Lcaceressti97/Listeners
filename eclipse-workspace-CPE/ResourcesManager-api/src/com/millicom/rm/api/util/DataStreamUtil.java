package com.millicom.rm.api.util;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import javax.jms.Connection;
import javax.jms.JMSException;
import javax.jms.MessageProducer;
import javax.jms.Session;

import com.millicom.rm.api.exceptions.TechnicalException;

/**
 * This class is used to manage the data stream used in the application
 * 
 * @author gquinones
 * 
 */
public class DataStreamUtil {

	private static DataStreamUtil instance;

	private DataStreamUtil() {
	}

	/**
	 * Gets the instance
	 * 
	 * @return
	 */
	public static DataStreamUtil getInstance() {
		if (instance == null) {
			instance = new DataStreamUtil();
		}
		return instance;
	}

	/**
	 * This method closes the OutputStream object
	 * 
	 * @param ops
	 */
	public static void closeOutputStream(OutputStream ops) {
		try {
			if (ops != null) {
				ops.close();
			}
		} catch (IOException e) {
			throw new TechnicalException(e);
		}
	}

	/**
	 * This method closes the InputStream object
	 * 
	 * @param is
	 */
	public static void closeInputStream(InputStream is) {
		try {
			if (is != null) {
				is.close();
			}
		} catch (IOException e) {
			throw new TechnicalException(e);
		}
	}

	/**
	 * This method closes the FileOutputStream object
	 * 
	 * @param fos
	 */
	public static void closeFileOutputStream(FileOutputStream fos) {
		try {
			if (fos != null) {
				fos.close();
			}
		} catch (IOException e) {
			throw new TechnicalException(e);
		}
	}

	/**
	 * This method closes the FileReader object
	 * 
	 * @param fr
	 */
	public static void closeFileReader(FileReader fr) {
		try {
			if (fr != null) {
				fr.close();
			}
		} catch (IOException e) {
			throw new TechnicalException(e);
		}
	}

	/**
	 * This method closes the BufferedReader object
	 * 
	 * @param br
	 */
	public static void closeBufferedReader(BufferedReader br) {
		try {
			if (br != null) {
				br.close();
			}
		} catch (IOException e) {
			throw new TechnicalException(e);
		}
	}

	/**
	 * This method closes the ByteArrayOutputStream object
	 * 
	 * @param baos
	 */
	public static void closeByteArrayOutputStream(ByteArrayOutputStream baos) {
		try {
			if (baos != null) {
				baos.close();
			}
		} catch (IOException e) {
			throw new TechnicalException(e);
		}
	}

	/**
	 * This method resets the ByteArrayOutputStream object
	 * 
	 * @param baos
	 */
	public static void resetByteArrayOutputStream(ByteArrayOutputStream baos) {
		if (baos != null) {
			baos.reset();
		}
	}

	/**
	 * This method closes the FileInputStream object
	 * 
	 * @param fis
	 */
	public static void closeFileInputStreamm(FileInputStream fis) {
		try {
			if (fis != null) {
				fis.close();
			}
		} catch (IOException e) {
			throw new TechnicalException(e);
		}
	}

	/**
	 * This method closes the BufferedInputStream object
	 * 
	 * @param bis
	 */
	public static void closeBufferedInputStream(BufferedInputStream bis) {
		try {
			if (bis != null) {
				bis.close();
			}
		} catch (IOException e) {
			throw new TechnicalException(e);
		}
	}

	/**
	 * This method closes the ByteArrayInputStream object
	 * 
	 * @param bis
	 */
	public static void closeByteArrayInputStream(ByteArrayInputStream bis) {
		try {
			if (bis != null) {
				bis.close();
			}
		} catch (IOException e) {
			throw new TechnicalException(e);
		}
	}

	/**
	 * @param session
	 */
	public static void closeSessionQueue(Session session) {
		try {
			if (session != null) {
				session.close();
			}
		} catch (JMSException e) {
			throw new TechnicalException(e);
		}
	}
	
	/**
	 * @param messageProducer
	 */
	public static void closeMessageProducerQueue(MessageProducer messageProducer) {
		try {
			if (messageProducer != null) {
				messageProducer.close();
			}
		} catch (JMSException e) {
			throw new TechnicalException(e);
		}
	}
	
	
	/**
	 * @param connection
	 */
	public static void closeConnectionQueue(Connection connection) {
		try {
			if (connection != null) {
				connection.close();
			}
		} catch (JMSException e) {
			throw new TechnicalException(e);
		}
	}

}
