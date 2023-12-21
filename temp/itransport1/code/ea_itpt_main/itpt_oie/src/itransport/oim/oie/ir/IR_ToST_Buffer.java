package itransport.oim.oie.ir;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.T_ELS;
import itransport.oim.oie.corba.client.CorbaClientST;
import itransport.oim.oie.db.ope.DB_IR_Failed_ID;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.GuardedQueue;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When a new IR created, we also save to ST for getting it back in
 * fallback mode. This buffer runs in a seperate thread to call ST Interface. So
 * we can process IR handling when ST is very slow or event shutdown
 * 
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: Stee
 * </p>
 * 
 * @author Yang xiaobo
 * @version JAN 2007
 */
public class IR_ToST_Buffer implements Runnable {
	private static Logger log = Logger.getLogger(IR_ToST_Buffer.class);
	private GuardedQueue _queue = new GuardedQueue(2000);
	private Set<Integer> _ir_failed = new HashSet<Integer>(); // to remember all
																// IR ID which
																// is failed to
																// send to ST

	public void sendNewToST(IR_Item item) {
		item.setWaitingELS(true);
		_queue.put(item);
	}

	public void sendUpdateToST(IR_Item item) {
		item.setWaitingELS(true);
		_queue.put(item);
	}

	public void sendCloseToST(IR_Item item) {
		item.setWaitingELS(true);
		_queue.put(item);
	}

	private boolean action_new(IR_Item item) {
		log.debug("IR_ToST_Buffer.actionNew(), IR ID=" + item.getIR().irmain.IR_ID + ", ELS ID1=" + item.getELSID1()
				+ ", ELS ID2=" + item.getELSID2());

		// for a new IR, we need to get ELS ID1, ELS ID2 and cause ELS ID (if
		// any) for ELS1 from ST
		T_ELS[] els = item.splitIR();

		if (els.length == 2) { // to create 2 els
			return action_new2(item, els[0], els[1]);
		} else { // to create one els
			return action_new1(item, els[0]);
		}
	}

	private boolean action_new1(IR_Item item, T_ELS els1) {
		log.debug("IR_ToST_Buffer.action_new1(), IR ID=" + item.getIR_ID());

		int cause_ir_id = item.getCauseIRID();

		if (cause_ir_id != IR_Item.INVALIDE_IR_ID) {
			cause_ir_id = (int) item.getELSCauseID_ST(cause_ir_id);
			els1.CauseELS = cause_ir_id;
		}

		int els_id1 = CorbaClientST.OS_IR(els1);

		if (els_id1 > 0) {
			log.debug("IR_ToST_Buffer.action_new1(), ELS 1 Create Success, IR ID=" + item.getIR_ID());
			// after we get els id back from ST, set it
			item.setELSID1(els_id1);
			item.setELSID2(IR_Item.INVALID_ELS_ID);

			item.informIWsELSIDs();
			item.updateELSIDsToDB();

			// in fallback mode, send ap request msg to ST interface1
//			if (GlobalVars.isFallbackMode()) {
//				if (APHandling.isAPAvaiable_ST()) {
//					item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//					item.requestAP_ELS_ST(els_id1);
//					item.sendIRKeyToAllCCMs();
//				} else {
//					item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//					item.sendIRKeyToAllCCMs();
//				}
//			}
			return true;
		} else {
			log.debug("IR_ToST_Buffer.action_new1(), ELS 1 Create Failed, IR ID=" + item.getIR_ID());
			item.setELSID1(IR_Item.INVALID_ELS_ID);
			item.setELSID2(IR_Item.INVALID_ELS_ID);
			ErrorHandling.OracleServiceError(els_id1);

			item.informIWsELSIDs();
			return false;
		}
	}

