package hn.com.tigo.josm.calllocking.driver.test;

import org.junit.Test;

import hn.com.tigo.josm.calllocking.driver.operations.GetListNumbers;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;

/**
 * GetListNumbersTest.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 27/08/2018 10:30:31 AM 2018
 */
public class GetListNumbersTest extends AbstractTest {
	
	/**
	 * Test d get all number list.
	 *
	 * @throws AdapterException the adapter exception
	 */
	@Test
	public void test_d_getAllNumberList() throws AdapterException {
		System.out.println("=== [LISTA ALL] ===");
		
		final TaskResponseType response = driver.executeDriver(new GetListNumbers("1", "31", "all"));
		imprimir(response);
	}
	
	@Test
	public void getListByNumberTest2() throws AdapterException{
		final TaskResponseType response = driver.executeDriver(new GetListNumbers("33060773", "31", "one"));
		imprimir(response);
	}
	@Test
	public void getListByNumberTest3()throws AdapterException{
		final TaskResponseType response = driver.executeDriver(new GetListNumbers("33060774", "31", "one"));
		imprimir(response);
	}
	

}
