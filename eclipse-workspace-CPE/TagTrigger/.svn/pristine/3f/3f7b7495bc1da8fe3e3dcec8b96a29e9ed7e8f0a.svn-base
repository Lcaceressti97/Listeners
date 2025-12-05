package hn.com.tigo.triggerserverproxy;

public class trigger {

	public static void main(String[] args) {
		
		System.out.println("Starting TriggerServer Proxy between CBS - TriggerServer classic...");
		TriggersProcessor processor = null; 
		for (int i = 0; i < 10; i++) {
			 processor = new TriggersProcessor();
			 processor.start();				
		}		
		System.out.println("TriggerServer Proxy started." + processor.getName());
	}

}