	private boolean action_new2(IR_Item item, T_ELS els1, T_ELS els2) {
		log.debug("IR_ToST_Buffer.action_new2(), IR ID=" + item.getIR_ID());
		int els_id1 = IR_Item.INVALID_ELS_ID;
		int els_id2 = IR_Item.INVALID_ELS_ID;

		els_id1 = CorbaClientST.OS_IR(els1);

		if (els_id1 > 0) {
			log.debug("IR_ToST_Buffer.action_new2(), ELS 1 Create Success, IR ID=" + item.getIR_ID());
			// after we get els id back from ST, set it
			item.setELSID1(els_id1);
			els2.CauseELS = els1.ELSID; // now we have els id 1, so set CauseELS
										// of els 2

			els_id2 = CorbaClientST.OS_IR(els2);

			if (els_id2 > 0) {
				log.debug("IR_ToST_Buffer.action_new2(), ELS 2 Create Success, IR ID=" + item.getIR_ID());
				// then tell IWs the new els id(s)
				item.setELSID2(els_id2);

				item.informIWsELSIDs();
				// save the els ids return from ST interface2 into database
				item.updateELSIDsToDB();

				// in fallback mode, send ap request msg to ST interface1
//				if (GlobalVars.isFallbackMode()) {
//					if (APHandling.isAPAvaiable_ST()) {
//
//						item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//						item.requestAP_ELS_ST(els_id1);
//						item.requestAP_ELS_ST(els_id2);
//
//						item.sendIRKeyToAllCCMs();
//					} else {
//						item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//						item.sendIRKeyToAllCCMs();
//					}
//				}
				return true;
			} else {
				// els_id2<0
				log.debug("IR_ToST_Buffer.action_new2(), ELS1 Create Success, But ELS 2 Create Failed, IR ID="
						+ item.getIR_ID());
				// els1 success, but els_id2 create failed
				item.setELSID2(IR_Item.INVALID_ELS_ID);
				ErrorHandling.OracleServiceError(els_id2);

				item.updateELSIDsToDB();
				item.informIWsELSIDs();
				return false;
			}
		} else {
			// els1<0, els id1 create failed
			log.debug("IR_ToST_Buffer.action_new2(), ELS 1 Create Failed, IR ID=" + item.getIR_ID());
			item.setELSID1(IR_Item.INVALID_ELS_ID);
			item.setELSID2(IR_Item.INVALID_ELS_ID);
			item.informIWsELSIDs();

			ErrorHandling.OracleServiceError(els_id1);
			return false;
		}
	}

	private boolean action_update(IR_Item item) {
		log.debug("IR_ToST_Buffer.action_update(), IR ID=" + item.getIR().irmain.IR_ID + ", ELS ID1=" + item.getELSID1()
				+ ", ELS ID2=" + item.getELSID2());
		T_ELS[] els = item.splitIR();

		if (item.getELSID1() == IR_Item.INVALID_ELS_ID) {
			log.debug("IR_ToST_Buffer.action_update(), ELS ID1 is Invalid, to call action_new(), IR ID="
					+ item.getIR_ID());
			return action_new(item);
		}

		if (els.length == 2) {
			if (els[1].ELSID == IR_Item.INVALID_ELS_ID) {
				return action_update1_new2(item, els[0], els[1]); // update els1
																	// and new
																	// els2
			} else {
				return action_update12(item, els[0], els[1]); // update both
																// els1 and els2
			}
		} else {
			if (item.getELSID2() != IR_Item.INVALID_ELS_ID) {
				return action_update1_delete2(item, els[0]); // els2 now deleted
			} else {
				return action_update1(item, els[0]); // only one els (els1) to
														// update
			}
		}
	}

	private boolean action_update1(IR_Item item, T_ELS els1) {
		log.debug("IR_ToST_Buffer.action_update1(), IR ID=" + item.getIR_ID());

		int cause_ir_id = item.getCauseIRID();

		if (cause_ir_id != IR_Item.INVALIDE_IR_ID) {
			cause_ir_id = (int) item.getELSCauseID_ST(cause_ir_id);
			els1.CauseELS = cause_ir_id;
		}

		int ret1 = CorbaClientST.OS_IR(els1);

		// if (ret1 == GlobalVars.RETURN_SUCCESS) {
		if (ret1 > 0) {
			log.debug("IR_ToST_Buffer.action_update1(), ELS1 Update Success, IR ID=" + item.getIR_ID());
			item.informIWsELSIDs();
//			if (GlobalVars.isFallbackMode()) {
//				if (APHandling.isAPAvaiable_ST()) {
//
//					item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//					item.requestAP_ELS_ST(els1.ELSID);
//
//					item.sendIRKeyToAllCCMs();
//				} else {
//					item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//					item.sendIRKeyToAllCCMs();
//				}
//			}
			return true;
		} else {
			log.debug("IR_ToST_Buffer.action_update1(), ELS1 Update Failed, IR ID=" + item.getIR_ID());
			item.informIWsELSIDs();
			ErrorHandling.OracleServiceError(ret1);
			return false;
		}
	}

