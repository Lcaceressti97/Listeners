package hn.com.tigo.josm.service.consumer.ejb.test;

import java.util.List;

import org.junit.Assert;
import org.junit.Test;

import hn.com.tigo.josm.service.consumer.ejb.cache.CacheException;


public class RolEjbTest extends AbstractTest{

	public RolEjbTest() throws Exception {
		super();		
	}

	
	@Test
	public void getRollUserTest() throws CacheException{
		List<String> listRole = iRolEjb.getRollUser("karen.aguilar");	
		Assert.assertEquals("CSD Arquitecto", listRole.get(0));
	}
}
