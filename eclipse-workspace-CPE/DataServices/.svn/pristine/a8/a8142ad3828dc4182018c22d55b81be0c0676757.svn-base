package hn.com.tigo.josm.dataservices.test;

import hn.com.tigo.josm.common.interfaces.CrudServiceLocal;
import hn.com.tigo.josm.common.util.EnumTest;

import java.util.Properties;
import java.util.concurrent.Callable;

import javax.ejb.embeddable.EJBContainer;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CrudServiceTest {

	/** Attribute that determine ejbContainer. */
	private static EJBContainer _ejbContainer;
	
	private static CrudServiceLocal _crudService;
	
    private static Caller _transactionBean;

    private  static final Long C_NETWORK_ID = 1111888111L;
	
	/**
	 * Sets the up class.
	 *
	 * @throws Exception the exception
	 */
	@BeforeClass
	public static void setUpClass() throws Exception {
		factoryDatabaseProperties();
		Properties prop = factoryDatabaseProperties();
		_ejbContainer = EJBContainer.createEJBContainer(prop);
		_crudService = (CrudServiceLocal)  _ejbContainer.getContext().lookup("java:global/DataServices/CrudService!hn.com.tigo.josm.common.interfaces.CrudServiceLocal");
		_transactionBean = (Caller) _ejbContainer.getContext().lookup("java:global/DataServices/TransactionBean");
		
		
	}
	
	
	
	
	



	

	
	/**
	 * Factory database properties.
	 *
	 * @return the properties
	 */
	private static Properties factoryDatabaseProperties() {
		Properties prop = new Properties();
		prop.put(EnumTest.P_JOSM_JPA.getKey(), EnumTest.P_JOSM_JPA.getValue());
		prop.put(EnumTest.P_JOSM_JPA_JDBC_DRIVER.getKey(), EnumTest.P_JOSM_JPA_JDBC_DRIVER.getValue());
		prop.put(EnumTest.P_JOSM_JPA_JDBC_URL.getKey(), EnumTest.P_JOSM_JPA_JDBC_URL.getValue());
		prop.put(EnumTest.P_JOSM_JPA_USER_NAME.getKey(), EnumTest.P_JOSM_JPA_USER_NAME.getValue());
		prop.put(EnumTest.P_JOSM_JPA_PASSWORD.getKey(), EnumTest.P_JOSM_JPA_PASSWORD.getValue());
		prop.put(EnumTest.P_JOSM_JPA_JTA_MANAGED.getKey(), EnumTest.P_JOSM_JPA_JTA_MANAGED.getValue());
		return prop;
	}
	
		

	
	/**
	 * Tear down class.
	 *
	 * @throws Exception the exception
	 */
	@AfterClass
	public static void tearDownClass() throws Exception {

		if (_ejbContainer != null) {
	        _transactionBean.call(new Callable(){
	            public Object call() throws Exception {
	            	_crudService.createNativeQuery("DELETE FROM NETWORK WHERE NETWORK_ID = "+C_NETWORK_ID);
	              return null;
	            }
	      });
			_ejbContainer.close();
		}

	}

	
	
}