	private boolean action_update1_delete2(IR_Item item, T_ELS els1) {
		log.debug("IR_ToST_Buffer.action_update1_delete2(), IR ID=" + item.getIR_ID());
		int ret1, ret2;

		ret2 = CorbaClientST.OS_IR_Finished(item.getELSID2());

		if (ret2 == GlobalVars.RETURN_SUCCESS) {
			log.debug("IR_ToST_Buffer.action_update1_delete2(), ELS 2 Delete Success, IR ID=" + item.getIR_ID());
			// els id2 deleted, so the corresponding field in ir item and
			// datebase set to invalide.
			item.setELSID2(IR_Item.INVALID_ELS_ID);

			item.updateELSIDsToDB();

			ret1 = CorbaClientST.OS_IR(els1);

			item.informIWsELSIDs();

			// if (ret1 == GlobalVars.RETURN_SUCCESS) {
			if (ret1 > 0) {
				log.debug("IR_ToST_Buffer.action_update1_delete2(), ELS 1 Update Success, IR ID=" + item.getIR_ID());

//				if (GlobalVars.isFallbackMode()) {
//					if (APHandling.isAPAvaiable_ST()) {
//
//						item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//						item.requestAP_ELS_ST(els1.ELSID);
//						item.sendIRKeyToAllCCMs();
//					} else {
//						item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//						item.sendIRKeyToAllCCMs();
//					}
//				}
				return true;
			} else {
				log.debug("IR_ToST_Buffer.action_update1_delete2(), ELS 1 Update Failed, IR ID=" + item.getIR_ID());
				// delete els2 success, but update els1 failed
				ErrorHandling.OracleServiceError(ret1);
				return false;
			}
		} else {
			log.debug("IR_ToST_Buffer.action_update1_delete2(), ELS 2 Delete Failed, IR ID=" + item.getIR_ID());
			item.informIWsELSIDs();
			ErrorHandling.OracleServiceError(ret2);
			return false;
		}
	}

	private boolean action_update12(IR_Item item, T_ELS els1, T_ELS els2) {
		// both els have valid id, so only to call update
		log.debug("IR_ToST_Buffer.action_update12(), IR ID=" + item.getIR_ID());

		// first update els1
		int ret1, ret2;
		els2.CauseELS = els1.ELSID; // now we have els id 1, so set CauseELS of
									// els 2

		ret1 = CorbaClientST.OS_IR(els1);
		ret2 = CorbaClientST.OS_IR(els2);

		item.informIWsELSIDs();

		// if (ret1 == GlobalVars.RETURN_SUCCESS && ret2 ==
		// GlobalVars.RETURN_SUCCESS) {
		if (ret1 > 0 && ret2 > 0) {
			log.debug("IR_ToST_Buffer.action_update12(), Update ELS1, ELS2 Success, IR ID=" + item.getIR_ID());

//			if (GlobalVars.isFallbackMode()) {
//				if (APHandling.isAPAvaiable_ST()) {
//
//					item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//					item.requestAP_ELS_ST(els1.ELSID);
//					item.requestAP_ELS_ST(els2.ELSID);
//
//					item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//					item.sendIRKeyToAllCCMs();
//				} else {
//					item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//					item.sendIRKeyToAllCCMs();
//				}
//			}
			return true;
		} else {
			if (ret1 < 0) { // ret1 < 0 means calling ST interface2 failed
				log.debug("IR_ToST_Buffer.action_update12(), Update ELS1 Failed, IR ID=" + item.getIR_ID());
				ErrorHandling.OracleServiceError(ret1);
			}
			if (ret2 < 0) {
				log.debug("IR_ToST_Buffer.action_update12(), Update ELS2 Failed, IR ID=" + item.getIR_ID());
				ErrorHandling.OracleServiceError(ret2);
			}
			return false;
		}
	}

