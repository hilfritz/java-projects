package itransport.sim.demsim.corba;

/**
 * <p>Title: TI-Hub Application</p>
 * <p>Description: This class is used to implement TEM_DEM interface.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author: Wang DongYun
 * @version 1.0
 */

import itransport.OctetListHolder;
import itransport.SysInfoHolder;
import itransport.structIPCmd;
import itransport.structSIMIR;

import org.apache.log4j.Logger;

public class DEM_SIMImpl extends DEM_SIMPOA {
	private static final Logger log = Logger.getLogger(DEM_SIMImpl.class);
	
	public boolean DS_Activated_IP(final int ir_id, final int ip_id, final long activated_date,
			final structIPCmd[] ap_list) {
		log.info("receive activated IP:" + ir_id);
		return true;
	}

	public boolean DS_IR_New(final structSIMIR ir) {
		log.info("receive IR new:" + ir.id);
		return true;
	}

	public boolean DS_IR_Update(final structSIMIR ir) {
		log.info("receive IR update:" + ir.id);
		return true;
	}

	public boolean DS_IR_Finish(final int ir_id) {
		log.info("receive IR finish:" + ir_id);
		return true;
	}

	public boolean DS_Ping() {
		return true;
	}

	public boolean DS_AppUpgrade(String destination, byte[] appFile) {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean DS_Get_PptyFile(String fileName, OctetListHolder pptyFile) {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean DS_Reload_Property_File(String fileName, byte[] pptyFile) {
		// TODO Auto-generated method stub
		return false;
	}

	public boolean DS_Get_System_Info(short interval, SysInfoHolder sysInfo) {
		// TODO Auto-generated method stub
		return false;
	}
}
