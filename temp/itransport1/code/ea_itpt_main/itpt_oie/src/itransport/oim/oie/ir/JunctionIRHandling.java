package itransport.oim.oie.ir;

import org.apache.log4j.Logger;

import itransport.Itpt_IR;
import itransport.structPartialIR;
import itransport.oim.oie.ap.APHandling;
import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.ip.IPHandling;
import itransport.oim.oie.iw.UserProfile;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;

public class JunctionIRHandling extends IRHandling {
	private static Logger log = Logger.getLogger(JunctionIRHandling.class);

	public static int handleNew(UserProfile userProfile, Itpt_IR[] junctionIr) {
		log.debug("JunctionIRHandling.handleNew() Start");
		int ret = -1;
		try {
			IR_Item[] itemList = new IR_Item[junctionIr.length];
			for (int i = 0; i < junctionIr.length; ++i) {
				Itpt_IR ir = junctionIr[i];
				log.debug("JunctionIR[" + i + "] = " + ir.toString());
				itemList[i] = IR_Item.create(userProfile, ir);

				IRHandling.processMaxQEndPoint(null, itemList[i]);

				if (i == 0) {
					ir.displayIrId = -1;
					itemList[i].setDisplayIRID(-1);
					ret = IRHandling.handleNewProcessing(userProfile, ir, itemList[i]);
				} else {
					ir.displayIrId = ret;
					itemList[i].setDisplayIRID(ret);

					ir.irmain.CAUSE = ret;
					itemList[i].setCauseIRID(ret);

					IRHandling.handleNewProcessing(userProfile, ir, itemList[i]);
				}
			}

			if (ret != 0) {
				sendPartialIRListNewToDEM(itemList);
			}
		} catch (Exception e) {
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		log.debug("JunctionIRHandling.handleNew() Ends, ret = " + ret);
		return ret;
	}

	private static boolean sendPartialIRListNewToDEM(IR_Item[] itemList) {
		structPartialIR[] partialIrList = new structPartialIR[itemList.length];
		byte type = 8; // heavy traffic
		byte subType = 0;
		for (int i = 0; i < itemList.length; ++i) {
			if (!itemList[i].needSendNewJunctionToDEM()) {
				return false;
			}

			partialIrList[i] = itemList[i].getPartialIR();
			if (partialIrList[i].display_link_id == -1) {
				type = partialIrList[i].type;
				subType = partialIrList[i].type_detail;
			}

			if (partialIrList[i].display_link_id != -1) {
				partialIrList[i].type = type;
				partialIrList[i].type_detail = subType;
			}

			if (partialIrList[i].req_ip) {
				IPHandling.addWaitingIRID(partialIrList[i].id);
			}
		}
		return IR_Partial_Item.sendNewToDEM(partialIrList);
	}

	public static int handleUpdate(UserProfile user_profile, itransport.Itpt_IR[] junctionIr) {
		if (junctionIr.length < 1) {
			Exception e = new Exception("JunctionIRHandling.handleUpdate() Start. Junction IR list is empty");
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		log.debug("JunctionIRHandling.handleUpdate() Start, ir=" + junctionIr[0].toString());

		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			IR_Item[] itemList = new IR_Item[junctionIr.length];
			for (int i = 0; i < junctionIr.length; ++i) {
				IR_Item old = IRHandling.getIR_Item(junctionIr[i].irmain.IR_ID);

				if (old == null) {
					Exception e = new Exception("No IR Found in Buffer For IR ID=" + junctionIr[i].irmain.IR_ID);
					ErrorHandling.MiscError(e);
					return GlobalVars.RETURN_FAILED;
				}

				itemList[i] = IR_Item.create(user_profile, junctionIr[i]);

				IRHandling.processMaxQEndPoint(old, itemList[i]);

//				if (i == 0) {
//					itemList[i].setDispatchLTM_TIME(old.getDispatchLTM_TIME());
//					itemList[i].setDispatchVRS_TIME(old.getDispatchVRS_TIME());
//				}

				ret = handleUpdate_Normal(itemList[i], old, true);
				if (ret == GlobalVars.RETURN_FAILED)
					return ret;
			}

			IR_Item old = IRHandling.getIR_Item(junctionIr[0].irmain.IR_ID);
			if (itemList[0].isOver() && old.isOver()) {
				if (itemList[0].getIFM_AP_Status() == IPHandling.IP_REQUEST_IN_PROGRESS) {
					log.debug("JunctionIRHandling.handleUpdate(), IR ID=" + itemList[0].getIR_ID()
							+ ", Send IR Update to DEM (Over And Over Plus");
					sendPartialIRListUpdateToDEM(itemList);
				} else {
					log.debug("JunctionIRHandling.handleUpdate(), IR ID=" + itemList[0].getIR_ID()
							+ ", Do Not Send IR Update to DEM (Over And Over");
				}
			} else {
				if (itemList[0].needSendUpdateJunctionToDEM())
					sendPartialIRListUpdateToDEM(itemList);
			}
		} catch (Exception ex) {
			ErrorHandling.MiscError(ex);
			return GlobalVars.RETURN_FAILED;
		}

		log.debug("JunctionIRHandling.handleUpdate() End, IR ID=" + junctionIr[0].irmain.IR_ID);
		return ret;
	}

	private static boolean sendPartialIRListUpdateToDEM(IR_Item[] itemList) {
		structPartialIR[] partialIrList = new structPartialIR[itemList.length];
		byte type = 8;
		byte subType = 0;

		for (int i = 0; i < itemList.length; ++i) {
			partialIrList[i] = itemList[i].getPartialIR();

			if (partialIrList[i].display_link_id == -1) {
				type = partialIrList[i].type;
				subType = partialIrList[i].type_detail;
			}

			if (partialIrList[i].display_link_id != -1) {
				partialIrList[i].type = type;
				partialIrList[i].type_detail = subType;
			}

			if (partialIrList[i].req_ip) {
				IPHandling.addWaitingIRID(partialIrList[i].id);
			}
		}
		return IR_Partial_Item.sendUpdateToDEM(partialIrList);
	}

	public static int handleClosure(UserProfile user_profile, itransport.Itpt_IR[] junctionIr) {
		if (junctionIr.length < 1) {
			Exception e = new Exception("JunctionIRHandling.handleClosure() Start. Junction IR list is empty");
			ErrorHandling.MiscError(e);
			return GlobalVars.RETURN_FAILED;
		}
		log.debug("JunctionIRHandling.handleClosure() Start, ir=" + junctionIr[0].toString());

		int ret = GlobalVars.RETURN_SUCCESS;
		try {
			IR_Item[] itemList = new IR_Item[junctionIr.length];
			for (int i = 0; i < junctionIr.length; ++i) {
				IR_Item old = IRHandling.getIR_Item(junctionIr[i].irmain.IR_ID);

				if (old == null) {
					Exception e = new Exception("No IR Found in Buffer For IR ID=" + junctionIr[i].toString());
					ErrorHandling.MiscError(e);
					return GlobalVars.RETURN_FAILED;
				}

				itemList[i] = IR_Item.create(user_profile, junctionIr[i]);

				IRHandling.processMaxQEndPoint(old, itemList[i]);

//				if (i == 0) {
//					itemList[i].setDispatchLTM_TIME(old.getDispatchLTM_TIME());
//					itemList[i].setDispatchVRS_TIME(old.getDispatchVRS_TIME());
//				}

				ret = handleClosure_Normal(itemList[i], old, true);
				if (ret == GlobalVars.RETURN_FAILED)
					return ret;
			}

			IR_Item old = IRHandling.getIR_Item(junctionIr[0].irmain.IR_ID);
			if (itemList[0].isOver() && old.isOver()) {
				if (itemList[0].getIFM_AP_Status() == IPHandling.IP_REQUEST_IN_PROGRESS) {
					log.debug("JunctionIRHandling.handleClosure(), IR ID=" + itemList[0].getIR_ID() + ", "
							+ "Send IR Closure to DEM (Over And Over Plus");
					sendPartialIRListUpdateToDEM(itemList);
				} else {
					log.debug("JunctionIRHandling.handleClosure(), IR ID=" + itemList[0].getIR_ID()
							+ ", Do Not Send IR Closure to DEM (Over And Over");
				}
			} else {
				if (itemList[0].needSendUpdateJunctionToDEM())
					sendPartialIRListUpdateToDEM(itemList);
			}
		} catch (Exception ex) {
			ErrorHandling.MiscError(ex);
			return GlobalVars.RETURN_FAILED;
		}

		log.debug("JunctionIRHandling.handleUpdate() End, IR ID=" + junctionIr[0].irmain.IR_ID);
		return ret;
	}

	public static int handleFinish(UserProfile userProfile, int irId, IR_Item item) {
		log.debug("JunctionIRHandling.handleFinish() End, ir_id=" + irId);
		// when IR is failed to save to database, IR will not be removed from
		// buffer and return fail
		if (!item.isSimulated()) {
			if (item.saveToHisDB() == GlobalVars.RETURN_FAILED) {
				log.error("IRHandling.handleFinish() Fail to save historical IR, IR_ID = " + irId);
				return GlobalVars.RETURN_FAILED;
			}
			item.deleteFromDB();
		}
		IRHandling.remove(irId);

		if (GlobalVars.isPlatformMode()) {
			IPHandling.finishIR(irId);
		} else {
			APHandling.finishIR(irId, item.getELSID1(), item.getELSID2());
		}

		item.sendIRFinishMsgToAllCCMs();

		CorbaClientEA.OI_EA_IR_Finished(item.getELSID1());

		if (item.getELSID2() != IR_Item.INVALID_ELS_ID) {
			CorbaClientEA.OI_EA_IR_Finished(item.getELSID2());
		}

		// after finished, unlock this IR
		IR_Lock_Buffer.unlock(userProfile.getUserID(), item.getIR_ID());

		// Finish junction sub IRs
		Itpt_IR[] junctionIr = IRHandling.getJunctionSubIR(irId);
		IR_Item[] itemList = new IR_Item[junctionIr.length + 1];
		itemList[0] = item;
		for (int i = 0; i < junctionIr.length; ++i) {
			IR_Item subItem = IRHandling.getIR_Item(junctionIr[i].irmain.IR_ID);
			itemList[i + 1] = subItem;
			if (subItem == null) {
				log.error("Junction Sub-IR not Found in Buffer for IR ID=" + junctionIr[i].irmain.IR_ID);
				return GlobalVars.RETURN_FAILED;
			}
			IR_Lock_Buffer.lock(userProfile, subItem);

			if (!subItem.isSimulated()) {
				if (subItem.saveToHisDB() == GlobalVars.RETURN_FAILED) {
					log.error("JunctionIRHandling.handleFinish() Fail to save historical IR, IR_ID = " + irId);
					return GlobalVars.RETURN_FAILED;
				}
				subItem.deleteFromDB();
			}
			IRHandling.remove(junctionIr[i].irmain.IR_ID);

			if (GlobalVars.isPlatformMode()) {
				IPHandling.finishIR(irId);
				subItem.sendPartialIRFinishToDEM();
			} else {
				APHandling.finishIR(irId, subItem.getELSID1(), subItem.getELSID2());
			}

			subItem.sendIRFinishMsgToAllCCMs();

			CorbaClientEA.OI_EA_IR_Finished(subItem.getELSID1());

			if (subItem.getELSID2() != IR_Item.INVALID_ELS_ID) {
				CorbaClientEA.OI_EA_IR_Finished(subItem.getELSID2());
			}

			// after finished, unlock this IR
			IR_Lock_Buffer.unlock(userProfile.getUserID(), subItem.getIR_ID());
		}

		if (GlobalVars.isPlatformMode()) {
			sendPartialIrListFinishToDEM(itemList);
		}
		log.debug("JunctionIRHandling.handleFinish() End, ir_id=" + irId);
		return GlobalVars.RETURN_SUCCESS;
	}

	private static boolean sendPartialIrListFinishToDEM(IR_Item[] itemList) {
		structPartialIR[] partialIrList = new structPartialIR[itemList.length];
		byte type = 8;
		byte subType = 0;
		for (int i = 0; i < itemList.length; ++i) {
			partialIrList[i] = itemList[i].getPartialIR();

			if (partialIrList[i].display_link_id == -1) {
				type = partialIrList[i].type;
				subType = partialIrList[i].type_detail;
			}

			if (partialIrList[i].display_link_id != -1) {
				partialIrList[i].type = type;
				partialIrList[i].type_detail = subType;
			}

		}
		return IR_Partial_Item.sendFinishToDEM(partialIrList);
	}

	public static Itpt_IR[] getHisJunctionIR(int ir_id) {
		log.debug("JunctionIRHandling.getHisJunctionIR() Starts, ir_id=" + ir_id);
		Itpt_IR mainJunctionIr = InitIR.getHisIRFromDB(ir_id);
		if (!isJunctionMainIR(mainJunctionIr)) {
			log.error("Main junction IR not found");
			log.debug("JunctionIRHandling.getHisJunctionIR() Ends, ir_id=" + ir_id);
			return null;
		}

		Itpt_IR[] subJunctionIrs = InitIR.getHisSubJunctionIRFromDB(ir_id);
		Itpt_IR[] ret = new Itpt_IR[subJunctionIrs.length + 1];
		ret[0] = mainJunctionIr;
		for (int i = 0; i < subJunctionIrs.length; ++i) {
			ret[i + 1] = subJunctionIrs[i];
		}

		log.debug("JunctionIRHandling.getHisJunctionIR() Ends, ir_id=" + ir_id);
		return ret;
	}

	private static boolean isJunctionMainIR(Itpt_IR mainJunctionIr) {
		return (mainJunctionIr.irmain.LOC_TYPE == IR_Item.LOC_TYPE_EA)
				&& (mainJunctionIr.irmain.LOC_CODE == IR_Item.LOC_CODE_JUNCTION);
	}

	public static Itpt_IR[] getNullJunctionIR() {
		return new Itpt_IR[0];
	}

}
