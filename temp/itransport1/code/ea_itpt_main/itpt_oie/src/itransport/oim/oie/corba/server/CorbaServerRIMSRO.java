package itransport.oim.oie.corba.server;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import itransport.structApplicationroaddetail;
import itransport.structExpresswayworkallow;
import itransport.structMaintainroadrestriction;
import itransport.structRoaddetail;
import itransport.structViewjobdetail;
import itransport.structincident;
import itransport.structroadworkreal;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.db.his.DB_His_ApplicationRoadDetails;
import itransport.oim.oie.db.his.DB_His_ExpresswayWorkAllow;
import itransport.oim.oie.db.his.DB_His_MaintainWorkRestriction;
import itransport.oim.oie.db.his.DB_His_RoadDetails;
import itransport.oim.oie.db.his.DB_His_ViewJobDetail;
import itransport.oim.oie.intf.rims.RoadWorksRealTimeHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.SystemTimeoutHandling;
import itransport.oim.oie.util.sys.System_ID;
import itransport.oim.rimsro.corba.RIMSRO_OIE_Interface;
import itransport.oim.rimsro.corba.RIMSRO_OIE_InterfaceHelper;
import itransport.oim.rimsro.corba.RIMSRO_OIE_InterfacePOA;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: Wrapper class of rimro_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0
 */

public class CorbaServerRIMSRO extends RIMSRO_OIE_InterfacePOA {

	private static Logger log = Logger.getLogger(CorbaServerRIMSRO.class);

	/**
	 * Call this function to initialize CORBA server for RIMSRO
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();
		CorbaServerRIMSRO servant = new CorbaServerRIMSRO();

		byte[] ap_id = my_poa.activate_object(servant);
		RIMSRO_OIE_Interface ap = RIMSRO_OIE_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getRIMSROOIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public boolean RIMSRO_Road_Opening(structincident[] ro) {
		log.info("RIMSRO_Road_Opening(), Data Len=" + ro.length);
		if (GlobalVars.isPlatformMode()) {
			log.debug("Pass Data To DEM");
			CorbaClientDEM.OD_RIMS_RO(ro);
		} else {
			log.warn("RIMS RO Data Not Shouldn't Come In Fallback Mode");
		}
		return false;
	}

	// added by wangdy on 20040827 for LTA change request
	@Override
	public boolean RIMSRO_Road_Opening_Planned(structincident[] ro) {
		log.info("RIMSRO_Road_Opening_Planned(), Data Len=" + ro.length);
		if (GlobalVars.isPlatformMode()) {
			log.debug("Pass Data To DEM");
			CorbaClientDEM.OD_RIMS_RO_Planned(ro);
		} else {
			log.warn("RIMS RO Planned Data Not Shouldn't Come In Fallback Mode");
		}
		return false;
	}

	@Override
	public boolean RIMSRO_Ping(boolean flag) {
		log.info("RIMSRO_Ping(), Flag=" + flag);

		long time = System.currentTimeMillis() + Configs.getRIMSROTimeOut() * 1000L;
		SystemTimeoutHandling.msgReceived(System_ID.RIMS_RO_INTERFACE, time);

		if (flag) {
			SystemTimeoutHandling.msgReceived(System_ID.RIMS_RO, time);
		} else {
			SystemStatusHandling.RIMS_ROLinkDown();
		}
		return false;
	}

	@Override
	public boolean RIMSRO_Road_Work_Real_Time(structroadworkreal[] ro) {
		log.info("RIMSRO_Road_Real_Time(), Data Len=" + ro.length);
		if (GlobalVars.isPlatformMode()) {
			log.debug("Pass Data To DEM");
			RoadWorksRealTimeHandling.processReceivedRealTimeRoadWorks(ro);

			structroadworkreal[] inProgressRoadWorks = RoadWorksRealTimeHandling
					.getCurrentOnGoingRoadWorksCorbaObjects();

			CorbaClientDEM.OD_RIMS_RW_RealTime(inProgressRoadWorks);
		} else {
			log.warn("RIMSRO Road Real Time Data Not Shouldn't Come In Fallback Mode");
		}
		return false;
	}

	@Override
	public boolean ERMS_View_Job_Details(structViewjobdetail[] ro) {
		log.info("ERMS_View_Job_Details() start, Data Len=" + ro.length);
		if (GlobalVars.isPlatformMode()) {
			try {
				// Insert new data
				DB_His_ViewJobDetail.insertViewJobDetails(ro);
			} catch (Exception e) {

				log.error("ERMS View Job Detail save data in Hist DB Exception:", e);
			}
		} else {
			log.warn("ERMS View Job Details Data Shouldn't Come In Fallback Mode");
		}

		log.info("ERMS_View_Job_Details() end");
		return false;
	}

	@Override
	public boolean ERMS_Application_Road_Details(structApplicationroaddetail[] ro) {
		log.info("ERMS_Application_Road_Details(), Data Len=" + ro.length);
		if (GlobalVars.isPlatformMode()) {
			log.debug("Save data in Hist DB");
			try {
				// Insert new data
				DB_His_ApplicationRoadDetails.insertApplicationRoadDetails(ro);
			} catch (Exception e) {

				log.error("ERMS Application Road Details save data in Hist DB Exception:", e);
			}
		} else {
			log.warn("ERMS Application Road Details Data Shouldn't Come In Fallback Mode");
		}

		log.info("ERMS_Application_Road_Details() end");
		return false;
	}

	@Override
	public boolean ERMS_Road_Details(structRoaddetail[] ro) {
		log.info("ERMS_Road_Details(), Data Len=" + ro.length);
		if (GlobalVars.isPlatformMode()) {
			log.debug("Save data in Hist DB");
			try {
				// Insert new data
				DB_His_RoadDetails.insertRoadDetails(ro);
			} catch (Exception e) {

				log.error("ERMS Road Details save data in Hist DB Exception:", e);
			}
		} else {
			log.warn("ERMS Road Details Data Shouldn't Come In Fallback Mode");
		}

		log.info("ERMS_Road_Details() end");
		return false;
	}

	@Override
	public boolean ERMS_Maintain_Road_Restriction(structMaintainroadrestriction[] ro) {
		log.info("ERMS_Maintain_Road_Restriction(), Data Len=" + ro.length);
		if (GlobalVars.isPlatformMode()) {
			log.debug("Save data in Hist DB");
			try {
				// Insert new data
				DB_His_MaintainWorkRestriction.insertMaintainWorkRestrictions(ro);
			} catch (Exception e) {

				log.error("ERMS Maintain Road Restriction save data in Hist DB Exception:", e);
			}
		} else {
			log.warn("ERMS Maintain Road Restriction Data Shouldn't Come In Fallback Mode");
		}

		log.info("ERMS_Maintain_Road_Restriction() end");
		return false;
	}

	@Override
	public boolean ERMS_Expressway_Work_Allow(structExpresswayworkallow[] ro) {
		log.info("ERMS_Expressway_Work_Allow(), Data Len=" + ro.length);
		if (GlobalVars.isPlatformMode()) {
			log.debug("Save data in Hist DB");
			try {
				// Insert new data
				DB_His_ExpresswayWorkAllow.insertExpresswayWorkAllows(ro);
			} catch (Exception e) {

				log.error("ERMS Expressway Work Allow save data in Hist DB Exception:", e);
			}
		} else {
			log.warn("ERMS Expressway Work Allow Data Shouldn't Come In Fallback Mode");
		}

		log.info("ERMS_Expressway_Work_Allow() end");
		return false;
	}
}
