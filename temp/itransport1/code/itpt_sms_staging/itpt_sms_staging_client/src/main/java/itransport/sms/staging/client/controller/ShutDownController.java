package itransport.sms.staging.client.controller;

import java.util.HashSet;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import itransport.sms.staging.client.controller.listener.IShutDownListener;

public class ShutDownController {
	private static final Logger logger = LoggerFactory.getLogger(AccountController.class);
	private static final ShutDownController instance = new ShutDownController();
	
	private ShutDownController(){
		
	}
	
	public static ShutDownController getInstance(){
		return instance;
	}
	
	private Set<IShutDownListener> listeners = new HashSet<IShutDownListener>();
	
	public void shutdown(){
		for(IShutDownListener listener : listeners){
			try{
				
				listener.shutdown();
			} catch (Exception e){
				e.printStackTrace();
			}
		}
		logger.info("iTransport SMS Staging Application shut down.");
	}
	
	public void registerShutDownListener(IShutDownListener listener){
		listeners.add(listener);
	}
	
	public void deregisterShutDownListener(IShutDownListener listener){
		listeners.remove(listener);
	}
}
