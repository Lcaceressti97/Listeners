package hn.com.tigo.josm.calllocking.driver.test;

import org.junit.Test;

import hn.com.tigo.josm.calllocking.driver.operations.ManageNumber;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * ManagerNumberTest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 09-05-2018 11:24:05 AM 2018
 */
public class ManagerNumberTest extends AbstractTest{

	/**
	 * Test manager number lock.
	 *
	 * @throws AdapterException the adapter exception
	 */
	//@Test
	public void test_ManagerNumberLock() throws AdapterException {
		System.out.println("");
		
		final TaskResponseType response = driver.executeDriver(new ManageNumber("12421436", "31", "lock"));
		imprimir(response);
	}
	
	/**
	 * Test manager number unlock.
	 *
	 * @throws AdapterException the adapter exception
	 */
	@Test
	public void test_ManagerNumberUnlock() throws AdapterException {
		System.out.println("");
		
		final TaskResponseType response = driver.executeDriver(new ManageNumber("12421436", "31", "unlock"));
		imprimir(response);
	}
	
	
}
