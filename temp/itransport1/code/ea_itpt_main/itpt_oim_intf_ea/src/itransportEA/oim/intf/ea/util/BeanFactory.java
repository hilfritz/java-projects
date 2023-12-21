package itransportEA.oim.intf.ea.util;

import itransportEA.oim.intf.ea.buffer.TravelTimeManager;
import itransportEA.oim.intf.ea.corba.client.EAClient;
import itransportEA.oim.intf.ea.corba.client.OIEClient;
import itransportEA.oim.intf.ea.corba.server.EAServer;
import itransportEA.oim.intf.ea.corba.server.OIEServer;
import itransportEA.oim.intf.ea.function.ExternalProcessor;

/**
 * <p>
 * Title: Bean Factory
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria Asia Pte Ltd
 * </p>
 * 
 * @author Rong Ji Lim
 * @version 0.1
 */

public final class BeanFactory {

	private BeanFactory() {
	}

	private static class BufferFactory {
		final static TravelTimeManager ttmanager = new TravelTimeManager();
	}

	private static class FunctionFactory {
		final static ExternalProcessor externalProcessor = new ExternalProcessor();

	}

	// get Buffer
	public static TravelTimeManager getTravelTimeManager() {
		return BufferFactory.ttmanager;
	}

	// get Corba Server Object
	public static OIEServer getITOIEServer() {
		return new OIEServer();
	}

	public static EAServer getITEAServer() {
		return new EAServer();
	}

	// get client object
	public static EAClient getEAITClient() {
		return new EAClient();
	}

	public static OIEClient getOIEITClient() {
		return new OIEClient();
	}

	// get functions object

	public static ExternalProcessor getExternalProcessor() {
		return FunctionFactory.externalProcessor;
	}

}
