package itransport.oim.oie.intf.emas;

import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.server.CorbaServerEMAS;
import itransport.oim.oie.db.gis.DB_GIS_Tun_Lus_Attr;
import itransport.oim.oie.db.gis.DB_GIS_VMS_Attr;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: After 15 min of OI Engine started, if there is a mode switch
 * from fallback to platform, OIE will send default msg to every equipment (read
 * from table VMS_Default_Msg) provided that the equipment is not controled by
 * IW user during this period.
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
 * @see CorbaServerEMAS
 */

public class T3Handling {
	private static Logger log = Logger.getLogger(T3Handling.class);
	// cmd buffer store all cmd send in t3 handing
	private static T3_CMD_Buffer _cmd_buffer = T3_CMD_Buffer.getInstance();

	// when iw user controll and equipment, the id will store in _controlled_id
	private static Set<String> _controlled_id = new HashSet<String>();

	private static int PRE_INIT = -1; // pre initial status
	private static int INIT = 0; // initial status
	private static int WAIT = 1; // waiting for instruction from IW
	private static int EXECUTING = 2; // t3 executing
	private static int EXECUTED = 3; // t3 executed (finished)
	private static int CANCELLED = 4; // t3 canceled (a DO decide not start the
										// t3)

	private static int _status = PRE_INIT;

	// this function used to get ack from emas.
	// if a cmd id is in buffer (is a T3 cmd) return true
	public synchronized static boolean isT3CMD(String cmd_id) {
		return _cmd_buffer.exists(cmd_id);
	}

	public synchronized static void remove(String cmd_id) {
		_cmd_buffer.delete(cmd_id);
	}

	public static void controlled(String eqt_id, String ctrl_type) {
		// this function should be called when and cmd send to EMAS, whether by
		// remote control,
		// PP or IP execution
		if (_status == PRE_INIT || _status == EXECUTED || _status == CANCELLED) {
			return; // do nothing if T3 finised (executed or cancelled)
		}

		// add the equipment id into buffer so we know this equipment should not
		// be set to default msg
		synchronized (_controlled_id) {
			_controlled_id.add(eqt_id);
		}
	}

	private static boolean isControlled(String eqt_id) {
		synchronized (_controlled_id) {
			return _controlled_id.contains(eqt_id);
		}
	}

	private static void waitToStartOfT3() {
		long len = Configs.getT3Length();
		// len is the time (in seconds) need to wait for the end of T3
		try {
			Thread.sleep(len * 1000);
		} catch (InterruptedException ex) {
		}
	}

	private static String[] getAllOperationalEquipID() {
		log.debug("T3Hanlding getAllOperationalEquipID()");
		// get all equip id which are operational
		String[] vmsID = DB_GIS_VMS_Attr.getAllEquipID();
		String[] lusID = DB_GIS_Tun_Lus_Attr.getAllEquipID();
		String[] equip_id = new String[vmsID.length + lusID.length];

		for (int i = 0; i < vmsID.length; i++) {
			equip_id[i] = vmsID[i];
		}
		for (int i = 0; i < lusID.length; i++) {
			equip_id[vmsID.length + i] = lusID[i];
		}
		log.debug("T3Hanlding getAllOperationalEquipID() end");
		return equip_id;
	}

	public static void init() {
		if (_status != PRE_INIT) {
			return; // T3 only starts one time
		}

		Thread d = new Thread(new Runnable() {
			@Override
			public void run() {
				log.debug("T3Hanlding thread started, Wait Until T3");
				waitToStartOfT3(); // block until T3 starts
				_status = WAIT; // wait for instruction from IW
				CorbaEventChannel.notifyT3ToStart();
			} // run()
		}, "T3Handling");
		d.start();
		_status = INIT;
	}

	public static int start() {
		if (_status == WAIT) {
			_status = EXECUTING;
			log.debug("T3 Begins, To Send Default Msg to EMAS");

			// for every equipmentid, check if we should send default msg to it
			int cnt_id = 1000;
			String[] equip_id = getAllOperationalEquipID();
			for (int i = 0; i < equip_id.length; i++) {
				// if this equipment is not controled by IW user, we send
				// defautl msg to it
				if (!isControlled(equip_id[i])) {
					String class_id = GlobalVars.getClassID(equip_id[i]);

					String ctrl_type = "cdd"; // for TID,TMD and TED, cmd type
												// is always "cdd"
					if (class_id.equals("ttd")) { // for TTD, cmd type is "cdl"
						ctrl_type = "cdl";

					}
					String ctrl_value = GlobalVars.getDefaultMsg(equip_id[i]);

					// generate a unique cmd id for T3 handling
					T3_CMD_Info info = new T3_CMD_Info(equip_id[i], ctrl_type, ctrl_value, cnt_id++);
					String cmd_id = info.getID();
					_cmd_buffer.add(cmd_id, info);

					log.debug("T3Handling, To Call OE_Remote_Control() With CMD ID=" + cmd_id + ",Equip ID="
							+ equip_id[i] + ",Ctrl Value=" + ctrl_value);
					CorbaClientEMAS.OE_Remote_Control(cmd_id, equip_id[i], ctrl_type, ctrl_value);
				} // if
			} // for

			_status = EXECUTED;
			CorbaEventChannel.notifyT3Ended(true); // notify IW that T3 executed
			log.debug("T3 Finishied");
			return GlobalVars.RETURN_SUCCESS;
		} else {
			Exception e = new Exception("T3 Must Be In Waiting Status To Start, But Now Status=" + _status);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public static int cancel() {
		if (_status == WAIT) {
			log.debug("T3 To Be Cancelled");
			_status = CANCELLED;
			CorbaEventChannel.notifyT3Ended(false); // notify IW that T3
													// cancelled
			log.debug("T3 Cancelled");
			return GlobalVars.RETURN_SUCCESS;
		} else {
			Exception e = new Exception("T3 Must Be In Waiting Status To Be Cancelled, But Now Status=" + _status);
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
	}

	public synchronized static void handleCCSAck(String cmd_id, int ack_code) {
		log.debug("Ack from CCS for T3 cmd, id=" + cmd_id);
		T3_CMD_Info info = _cmd_buffer.get(cmd_id);
		info.setCCSAck(ack_code);
		if (info.isAcknowleged()) {
			info.saveAckStatus();
			_cmd_buffer.delete(cmd_id);
		}

	}

	public synchronized static void handleFELSAck(String cmd_id, int ack_code) {
		log.debug("Ack from FELS for T3 cmd, id=" + cmd_id);
		T3_CMD_Info info = _cmd_buffer.get(cmd_id);
		info.setFELSAck(ack_code);
		if (info.isAcknowleged()) {
			info.saveAckStatus();
			_cmd_buffer.delete(cmd_id);

		}
	}

}
