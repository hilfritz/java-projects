package itransport.oim.oie.ir;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.db.ope.DB_IR_Failed_ID;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.GuardedQueue;
import itransportEA.IncidentData;
import itransportEA.IncidentDataHolder;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When a new EA IR created, we also save to EA for getting it back
 * in fallback mode. This buffer runs in a seperate thread to call EA Interface.
 * So we can process IR handling when EA is very slow or event shutdown
 * 
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * <p>
 * Company: Steria
 * </p>
 * 
 * @author Yao Li
 * @version 1.0, 29 Dec 2010
 */
public class IR_ToEA_Buffer implements Runnable {
	private static Logger log = Logger.getLogger(IR_ToEA_Buffer.class);
	private GuardedQueue _queue = new GuardedQueue(2000);
	private Set<Integer> _ir_failed = new HashSet<Integer>(); // to remember all
																// IR ID which
																// is failed to
																// send to EA

	public void sendNewToEA(IR_Item item) {
		item.setWaitingELS(true);
		_queue.put(item);
	}

	public void sendUpdateToEA(IR_Item item) {
		item.setWaitingELS(true);
		_queue.put(item);
	}

	public void sendCloseToEA(IR_Item item) {
		item.setWaitingELS(true);
		_queue.put(item);
	}

	private boolean action_new(IR_Item item) {
		log.debug("IR_ToEA_Buffer.actionNew(), IR ID=" + item.getIR().irmain.IR_ID + ", ELS ID1=" + item.getELSID1()
				+ ", ELS ID2=" + item.getELSID2());

		IncidentData ir = item.getEAIr();

		return action_new1(item, ir);
	}

	private boolean action_new1(IR_Item item, IncidentData eaIr) {
		log.debug("IR_ToEA_Buffer.action_new1(), IR ID=" + item.getIR_ID());

		IncidentDataHolder eaIrHolder = new IncidentDataHolder();
		eaIrHolder.value = eaIr;
		int ret = CorbaClientEA.OI_EA_IR(eaIrHolder);

		if (ret == GlobalVars.RETURN_SUCCESS) {
			log.debug("IR_ToEA_Buffer.action_new1(), EA IRID Create Success, IR ID=" + item.getIR_ID());
			// after we get els id back from EA, set it
			int eaIrId = eaIrHolder.value.eaIncidentID;
			item.setELSID1(eaIrId);
			item.setELSID2(IR_Item.INVALID_ELS_ID);

			item.informIWsELSIDs();
			item.updateELSIDsToDB();

			// in fallback mode, send ap request msg to ea interface1
//			if (GlobalVars.isFallbackMode()) {
//				if (APHandling.isAPAvaiable()) {
//					item.requestAP_ELS1(eaIrId);
//					item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//					item.sendIRKeyToAllCCMs();
//				} else {
//					item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//					item.sendIRKeyToAllCCMs();
//				}
//			}
			return true;
		} else {
			log.error("IR_ToEA_Buffer.action_new1(), ELS 1 Create Failed, IR ID=" + item.getIR_ID());
			item.setELSID1(IR_Item.INVALID_ELS_ID);
			item.setELSID2(IR_Item.INVALID_ELS_ID);

			item.informIWsELSIDs();
			return false;
		}
	}

	private boolean action_update(IR_Item item) {
		log.debug("IR_ToEA_Buffer.action_update(), IR ID=" + item.getIR().irmain.IR_ID + ", ELS ID1=" + item.getELSID1()
				+ ", ELS ID2=" + item.getELSID2());
		IncidentData eaIr = item.getEAIr();

		return action_update1(item, eaIr);
	}

	private boolean action_update1(IR_Item item, IncidentData eaIr) {
		log.debug("IR_ToEA_Buffer.action_update1(), IR ID=" + item.getIR_ID());

		IncidentDataHolder eaIrHolder = new IncidentDataHolder();
		eaIrHolder.value = eaIr;
		int ret1 = CorbaClientEA.OI_EA_IR(eaIrHolder);

		if (ret1 == GlobalVars.RETURN_SUCCESS) {
			log.debug("IR_ToEA_Buffer.action_update1(), ELS1 Update Success, IR ID=" + item.getIR_ID());
			item.informIWsELSIDs();
//			if (GlobalVars.isFallbackMode()) {
//				if (APHandling.isAPAvaiable()) {
//					item.requestAP_ELS1(eaIrHolder.value.eaIncidentID);
//					item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//					item.sendIRKeyToAllCCMs();
//				} else {
//					item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//					item.sendIRKeyToAllCCMs();
//				}
//			}
			return true;
		} else {
			log.error("IR_ToEA_Buffer.action_update1(), ELS1 Update Failed, IR ID=" + item.getIR_ID());
			item.informIWsELSIDs();
			return false;
		}

	}

	@Override
	public void run() {
		while (true) {
			try {

				IR_Item item = (IR_Item) _queue.get();
				// Note: here to call copyELSIDs(), because the ELS IDs may come
				// later than
				// IW operator calls IR update--Chen Gang, Nov. 2, 2004
				if (item.isEAIR()) {
					IRHandling.copyELSIDs(item);
					if (item.getELSID1() == IR_Item.INVALID_ELS_ID) { // ELS
																		// ID1
																		// invalid,
																		// to
																		// call
																		// new
						// if this time call EA interface2 failed, remember the
						// IR ID
						if (!action_new(item)) {
							rememberID(item.getIR_ID());
						}
					} else { // ELS ID1 valid, to call update
								// if this time call EA interface failed,
								// remember the IR ID
						if (!action_update(item)) {
							rememberID(item.getIR_ID());
						}
					}

				} // if
			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	} // run

	// remember all ir id which is failed to save to EA interface
	private synchronized void rememberID(int ir_id) {
		Integer key = new Integer(ir_id);

		if (!_ir_failed.add(key)) { // if the key is NOT already in the set,
									// save it to db
			try {
				DB_IR_Failed_ID.save(ir_id);
			} catch (SQLException e) {
				ErrorHandling.DBError(e);
			}
		}
	}

	// remember all ir id which is failed to save to EA interface
	private synchronized void removeFailedIDFromDB(int ir_id) {
		try {
			DB_IR_Failed_ID.delete(ir_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public synchronized void synWithEA() {
		log.debug("IR_ToEA_Buffer.synWithEA() Start");
		try {
			List<Integer> list = DB_IR_Failed_ID.getAll();
			_ir_failed.addAll(list);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}

		Iterator<Integer> it = _ir_failed.iterator();
		while (it.hasNext()) {
			int ir_id = (it.next()).intValue();
			// fist get this ir from current buffer
			IR_Item item = getCurrentIRFromBuffer(ir_id);
			if (item != null) {
				if (item.isEAIR()) {
					if (item.getELSID1() == IR_Item.INVALID_ELS_ID) {
						if (action_new(item)) {
							it.remove();
							removeFailedIDFromDB(ir_id);
						}
					} else if (action_update(item)) {
						it.remove();
						removeFailedIDFromDB(ir_id);
					}
				}
			}
		} // while
		log.debug("IR_ToEA_Buffer.synWithEA() End");
	}

	private IR_Item getCurrentIRFromBuffer(int ir_id) {
		// get the IR from current buffer
		return IRHandling.getIR_Item(ir_id);
	}

	public IR_ToEA_Buffer() {
		Thread d = new Thread(this, "IR_ToEA_Buffer");
		d.start();
	}
}
