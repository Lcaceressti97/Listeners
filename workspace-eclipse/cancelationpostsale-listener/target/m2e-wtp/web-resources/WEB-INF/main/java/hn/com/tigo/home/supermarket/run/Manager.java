package hn.com.tigo.home.supermarket.run;

import hn.com.tigo.home.supermarket.component.ThreadRun;

public class Manager {
	
	
	private final ThreadRun serviceProvisioningThread;
	private final Thread thread;

	public Manager(ThreadRun ChangeOfferThread, Thread thread) {
		this.serviceProvisioningThread = ChangeOfferThread;
		this.thread = thread;
	}
	

	public ThreadRun getChangeOfferThread() {
		return serviceProvisioningThread;
	}

	public final Thread getThread() {
		return thread;
	}

}
