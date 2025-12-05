package hn.com.tigo.josm.orchestrator.adapter.rule.test;

import java.util.regex.Pattern;

import org.junit.Test;

public class RegexTest {

	
//	@Test
	public void RegexTest()
	{
		/** The _pattern. */
		Pattern pattern = Pattern.compile(".*?(COMMENT$|__retryPolicyDelay$|__retryPolicyNumber$|__failOverPolicy$|__exceptionsAllowed$)");
		
		if(pattern.matcher("MasterStatusCreateSubscriberProfileTask__retryPolicyDelay").matches()){
			System.out.println("Match");
		}else{
			System.out.println("Not Match");
		}
		
	}
	
}
