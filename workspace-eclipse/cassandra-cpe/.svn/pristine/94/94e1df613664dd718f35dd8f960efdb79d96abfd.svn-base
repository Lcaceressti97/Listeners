package hn.com.tigo.cpe.cassandra.test;

import static org.junit.Assert.assertNotNull;

import org.junit.BeforeClass;
import org.junit.Test;

import com.datastax.driver.core.Session;

import hn.com.tigo.cpe.cassandra.common.Configuration;
import hn.com.tigo.cpe.cassandra.core.CassandraSession;
import hn.com.tigo.cpe.cassandra.exception.CassandraException;

public class CassandraSessionTest {

	final CassandraSession cassandraSession = CassandraSession.getInstance();
	
	private static Configuration configuration;
	
	private static final String TEST = "test";
	
	private static final String[] keyspaces = { TEST };
	
	@BeforeClass
	public static void beforeClass() {
		configuration = ConfigurationTest.CONFIGURATION_TEST.getConfiguration("CassandraSessionTest", keyspaces);
	}

	@Test
	public void session() throws CassandraException {
		try(Session session = cassandraSession.getConnectionManager(configuration, "test").getSession()){
			assertNotNull(session);
		}
	}

}