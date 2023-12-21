package itransport.oim.oie.corba.server;

import org.apache.log4j.Logger;
import org.omg.CosNaming.NameComponent;
import org.omg.CosNaming.NamingContextExt;
import org.omg.PortableServer.POA;

import ITransportKPE.TravelTimeData;
import itransport.IR;
import itransport.KPEMCETrafficMeasure;
import itransport.KpeTravelTimeData;
import itransport.oim.oie.corba.KPE_OI_Interface;
import itransport.oim.oie.corba.KPE_OI_InterfaceHelper;
import itransport.oim.oie.corba.KPE_OI_InterfacePOA;
import itransport.oim.oie.corba.client.CorbaClientDEM;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.intf.kpe.KPEEqtHandling;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.ir.IRHandling;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title: OIEngine Framework
 * </p>
 * <p>
 * Description: Wrapper class of kpe_oi CORBA server
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Wang Dongyun
 * @version 1.0, 02 Mar 2005
 */

public class CorbaServerKPE extends KPE_OI_InterfacePOA {

	private static Logger log = Logger.getLogger(CorbaServerKPE.class);

	/**
	 * Call this function to initialize CORBA server for KPE
	 * 
	 * @throws Exception
	 * @return boolean
	 */
	public static boolean init() throws Exception {
		POA my_poa = GlobalVars.getRootPOA();

		CorbaServerKPE servant = new CorbaServerKPE();

		byte[] ap_id = my_poa.activate_object(servant);
		KPE_OI_Interface ap = KPE_OI_InterfaceHelper.narrow(my_poa.id_to_reference(ap_id));

		// get naming context
		NamingContextExt rootContext = GlobalVars.getNamingContext();

		String fullName = Configs.getProjectContextName() + "/" + Configs.getOIContextName() + "/"
				+ Configs.getKPE_OIInterfaceName();

		NameComponent[] ns_name = rootContext.to_name(fullName);
		GlobalVars.bindObject(rootContext, ns_name, ap);

		// activate servant
		my_poa.the_POAManager().activate();
		return true;
	}

	@Override
	public int KO_Ack_Recommendation(int irID, int ipID, short actionTaken) {
		log.info("KO_Ack_Recommendation() Start, IR ID=" + irID + ", IP ID=" + ipID + ", Action=" + actionTaken);
		int ret = IPHandling.handleKPEAck(irID, ipID, actionTaken);
		log.info("KO_Ack_Recommendattion() End, ret=" + ret);
		return ret;
	}

	@Override
	public int KO_KPE_IR(IR ir) {
		log.info("KO_KPE_IR() Start, IR ID=" + ir.irmain.IR_ID + ", ELS ID=" + ir.irmain.ELS_ID1);
		int ret = IRHandling.handleIRFromKPE(ir);
		log.info("KO_KPE() End, ret=" + ret);
		return ret;
	}

	@Override
	public int KO_Traffic_Data(KPEMCETrafficMeasure[] data) {
		log.info("KO_Traffic_Data() Start, Data Len=" + data.length);
		int ret = CorbaClientDEM.OD_KPE_MCE_Traffic_Measure(data);
		log.info("KO_Traffic_Data() End");
		return ret;
	}

	@Override
	public int KO_Signboard_Display(String equipmentID, String bitmapDisplay, String textDisplay) {
		log.info("KO_Signboard_Display() Start, Eqt ID=" + equipmentID + ", Bitmap=" + bitmapDisplay + ", TestDisp="
				+ textDisplay);
		int ret = KPEEqtHandling.KPE_Signboard_Display(equipmentID, bitmapDisplay, textDisplay);
		log.info("KO_Signboard_Display() End, ret=" + ret);
		return ret;
	}

	@Override
	public int KO_Ping() {
		// do nothing here
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int KO_LinkDown() {
		// do nothing, function replaced by OK_Ping()--Chen Gang, Nov. 10, 2005
		log.debug("KO_LinkDown() Start");
		log.info("KO_LinkDown()");
		// SystemStatusHandling.KPE_Linkdown();
		log.debug("KO_LinkDown() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	@Override
	public int KO_LinkUp() {
		// do nothing, function replaced by OK_Ping()--Chen Gang, Nov. 10, 2005
		log.debug("KO_LinkUp() Start");
		log.info("KO_LinkUp()");
		// if(SystemStatusHandling.KPE_Linkup())
		// KPEEqtHandling.KPE_Linkup();
		log.debug("KO_LinkUp() End");
		return GlobalVars.RETURN_SUCCESS;
	}

	/**
	 * KO_Data_Ready, after all equipment data got from KPE, KPE interface call this
	 * function. OIE should tell GIS to refresh all equipments
	 * 
	 * @return int
	 */
	@Override
	public int KO_Data_Ready() {
		return KPEEqtHandling.KPE_Data_Ready();
	}

	/**
	 * KO_Equipment_Refresh, tell GIS to refresh an equipment
	 * 
	 * @param equipmentID String
	 * @return int
	 */
	@Override
	public int KO_Equipment_Refresh(String equipmentID) {
		// only equipment ID is useful, second parameter is dummy
		return KPEEqtHandling.KPE_Eqt_Status(equipmentID, false);
	}

	/**
	 * KO_Signboard_Display_Image, send image to IW to update GIS
	 */
	@Override
	public int KO_Signboard_Display_Image(String equipmentID, byte[] image) {
		return KPEEqtHandling.MCE_Signboard_Image(equipmentID, image);
	}

	@Override
	public int KO_Travel_Time(long date, TravelTimeData[] travelTimeData) {
		if (travelTimeData.length > 0) {
			KpeTravelTimeData[] buffer = new KpeTravelTimeData[travelTimeData.length];

			for (int i = 0; i < travelTimeData.length; i++) {
				KpeTravelTimeData data = new KpeTravelTimeData();
				data.origin = travelTimeData[i].origin;
				data.destination = travelTimeData[i].destination;
				data.travelTime = travelTimeData[i].travelTime;
				buffer[i] = data;
			}

			CorbaClientEMAS.OE_KPE_TravelTime(buffer);
			return GlobalVars.RETURN_SUCCESS;
		} else {
			return GlobalVars.RETURN_SUCCESS;
		}
	}
}
