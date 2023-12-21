package itransport.oim.oie.ir;

import java.sql.SQLException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.log4j.Logger;

import itransport.T_ELS;
import itransport.oim.oie.corba.client.CorbaClientEMAS;
import itransport.oim.oie.corba.client.CorbaClientEMAS2;
import itransport.oim.oie.db.ope.DB_IR_Failed_ID;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.GuardedQueue;

/**
 * <p>
 * Title:
 * </p>
 * <p>
 * Description: When a new IR created, we also save to EMAS for getting it back
 * in fallback mode. This buffer runs in a seperate thread to call EMAS
 * Interface2. So we can process IR handling when EMAS is very slow or event
 * shutdown
 * 
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chen Gang
 * @version 1.0, 10 Jun 2003
 */
public class IR_ToEMAS_Buffer implements Runnable {
	private static Logger log = Logger.getLogger(IR_ToEMAS_Buffer.class);
	private GuardedQueue _queue = new GuardedQueue(2000);
	private Set<Integer> _ir_failed = new HashSet<Integer>(); // to remember all
																// IR ID which
																// is failed to
																// send to EMAS

	public void sendNewToEMAS(IR_Item item) {
		item.setWaitingELS(true);
		_queue.put(item);
	}

	public void sendUpdateToEMAS(IR_Item item) {
		item.setWaitingELS(true);
		_queue.put(item);
	}

	public void sendCloseToEMAS(IR_Item item) {
		item.setWaitingELS(true);
		_queue.put(item);
	}

	private boolean action_new(IR_Item item) {
		log.debug("IR_ToEMAS_Buffer.actionNew(), IR ID=" + item.getIR() + ", ELS ID1=" + item.getELSID1() + ", ELS ID2="
				+ item.getELSID2());

		// for a new IR, we need to get ELS ID1, ELS ID2 and cause ELS ID (if
		// any) for ELS1 from EMAS
		T_ELS[] els = item.splitIR();

		if (els.length == 2) { // to create 2 els
			return action_new2(item, els[0], els[1]);
		} else { // to create one els
			return action_new1(item, els[0]);
		}
	}

	private boolean action_new1(IR_Item item, T_ELS els1) {
		log.debug("IR_ToEMAS_Buffer.action_new1(), IR ID=" + item.getIR_ID());

		int els_id1 = CorbaClientEMAS2.OE_ELS_Creation(els1);

		if (els_id1 > 0) {
			CorbaClientEMAS.OE_ELS_ID_Update(els_id1);

			log.debug("IR_ToEMAS_Buffer.action_new1(), ELS 1 Create Success, IR ID=" + item.getIR_ID());
			// after we get els id back from EMAS, set it
			item.setELSID1(els_id1);
			item.setELSID2(IR_Item.INVALID_ELS_ID);

			item.informIWsELSIDs();
			item.updateELSIDsToDB();

			// in fallback mode, send ap request msg to emas interface1
//			if (GlobalVars.isFallbackMode()) {
//				if (APHandling.isAPAvaiable()) {
//					item.requestAP_ELS1(els_id1);
//					item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//					item.sendIRKeyToAllCCMs();
//				} else {
//					item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//					item.sendIRKeyToAllCCMs();
//				}
//			}
			return true;
		} else {
			log.debug("IR_ToEMAS_Buffer.action_new1(), ELS 1 Create Failed, IR ID=" + item.getIR_ID());
			item.setELSID1(IR_Item.INVALID_ELS_ID);
			item.setELSID2(IR_Item.INVALID_ELS_ID);
			ErrorHandling.OracleServiceError(els_id1);

			item.informIWsELSIDs();
			return false;
		}
	}

