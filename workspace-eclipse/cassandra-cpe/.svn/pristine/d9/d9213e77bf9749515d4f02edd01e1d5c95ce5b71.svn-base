package hn.com.tigo.cpe.cassandra.test;

import org.junit.Assert;
import org.junit.Test;

import hn.com.tigo.cpe.cassandra.common.SecurityManager;
import hn.com.tigo.cpe.cassandra.exception.CassandraException;

public class SecurityTest {

	@Test
	public void encrypt() throws CassandraException {
		Assert.assertEquals("IcZAhVoMTUMinxb+6+OM6A==", SecurityManager.encrypt("cassandra"));
	}

	@Test
	public void decrypt() throws CassandraException {
		Assert.assertEquals("cassandra", SecurityManager.decrypt("IcZAhVoMTUMinxb+6+OM6A==".getBytes()));
	}
	
	@Test(expected = CassandraException.class)
	public void decryptWhenValueItsNotEncrypt() throws CassandraException {
		Assert.assertEquals("cassandra", SecurityManager.decrypt("cassandra".getBytes()));
	}

}
