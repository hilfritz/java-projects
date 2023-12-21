package itransport.oim.intf.st.util;

import itransport.Tech_Alarm_ST;
import itransport.oim.intf.st.corba.client.OIEClient;
import itransport.oim.intf.st.corba.client.STClient;
import itransport.oim.intf.st.corba.server.OIEServer;
import itransport.oim.intf.st.corba.server.STServer;
import itransport.oim.intf.st.persistent.DBProcesser;
import itransport.oim.intf.st.persistent.gis.DAOGIS;
import itransport.oim.intf.st.persistent.history.DAOHistory;
import itransport.oim.intf.st.persistent.operation.DAOOperation;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2006
 * </p>
 * <p>
 * Company: ST Electronics(Info-Comm)
 * </p>
 * 
 * @author Huang Bo
 * @version 1.0
 */

public final class BeanFactory {
	private BeanFactory() {
	}

	private static class HistDAOFactory {
		static final DAOHistory histDAOHistory = new DAOHistory();
	}

	private static class OpeDAOFactory {
		static final DAOOperation searchDao = new DAOOperation();
	}

	private static class GISDAOFactory {
		static final DAOGIS DAOGIS = new DAOGIS();
	}

	private static class FunctionFactory {
		final static DBProcesser adapter = new DBProcesser();
	}

	private static class CorbaObjectFactory {
		static Tech_Alarm_ST linkDownTechAlarm = null;
		final static OIEServer iTOIEServer = new OIEServer();
		final static STServer iTSTServer = new STServer();
		final static STClient sTITClient = new STClient();
		final static OIEClient oIEITClient = new OIEClient();

	}

	// get LinkDown Tech Alarm
	public static Tech_Alarm_ST getLinkDownTechAlarm() {
		return CorbaObjectFactory.linkDownTechAlarm;
	}

	// set LinkDown Tech Alarm
	public static void setLinkDownTechAlarm(Tech_Alarm_ST alarm) {
		CorbaObjectFactory.linkDownTechAlarm = alarm;
	}

	// get Corba Server Object
	public static OIEServer getITOIEServer() {
		return CorbaObjectFactory.iTOIEServer;
	}

	public static STServer getITSTServer() {
		return CorbaObjectFactory.iTSTServer;
	}

	// get client object
	public static STClient getSTITClient() {
		return CorbaObjectFactory.sTITClient;
	}

	public static OIEClient getOIEITClient() {
		return CorbaObjectFactory.oIEITClient;
	}

	// get functions object
	public static DBProcesser getDBProcesser() {
		return FunctionFactory.adapter;
	}

	// get operation dao object
	public static DAOOperation getOpeDAOOperation() {
		return OpeDAOFactory.searchDao;
	}

	// get gis dao object
	public static DAOGIS getDAOGIS() {
		return GISDAOFactory.DAOGIS;
	}

	// get history dao object
	public static DAOHistory getHistDAOHistory() {
		return HistDAOFactory.histDAOHistory;
	}

	// get security manager
	public static itransport.utils.security.SecurityManager getSecurityManager() {
		return itransport.utils.security.SecurityManager.getInstance();
	}
}
