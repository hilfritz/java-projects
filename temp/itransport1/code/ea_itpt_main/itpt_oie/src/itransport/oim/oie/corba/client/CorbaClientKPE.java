package itransport.oim.oie.corba.client;

import java.util.Date;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;

import ITransportKPE.LabelData;
import ITransportKPE.TrafficData;
import ITransportKPE.TravelTimeData;
import itransport.IR;
import itransport.KPEEqtStatusSeqHolder;
import itransport.oim.kpeintf.corba.OI_KPE_Interface;
import itransport.oim.kpeintf.corba.OI_KPE_InterfaceHelper;
import itransport.oim.oie.intf.kpe.KPEEqtHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.oim.oie.util.sys.System_ID;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: This is the CORBA client of KPE interface.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003-2005
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Wang Dongyun
 * @version 1.0, 01 Mar 2005
 */

public class CorbaClientKPE {
	private static OI_KPE_Interface _intf = null;
	private static boolean _ready = false;

	private static Logger log = Logger.getLogger(CorbaClientKPE.class);

	public static boolean isReady() {
		return _ready;
	}

	public static void setReady(boolean ready) {
		_ready = ready;
	}

	public static boolean init() {
		String fullname = null;
		try {
			NamingContextExt context = GlobalVars.getNamingContext();

			// we can also resolve the name in one step:
			fullname = Configs.getProjectContextName() + "/" + Configs.getKPEContextName() + "/"
					+ Configs.getOI_KPEInterfaceName();
			log.info("Init CorbaClientKPE, fullname=" + fullname);

			NameComponent[] ns_fullname = context.to_name(fullname);
			org.omg.CORBA.Object obj = context.resolve(ns_fullname);

			_intf = OI_KPE_InterfaceHelper.narrow(obj);
			_intf.OK_Ping();
			_ready = true;
			log.info("Init CorbaClientKPE success:" + fullname);
		} catch (Exception e) {
			_ready = false;
			ErrorHandling.CorbaClientInitError(System_ID.KPE_MCE_INTERFACE, "Init CorbaClientKPE Failed, Try Again");
		}
		return _ready;
	}

	public static int OK_Ping() {
		if (!_ready) {
			log.error("OK_Ping(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			// from the return value we know if KPE is down
			int kpelink = _intf.OK_Ping();
			log.debug("OK_Ping(), ret=" + kpelink);

			if (kpelink == GlobalVars.RETURN_SUCCESS) { // kpe interface link is
														// ok
				if (SystemStatusHandling.KPE_Linkup()) {
					log.debug("OK_Ping(), ret=" + kpelink + ", KPE Linkup");
					KPEEqtHandling.KPE_Linkup();
				}
				return GlobalVars.RETURN_SUCCESS;
			} else {
				if (SystemStatusHandling.KPE_Linkdown()) {
					log.warn("OK_Ping(), ret=" + kpelink + ", KPE Down");
				}
				return GlobalVars.RETURN_FAILED;
			}
		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static void OK_ShutDown() {
		log.info("OK_ShutDown() Start");
		// to shut down KPE Interface
		if (!_ready) {
			log.error("OK_ShutDown(), CorbaClientKPE not Ready");
			return;
		}

		try {
			_intf.OK_ShutDown();
			log.info("OK_ShutDown() End");
		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
		}
	}

	public static int OK_IR(IR ir) {// called from IR_ToKPE_Buffer
		log.info("OK_IR() Start, IR ID=" + ir.irmain.IR_ID);
		if (!_ready) {
			log.error("OK_IR(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OK_IR(ir);
			log.info("OK_IR() End, ret=" + ret);
			return ret;

		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OK_VMS_Display(String equipmentID, String bitmapDisplay, String textDisplay) {
		log.info("OK_VMS_Display() Start, Eqt ID=" + equipmentID + ", Bitmap=" + bitmapDisplay + ", TestDisp="
				+ textDisplay);
		if (!_ready) {
			log.error("OK_VMS_Display(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OK_VMS_Display(equipmentID, bitmapDisplay, textDisplay);
			log.info("OK_VMS_Display() End, ret=" + ret);
			return ret;

		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OK_VMS_Status(String equipmentID, boolean status) {
		log.info("OK_VMS_Status() Start, Eqt ID=" + equipmentID + ", Status=" + status);
		if (!_ready) {
			log.error("OK_VMS_Status() End, CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OK_VMS_Status(equipmentID, status);
			log.info("OK_VMS_Status() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OK_PTZ_Status(String equipmentID, boolean status) {
		log.info("OK_PTZ_Status() Start, Eqt ID=" + equipmentID + ", Status=" + status);
		if (!_ready) {
			log.error("OK_PTZ_Status(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OK_PTZ_Status(equipmentID, status);
			log.info("OK_PTZ_Status() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OK_IR_Recommended_Action(int irID, int ipID, String action) {// todo
																					// KPE
		log.info("OK_IR_Recommended_Action() Start, IR ID=" + irID + ", IP ID=" + ipID + ", Action=" + action);
		if (!_ready) {
			log.error("OK_IR_Recommended_Action(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OK_IR_Recommended_Action(irID, ipID, action);
			log.info("OK_IR_Recommended_Action() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OK_Update_Label_Config(short labelCategory, LabelData[] data) {
		log.info("OK_Update_Label() Start, Category=" + labelCategory + ", Data Len=" + data.length);
		if (!_ready) {
			log.error("OK_Update_Label(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OK_Update_Label_Config(labelCategory, data);
			log.info("OK_Update_Label() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OK_TravelTime(long dateTime, TravelTimeData[] data) {
		log.info("OK_TravelTime() Start, dateTime=" + new Date(dateTime) + ", Data Len=" + data.length);
		if (!_ready) {
			log.error("OK_TravelTime(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OK_TravelTime(dateTime, data);
			log.info("OK_TravelTime() End, ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OK_FusedTrafficData(long dateTime, TrafficData[] data) {
		log.info("OK_FusedTrafficData() Start, dateTime=" + new Date(dateTime) + ", Data Len=" + data.length);
		if (!_ready) {
			log.error("OK_FusedTrafficData(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OK_FusedTrafficData(dateTime, data);
			log.info("OK_FusedTrafficData() ret=" + ret);
			return ret;
		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int OK_GetEqtStatus(KPEEqtStatusSeqHolder statusList) {// for
																			// IW
																			// to
																			// get
																			// all
																			// current
																			// equipment
																			// status
		log.info("OK_GetEqtStatus() Start");
		if (!_ready) {
			log.error("OK_GetEqtStatus(), CorbaClientKPE not Ready");
			return GlobalVars.RETURN_FAILED;
		}

		try {
			int ret = _intf.OK_GetEqtStatus(statusList);
			log.info("OK_GetEqtStatus() End, ret=" + ret + ", statusList.length=" + statusList.value.length);
			return ret;
		} catch (Exception e) {
			ErrorHandling.KPECorbaError(e);
			_ready = false;
			return GlobalVars.RETURN_FAILED;
		}
	}
}
