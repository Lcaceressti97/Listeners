package hn.com.tigo.josm.gateway.test;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;




/**
 * The class AllTests contains the <Usage of this class> for Gateway project.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 25-jul-2017
 */
@RunWith(Suite.class)
@SuiteClasses({	ComplexOrderTest.class,
				SimpleOrderTest.class,
				UserResponseTest.class})
public class AllTests {
	
	/**
	 * Tear down after class.
	 *
	 * @throws IOException Signals that an I/O exception has occurred.
	 */
	@AfterClass
	public static void tearDownAfterClass() throws IOException {
		EjbContainerContext.INSTANCE.close();
	}

}