	private boolean action_new2(IR_Item item, T_ELS els1, T_ELS els2) {
		log.debug("IR_ToEMAS_Buffer.action_new2(), IR ID=" + item.getIR_ID());
		int els_id1 = IR_Item.INVALID_ELS_ID;
		int els_id2 = IR_Item.INVALID_ELS_ID;

		els_id1 = CorbaClientEMAS2.OE_ELS_Creation(els1);

		if (els_id1 > 0) {
			CorbaClientEMAS.OE_ELS_ID_Update(els_id1);

			log.debug("IR_ToEMAS_Buffer.action_new2(), ELS 1 Create Success, IR ID=" + item.getIR_ID());
			// after we get els id back from EMAS, set it
			item.setELSID1(els_id1);
			els2.CauseELS = els1.ELSID; // now we have els id 1, so set CauseELS
										// of els 2

			els_id2 = CorbaClientEMAS2.OE_ELS_Creation(els2);

			if (els_id2 > 0) {
				CorbaClientEMAS.OE_ELS_ID_Update(els_id2);

				log.debug("IR_ToEMAS_Buffer.action_new2(), ELS 2 Create Success, IR ID=" + item.getIR_ID());
				// then tell IWs the new els id(s)
				item.setELSID2(els_id2);

				item.informIWsELSIDs();
				// save the els ids return from EMAS interface2 into database
				item.updateELSIDsToDB();

				// in fallback mode, send ap request msg to emas interface1
//				if (GlobalVars.isFallbackMode()) {
//					if (APHandling.isAPAvaiable()) {
//						item.requestAP_ELS1(els_id1);
//						item.requestAP_ELS2(els_id2);
//
//						item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//						item.sendIRKeyToAllCCMs();
//					} else {
//						item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//						item.sendIRKeyToAllCCMs();
//					}
//				}
				return true;
			} else {
				// els_id2<0
				log.debug("IR_ToEMAS_Buffer.action_new2(), ELS1 Create Success, But ELS 2 Create Failed, IR ID="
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
			log.debug("IR_ToEMAS_Buffer.action_new2(), ELS 1 Create Failed, IR ID=" + item.getIR_ID());
			item.setELSID1(IR_Item.INVALID_ELS_ID);
			item.setELSID2(IR_Item.INVALID_ELS_ID);
			item.informIWsELSIDs();

			ErrorHandling.OracleServiceError(els_id1);
			return false;
		}
	}

	private boolean action_update(IR_Item item) {
		log.debug("IR_ToEMAS_Buffer.action_update(), IR ID=" + item.getIR() + ", ELS ID1=" + item.getELSID1()
				+ ", ELS ID2=" + item.getELSID2());
		T_ELS[] els = item.splitIR();

		if (item.getELSID1() == IR_Item.INVALID_ELS_ID) {
			log.debug("IR_ToEMAS_Buffer.action_update(), ELS ID1 is Invalid, to call action_new(), IR ID="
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
		log.debug("IR_ToEMAS_Buffer.action_update1(), IR ID=" + item.getIR_ID());

		int ret1 = CorbaClientEMAS2.OE_UpdateELS(els1);

		if (ret1 == GlobalVars.RETURN_SUCCESS) {
			CorbaClientEMAS.OE_ELS_ID_Update(els1.ELSID);

			log.debug("IR_ToEMAS_Buffer.action_update1(), ELS1 Update Success, IR ID=" + item.getIR_ID());
			item.informIWsELSIDs();
//			if (GlobalVars.isFallbackMode()) {
//				if (APHandling.isAPAvaiable()) {
//					item.requestAP_ELS1(els1.ELSID);
//					item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//					item.sendIRKeyToAllCCMs();
//				} else {
//					item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//					item.sendIRKeyToAllCCMs();
//				}
//			}
			return true;
		} else {
			log.debug("IR_ToEMAS_Buffer.action_update1(), ELS1 Update Failed, IR ID=" + item.getIR_ID());
			item.informIWsELSIDs();
			ErrorHandling.OracleServiceError(ret1);
			return false;
		}
	}

	private boolean action_update1_delete2(IR_Item item, T_ELS els1) {
		log.debug("IR_ToEMAS_Buffer.action_update1_delete2(), IR ID=" + item.getIR_ID());
		int ret1, ret2;

		ret2 = CorbaClientEMAS2.OE_ELS_Deletion(item.getELSID2());

		if (ret2 == GlobalVars.RETURN_SUCCESS) {
			CorbaClientEMAS.OE_ELS_ID_Update(item.getELSID2());

			log.debug("IR_ToEMAS_Buffer.action_update1_delete2(), ELS 2 Delete Success, IR ID=" + item.getIR_ID());
			// els id2 deleted, so the corresponding field in ir item and
			// datebase set to invalide.
			item.setELSID2(IR_Item.INVALID_ELS_ID);

			item.updateELSIDsToDB();

			ret1 = CorbaClientEMAS2.OE_UpdateELS(els1);

			item.informIWsELSIDs();

			if (ret1 == GlobalVars.RETURN_SUCCESS) {
				CorbaClientEMAS.OE_ELS_ID_Update(els1.ELSID);

				log.debug("IR_ToEMAS_Buffer.action_update1_delete2(), ELS 1 Update Success, IR ID=" + item.getIR_ID());

//				if (GlobalVars.isFallbackMode()) {
//					if (APHandling.isAPAvaiable()) {
//						item.requestAP_ELS1(els1.ELSID);
//						item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//						item.sendIRKeyToAllCCMs();
//					} else {
//						item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//						item.sendIRKeyToAllCCMs();
//					}
//				}
				return true;
			} else {
				log.debug("IR_ToEMAS_Buffer.action_update1_delete2(), ELS 1 Update Failed, IR ID=" + item.getIR_ID());
				// delete els2 success, but update els1 failed
				ErrorHandling.OracleServiceError(ret1);
				return false;
			}
		} else {
			log.debug("IR_ToEMAS_Buffer.action_update1_delete2(), ELS 2 Delete Failed, IR ID=" + item.getIR_ID());
			item.informIWsELSIDs();
			ErrorHandling.OracleServiceError(ret2);
			return false;
		}
	}

	private boolean action_update12(IR_Item item, T_ELS els1, T_ELS els2) {
		// both els have valid id, so only to call update
		log.debug("IR_ToEMAS_Buffer.action_update12(), IR ID=" + item.getIR_ID());

		// first update els1
		int ret1, ret2;
		els2.CauseELS = els1.ELSID; // now we have els id 1, so set CauseELS of
									// els 2

		ret1 = CorbaClientEMAS2.OE_UpdateELS(els1);
		ret2 = CorbaClientEMAS2.OE_UpdateELS(els2);

		item.informIWsELSIDs();

		if (ret1 == GlobalVars.RETURN_SUCCESS && ret2 == GlobalVars.RETURN_SUCCESS) {
			CorbaClientEMAS.OE_ELS_ID_Update(els1.ELSID);
			CorbaClientEMAS.OE_ELS_ID_Update(els2.ELSID);

			log.debug("IR_ToEMAS_Buffer.action_update12(), Update ELS1, ELS2 Success, IR ID=" + item.getIR_ID());

//			if (GlobalVars.isFallbackMode()) {
//				if (APHandling.isAPAvaiable()) {
//					item.requestAP_ELS1(els1.ELSID);
//					item.requestAP_ELS2(els2.ELSID);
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
			if (ret1 < 0) { // ret1 < 0 means calling emas interface2 failed
				log.debug("IR_ToEMAS_Buffer.action_update12(), Update ELS1 Failed, IR ID=" + item.getIR_ID());
				ErrorHandling.OracleServiceError(ret1);
			} else {
				CorbaClientEMAS.OE_ELS_ID_Update(els1.ELSID);
			}

			if (ret2 < 0) {
				log.debug("IR_ToEMAS_Buffer.action_update12(), Update ELS2 Failed, IR ID=" + item.getIR_ID());
				ErrorHandling.OracleServiceError(ret2);
			} else {
				CorbaClientEMAS.OE_ELS_ID_Update(els2.ELSID);
			}

			return false;
		}
	}

	private boolean action_update1_new2(IR_Item item, T_ELS els1, T_ELS els2) {
		// els1 need update and els2 need to create
		log.debug("IR_ToEMAS_Buffer.action_update1_new2(), IR ID=" + item.getIR_ID());

		els2.CauseELS = els1.ELSID; // now we have els id 1, so set CauseELS of
									// els 2
		// first update els1
		int ret1, ret2;
		ret1 = CorbaClientEMAS2.OE_UpdateELS(els1);

		if (ret1 == GlobalVars.RETURN_SUCCESS) {
			CorbaClientEMAS.OE_ELS_ID_Update(els1.ELSID);

			log.debug("IR_ToEMAS_Buffer.action_update1_new2(), Update ELS1 Success, IR ID=" + item.getIR_ID());
			// then create els2
			ret2 = CorbaClientEMAS2.OE_ELS_Creation(els2);

			if (ret2 > 0) {
				CorbaClientEMAS.OE_ELS_ID_Update(ret2);

				log.debug("IR_ToEMAS_Buffer.action_update1_new2(), Create ELS2 Success, IR ID=" + item.getIR_ID());
				item.setELSID2(ret2);
				els2.ELSID = ret2;

				item.updateELSIDsToDB();
				// then tell IWs the new els id(s)
				item.informIWsELSIDs();

//				if (GlobalVars.isFallbackMode()) {
//					if (APHandling.isAPAvaiable()) {
//						item.requestAP_ELS1(els1.ELSID);
//						item.requestAP_ELS2(els2.ELSID);
//
//						item.setIFM_Status(IPHandling.IP_REQUEST_IN_PROGRESS);
//						item.sendIRKeyToAllCCMs();
//					} else {
//						item.setIFM_Status(IPHandling.IP_NOT_AVAILABLE);
//						item.sendIRKeyToAllCCMs();
//					}
//				}
				return true;
			} else { // ret2 < 0 means calling emas interface2 failed
				log.debug("IR_ToEMAS_Buffer.action_update1_new2(), Create ELS2 Failed, IR ID=" + item.getIR_ID());
				item.informIWsELSIDs();
				ErrorHandling.OracleServiceError(ret2);
				return false;
			}
		} else { // ret1 < 0 means calling emas interface2 failed
			log.debug("IR_ToEMAS_Buffer.action_update1_new2(), Update ELS1 Failed, IR ID=" + item.getIR_ID());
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
				// IW operator calls IR update--Chen Gang, Nov. 2, 2004
				if (!item.isSTIR() && !item.isKPEIR() && !item.isMCEIR()) {
					IRHandling.copyELSIDs(item);
					if (item.getELSID1() == IR_Item.INVALID_ELS_ID) { // ELS
																		// ID1
																		// invalid,
																		// to
																		// call
																		// new
						// if this time call EMAS interface2 failed, remember
						// the IR ID
						if (!action_new(item)) {
							rememberID(item.getIR_ID());
						}
					} else { // ELS ID1 valid, to call update
						// if this time call EMAS interface2 failed, remember
						// the IR ID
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

	// remember all ir id which is failed to save to EMAS interface2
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

	// remember all ir id which is failed to save to EMAS interface2
	private synchronized void removeFailedIDFromDB(int ir_id) {
		try {
			DB_IR_Failed_ID.delete(ir_id);
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
		}
	}

	public synchronized void synWithEMAS() {
		log.debug("IR_ToEMAS_Buffer.synWithEMAS() Start");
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
				if (item.isSTIR() && !item.isKPEIR() && !item.isMCEIR() && !item.isEAIR()) {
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
		log.debug("IR_ToEMAS_Buffer.synWithEMAS() End");
	}

	private IR_Item getCurrentIRFromBuffer(int ir_id) {
		// get the IR from current buffer
		return IRHandling.getIR_Item(ir_id);
	}

	public IR_ToEMAS_Buffer() {
		Thread d = new Thread(this, "IR_ToEMAS_Buffer");
		d.start();
	}

}