	private boolean action_update1_new2(IR_Item item, T_ELS els1, T_ELS els2) {
		// els1 need update and els2 need to create
		log.debug("IR_ToST_Buffer.action_update1_new2(), IR ID=" + item.getIR_ID());

		els2.CauseELS = els1.ELSID; // now we have els id 1, so set CauseELS of
									// els 2
		// first update els1
		int ret1, ret2;
		ret1 = CorbaClientST.OS_IR(els1);

		log.debug("IR_ToST_Buffer.action_update1_new2(), ret1 value = " + ret1);

		// if (ret1 == GlobalVars.RETURN_SUCCESS) {
		if (ret1 > 0) {
			log.debug("IR_ToST_Buffer.action_update1_new2(), Update ELS1 Success, IR ID=" + item.getIR_ID());
			// then create els2
			ret2 = CorbaClientST.OS_IR(els2);

			log.debug("IR_ToST_Buffer.action_update1_new2(), ret2 value = " + ret2);

			if (ret2 > 0) {
				log.debug("IR_ToST_Buffer.action_update1_new2(), Create ELS2 Success, IR ID=" + item.getIR_ID());
				item.setELSID2(ret2);
				els2.ELSID = ret2;

				item.updateELSIDsToDB();
				// then tell IWs the new els id(s)
				item.informIWsELSIDs();

//				if (GlobalVars.isFallbackMode()) {
//					if (APHandling.isAPAvaiable_ST()) {
//
//						item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//						item.requestAP_ELS_ST(els1.ELSID);
//						item.requestAP_ELS_ST(els2.ELSID);
//
//						item.sendIRKeyToAllCCMs();
//					} else {
//						item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//						item.sendIRKeyToAllCCMs();
//					}
//				}
				return true;
			} else { // ret2 < 0 means calling ST interface2 failed
				log.debug("IR_ToST_Buffer.action_update1_new2(), Create ELS2 Failed, IR ID=" + item.getIR_ID());
				item.informIWsELSIDs();
				ErrorHandling.OracleServiceError(ret2);
				return false;
			}
		} else { // ret1 < 0 means calling ST interface2 failed
			log.debug("IR_ToST_Buffer.action_update1_new2(), Update ELS1 Failed, IR ID=" + item.getIR_ID());
			item.informIWsELSIDs();
			ErrorHandling.OracleServiceError(ret1);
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
				if (item.isSTIR()) {
					IRHandling.copyELSIDs(item);
					if (item.getELSID1() == IR_Item.INVALID_ELS_ID) { // ELS
																		// ID1
																		// invalid,
																		// to
																		// call
																		// new
						// if this time call ST interface failed, remember the
						// IR ID
						if (!action_new(item)) {

							// rememberID(item.getIR_ID());
							item.setIFM_Status(IPHandling.IP_TIME_OUT);
							item.sendIRKeyToAllCCMs();
						}
					} else { // ELS ID1 valid, to call update
								// if this time call ST interface failed,
								// remember the IR ID
						if (!action_update(item)) {

							// rememberID(item.getIR_ID());
							item.setIFM_Status(IPHandling.IP_TIME_OUT);
							item.sendIRKeyToAllCCMs();
						}
					}
				} // if

			} catch (Exception e) {
				ErrorHandling.MiscError(e);
			}
		} // while
	} // run

	// remember all ir id which is failed to save to ST interface2
	private synchronized void removeFailedIDFromDB(int ir_id) {
		try {
			DB_IR_Failed_ID.delete(ir_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public synchronized void synWithST() {
		log.debug("IR_ToST_Buffer.synWithST() Start");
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
				if (item.isSTIR()) {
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
		log.debug("IR_ToST_Buffer.synWithST() End");
	}

	private IR_Item getCurrentIRFromBuffer(int ir_id) {
		// get the IR from current buffer
		return IRHandling.getIR_Item(ir_id);
	}

	public IR_ToST_Buffer() {
		Thread d = new Thread(this, "IR_ToST_Buffer");
		d.start();
	}

}
