package hn.com.tigo.core.cassandra;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

//import com.datastax.driver.core.PreparedStatement;
//import com.fasterxml.jackson.databind.ObjectMapper;
//
//import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
//import hn.com.tigo.cpe.cassandra.common.Configuration;
//import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
//import hn.com.tigo.cpe.cassandra.core.CassandraSession;
//import hn.com.tigo.cpe.cassandra.exception.CassandraException;


public final class ConnectionFactory {

//	/** The Constant LOGGER. */
//	private static final Logger LOGGER = LoggerFactory.getLogger(ConnectionFactory.class);
//
//	/** Attribute that determine a Constant of PATH. */
//	private static final String PATH = "./properties/InvoiceProcessListener/setting.json";
//
//	/** Attribute that determine connectionManager */
//	private static ConnectionManager connectionManager;
//
//	/** Attribute that determine insertInvoice */
//	private static PreparedStatement insertInvoice;
//
//	static {
//		try {
//			ConnectionFactory.getConection();
//		} catch (Exception e) {
//			LOGGER.error(e.getMessage(), e);
//			throw new IllegalArgumentException(e);
//		}
//	}
//
//	/**
//	 * Instantiates a new connection factory.
//	 */
//	private ConnectionFactory() {
//	}
//
//	/**
//	 * Gets the conection.
//	 *
//	 * @return the conection
//	 * @throws CoreException
//	 * @throws IOException
//	 * @throws AdapterException       the adapter exception
//	 */
//	public static void getConection() throws IOException, CassandraException {
//		FileReader fileReader = null;
//		BufferedReader bufferedReader = null;
//		try {
//			final ObjectMapper objectMapper = new ObjectMapper();
//			File file = new File(PATH);
//			fileReader = new FileReader(file);
//			bufferedReader = new BufferedReader(fileReader);
//			final Configuration obj = objectMapper.readValue(bufferedReader, Configuration.class);
//			if (ConnectionFactory.connectionManager != null) {
//				CassandraSession.getInstance().reset(obj, InvoiceConstantListener.KEY_SPACE);
//			}
//			ConnectionFactory.connectionManager = CassandraSession.getInstance().getConnectionManager(obj,
//					InvoiceConstantListener.KEY_SPACE);
//			ConnectionFactory.insertInvoice = ConnectionFactory.connectionManager.getSession()
//					.prepare(Query.PREFACT_XML);
//		} finally {
//			if (fileReader != null) {
//				fileReader.close();
//			}
//			if (bufferedReader != null) {
//				bufferedReader.close();
//			}
//		}
//
//	}
//
//	public static ConnectionManager getConnectionManager() {
//		return connectionManager;
//	}
//
//	public static void setConnectionManager(ConnectionManager connectionManager) {
//		ConnectionFactory.connectionManager = connectionManager;
//	}
//
//	public static PreparedStatement getInsertInvoice() {
//		return insertInvoice;
//	}
//
//	public static void setInsertInvoice(PreparedStatement insertInvoice) {
//		ConnectionFactory.insertInvoice = insertInvoice;
//	}

}
