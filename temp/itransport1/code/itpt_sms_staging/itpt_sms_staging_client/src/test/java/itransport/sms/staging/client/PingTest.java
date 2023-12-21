package itransport.sms.staging.client;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


import itransport.sms.staging.client.controller.ConfigurationController;

public class PingTest {
	private static ExecutorService service = null;

	public static void main(String[] args) {
        ConfigurationController.getInstance();
		
		service  = Executors.newFixedThreadPool(10); 
		
		for (int i=0;i<10;i++) {
			PingTester tester = new PingTester();
			tester.setUser("user-" + i);
			
			service.submit(tester);
		}
		
		service.shutdown();
	}

}
