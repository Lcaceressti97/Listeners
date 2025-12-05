/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.queue.as400;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;

import com.ibm.as400.access.AS400;
import com.ibm.as400.access.AS400SecurityException;
import com.ibm.as400.access.DataQueue;
import com.ibm.as400.access.DataQueueEntry;
import com.ibm.as400.access.ErrorCompletingRequestException;
import com.ibm.as400.access.FTP;
import com.ibm.as400.access.IllegalObjectTypeException;
import com.ibm.as400.access.ObjectDoesNotExistException;

/**
 * The Class AbstractDriverIndexedQueue expose the execute method that concrete
 * classes whose can inherited and use it for reading and writing queues.
 *
 * @author BaaS
 * @version 1.0.0
 */
public class AbstractDriverQueue {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(AbstractDriverQueue.class);

	/** The Constant PATH of the queue. */
	private static final String PATH = "/QSYS.LIB/%1s.LIB/%2s.DTAQ";
	
	private String lib;
	
	private String queueName;

	/** The {@link AS400 } instance. */
	private AS400 as400;

	/**
	 * Instantiates a new abstract driver queue.
	 *
	 * @param endPoint     the end point
	 * @param user         the user
	 * @param password     the password
	 * @param queueName    the queue name
	 * @param queueLibName the queue library name
	 * @throws IOException
	 * @throws AS400SecurityException
	 */
	public AbstractDriverQueue(final String ip, final String user, final String password, final String lib, final String queueName) throws AS400SecurityException, IOException {
		super();
		this.lib = lib;
		this.queueName = queueName;
		this.as400 = new AS400(ip, user, password);
	}

	/**
	 * Open queue.
	 *
	 * @return the data queue
	 * @throws Exception
	 * @throws AdapterException the adapter exception
	 */
	public DataQueue openQueue() throws Exception {
		try {
			as400.connectService(AS400.DATAQUEUE);
		} catch (AS400SecurityException | IOException e) {
			LOGGER.error(e.getMessage());
			throw new Exception(e.getMessage());
		}
		return new DataQueue(as400, String.format(PATH, lib, queueName));
	}
	
	public void openFTP(String server, String user, String pass, String lib, String fileName, String content) throws Exception {
		FileOutputStream fos = null;
		BufferedWriter writer = null;
		OutputStreamWriter outputStreamWriter = null;
		FTP ftp = null;
		try {
			ftp = new FTP(server, user, pass);
			ftp.setMode(FTP.PASSIVE_MODE);
			ftp.setDataTransferType(FTP.ASCII);
			File file = new File(fileName + ".pf");
			fos = new FileOutputStream(file);
			fos.write(content.getBytes());
	        //outputStreamWriter = new OutputStreamWriter(fos, "UTF-8");
	        //writer = new BufferedWriter(outputStreamWriter);
	        //writer.write(content);
			ftp.put(file, String.format("/QSYS.LIB/%s.LIB/%s.pf", lib, fileName));
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			if(fos != null) {
				fos.close();
			}
			if(outputStreamWriter != null) {
				outputStreamWriter.close();
			}
			if(ftp != null) {
				ftp.disconnect();
			}
		}
	}
	
	public String openReadFTP(String server, String user, String pass, String lib, String fileName) throws Exception {
		InputStream inputStream = null;
		FTP ftp = null;
		try {
			ftp = new FTP(server, user, pass);
			ftp.setMode(FTP.PASSIVE_MODE);
			ftp.cd("LIBIVN120");
			System.out.println(ftp.ls()); 
			inputStream = ftp.get(fileName + ".EBINV120");
			StringBuilder textBuilder = new StringBuilder();
		    try (Reader reader = new BufferedReader(new InputStreamReader
		      (inputStream, Charset.forName(StandardCharsets.UTF_8.name())))) {
		        int c = 0;
		        while ((c = reader.read()) != -1) {
		            textBuilder.append((char) c);
		        }
		    }
		    return textBuilder.toString();
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}finally {
			if(inputStream != null) {
				inputStream.close();
			}
			if(ftp != null) {
				ftp.disconnect();
			}
		}
	}

	/**
	 * Read queue.
	 *
	 * @return the string
	 * @throws Exception
	 * @throws AdapterException the adapter exception
	 */
	public String readQueue() throws Exception {
		String result = null;
		final DataQueue queue = openQueue();
		try {
			final DataQueueEntry entity = queue.read();
			if (entity != null) {
				result = entity.getString();
			}
		} catch (AS400SecurityException | ErrorCompletingRequestException | IOException | IllegalObjectTypeException
				| InterruptedException | ObjectDoesNotExistException e) {
			throw new Exception(e.getMessage());
		}
		return result;
	}

	/**
	 * Write queue.
	 *
	 * @param data the data
	 * @throws Exception
	 * @throws AdapterException the adapter exception
	 */
	public void writeQueue(final String data) throws Exception {
		final DataQueue queue = openQueue();
		try {
			queue.write(data);
		} catch (AS400SecurityException | ErrorCompletingRequestException | IOException | IllegalObjectTypeException
				| InterruptedException | ObjectDoesNotExistException e) {
			throw new Exception(e.getMessage());
		}
	}
	
	public void disconnectService() {
		as400.disconnectService(AS400.DATAQUEUE);
	}

}
