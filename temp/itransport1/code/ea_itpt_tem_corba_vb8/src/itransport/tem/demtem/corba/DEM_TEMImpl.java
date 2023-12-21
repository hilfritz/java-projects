package itransport.tem.demtem.corba;

import itransport.OctetListHolder;
import itransport.SysInfoHolder;
import itransport.SysInfoManager;
import itransport.structIPCmd;
import itransport.structTEMIR;
import itransport.tem.common.Queue;
import itransport.tem.common.TEMEvent;
import itransport.tem.common.TEMPlan;
import itransport.tem.common.emas.LUSSign;
import itransport.tem.common.emas.TEDSign;
import itransport.tem.common.emas.TEPSign;
import itransport.tem.common.emas.TIDSign;
import itransport.tem.common.emas.TIPSign;
import itransport.tem.common.emas.TMDSign;
import itransport.tem.common.emas.TSDSign;
import itransport.tem.common.emas.TSPSign;
import itransport.tem.common.emas.TTDSign;
import itransport.tem.common.emas.TTPSign;
import itransport.tem.common.glide.ActiveSPLock;
import itransport.tem.common.glide.CLLock;
import itransport.tem.common.glide.DiversionPlan;
import itransport.tem.common.glide.GActionList;
import itransport.tem.common.glide.GreenWindowRequest;
import itransport.tem.common.glide.LPLock;
import itransport.tem.common.glide.OPLock;
import itransport.tem.common.glide.SPLock;
import itransport.tem.common.it.FaxCmd;
import itransport.tem.common.it.PageCmd;
import itransport.tem.common.it.PhoneCmd;
import itransport.tem.common.tunnel.FISSign;
import itransport.tem.common.tunnel.FMSSign;
import itransport.tem.ime.TEMEngine;
import itransport.tem.ime.TEMException;
import itransport.tem.ruleengine.emasarterial.AVMSSign;
import itransport.tem.temintf.TEMIntf;
import itransport.tem.utils.TEMPpty;
import itransport.utils.FileUtil;

import java.io.IOException;
import java.util.Date;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class DEM_TEMImpl extends DEM_TEMPOA {

	private static final Log LOG = LogFactory.getLog(DEM_TEMImpl.class);

	public static final int STATUS_ON = 0;
	public static final int STATUS_OFF = 1;
	public static final int AID_AUTO_FALSE = 2;
	public static final int SET_STATUS_SUCCESS = 0;
	public static final int SET_STATUS_EQUAL = 1;
	public static final int SET_STATUS_FAILURE = -1;

	private static final int INSERT_QUEUE = 1;
	private static final int UPDATE_QUEUE = 2;
	
	private MessageHandler eventMessageThread;
	private static Queue irMsgQ = new Queue();

	public DEM_TEMImpl() {
		eventMessageThread = new MessageHandler();
	}
	private class MessageHandler extends Thread {

		public void stopThread() {
			LOG.debug("stopThread() called for EventHandler of TEMEngine.");
			continueToRunMessageHandler = false;
		}

		public void run() {
			LOG.debug("Message Handler Thread started...");
			int interval = TEMPpty.msgHandlerSleepCycle > 10? TEMPpty.msgHandlerSleepCycle: 10;
			//int interval = 10;
			TEMEvent temEvent = null;
			TEMPlan templan = null;
			//LOG.debug("still running: continueToRunMessageHandler - " + continueToRunMessageHandler);
			while (continueToRunMessageHandler) {
				//LOG.debug("thread stacktrace: " + thisThread.getStackTrace().toString());
				//LOG.debug("running1");
				try {
					IRMsgAction irMsg = (IRMsgAction) irMsgQ.get();
					//LOG.debug("irMsg is null: " + irMsg==null);
					if (irMsg != null) {
						//LOG.debug("irMsg action -" + irMsg.getAction());
						if (!irMsg.isEventNull()) {
							temEvent = irMsg.getEvent();
							//irMsg.setTime(System.currentTimeMillis());
							//long startTime = System.currentTimeMillis();
							switch (irMsg.getAction()) {
								case IRMsgAction.ACTION_NEW:
									LOG.debug("Executing new action");
									TEMEngine.addNewIRToQAndTable(temEvent);
									//LOG.debug("Action NEW runtimeTest - " + (System.currentTimeMillis() - startTime));
									break;
							
								case IRMsgAction.ACTION_UPDATE:
									//long startTime = System.currentTimeMillis();
									LOG.debug("Executing update action");
									TEMEngine.addUpdatedIRToQAndTable(temEvent);
									//LOG.debug("Action UPDATED runtimeTest - " + (System.currentTimeMillis() - startTime));
									break;
								
								case IRMsgAction.ACTION_FINISH:
									LOG.debug("Executing finish action");
									TEMEngine.addFinishedIRToQ(temEvent);
									//LOG.debug("Action FINISH runtimeTest - " + (System.currentTimeMillis() - startTime));
									break;
	
								default:
									LOG.error("Invalid action: action - " + irMsg.getAction() + " for TEMEvent - " + temEvent.getIrId());
									break;
							}
						} else if (!irMsg.isPlanNull() && irMsg.getAction() == IRMsgAction.ACTION_ACTIVATED) {
							LOG.debug("Executing activated action");
							//irMsg.setTime(System.currentTimeMillis());
							//Long startTime = System.currentTimeMillis();
							templan = irMsg.getPlan();
							TEMEngine.addActivatedPlanQ(templan);
							//LOG.debug("Action ACTIVATED runtimeTest - " + (System.currentTimeMillis() - startTime));
						}
					}
				} catch (Exception e) {
					LOG.error("Error while handling new message:" + e.getMessage(), e);
				}
				
				try {
					Thread.sleep(interval);
					// LOG.info("EVENT Handler: TEM is still working but currently sleeping for "
					// + TEMPpty.evtHandlerSleepCycle + " ms");
				} catch (InterruptedException ie) {
					LOG.error("Exception in MessageHandler thread while sleeping:" + ie.getMessage());
				}
				
				templan = null;
				temEvent = null;
			}

			LOG.debug("MessageHandler in DEM_TEMImpl Terminated.");
		}

		private Thread thisThread;
		private boolean continueToRunMessageHandler;

		MessageHandler() {
			continueToRunMessageHandler = true;
			if (thisThread == null) {
				thisThread = new Thread(this, "Message Handler");
				thisThread.setUncaughtExceptionHandler(h);
				thisThread.start();
			}
		}
	}
	
	Thread.UncaughtExceptionHandler h = new Thread.UncaughtExceptionHandler() {
	    public void uncaughtException(Thread th, Throwable ex) {
	        LOG.debug("Uncaught exception: " + ex);
	    }
	};
	
	private class IRMsgAction {
		private static final int ACTION_NEW = 0;
		private static final int ACTION_UPDATE = 1;
		private static final int ACTION_FINISH = 2;
		private static final int ACTION_ACTIVATED = 3;
		private int action;
		private TEMEvent event = null;
		private TEMPlan plan = null;
		//private Long startTime;
		
		public IRMsgAction(int action, TEMEvent event) {
			this.action = action;
			this.event = event;
		}
		public IRMsgAction(int action, TEMPlan plan) {
			this.action = action;
			this.plan = plan;
		}
		public int getAction() {
			return this.action;
		}
		public TEMEvent getEvent() {
			return this.event;
		}
		public TEMPlan getPlan() {
			return this.plan;
		}
		public boolean isEventNull() {
			return (this.event == null);
		}
		public boolean isPlanNull() {
			return (this.plan == null);
		}
//		public void setTime(Long time) {
//			this.startTime = time;
//		}
//		
//		public long getTime() {
//			return this.startTime;
//		}
	}
	
	//temporary to view during development the size of queue
//	private void checkQSize() {
//		int msgCount = irMsgQ.getSize();
//		if (msgCount > 100) {
//			LOG.warn("Pending NewIRMsg count is too many - [" + msgCount + "]");
//		}
//		else {
//			LOG.debug("Pending NewIRMsg count - [" + msgCount + "]");
//		}
//	}
	
	public boolean DI_CurrentTrafficInfo(int linkid[], float speed[], int vol[], float occ[]) {
		// try {
		// int arraySize = linkid.length;
		// if (speed.length != arraySize || vol.length != arraySize || occ.length != arraySize)
		// throw new Exception("Array size not consistent btw data");
		// // if (TEMPpty.aidAuto)
		// //
		// // if (TEMPpty.shockwaveOn)
		// // TEMEngine.addLinkTrafficDataToThread(linkid, speed, vol, occ);
		// } catch (Exception e) {
		// LOG.error("DI_CurrentTrafficInfo(): " + e.getMessage(), e);
		// return false;
		// }
		return true;
	}

	public boolean DI_GLIDE_DS(long time, String region_name, int sa_no[], int degSat[]) {
		// try {
		//
		// if (degSat.length != sa_no.length) {
		// LOG.error("Problem when receiving data structure from DEM detected in DI_GLIDE_DS()");
		// throw new Exception("Array size not consistent btw data");
		// }
		// TEMEngine.addGlideSMDToThread(region_name, sa_no, degSat);
		// } catch (Exception e) {
		// LOG.error("DI_GLIDE_DS(): " + e.getMessage(), e);
		// return false;
		// }
		return true;
	}

	public boolean DI_IR_New(structTEMIR inc) {
		try {
			LOG.debug("Received from TIM:DI_IR_New()");
			TEMEvent temevent = constructEvent(inc);
			if (temevent != null) {
				IRMsgAction irMsg = new IRMsgAction(IRMsgAction.ACTION_NEW, temevent);
				irMsgQ.add(irMsg);
				
				//checkQSize();
			}
		} catch (Exception e) {
			LOG.error("DI_IR_New(): inc=" + inc.id + " " + e.getMessage(), e);
			return false;
		}
		LOG.debug(new StringBuffer("== End of DI_IR_New() IR=").append(inc.id).append(" == "));
		return true;
	}

	public boolean DI_IR_Update(structTEMIR inc) {
		try {
			LOG.debug("Received from TIM:DI_IR_Update()");
			LOG.debug(new StringBuffer("== DI_IR_Update() IR=").append(inc.id).append(" =="));
			TEMEvent temevent = constructEvent(inc);
			if (temevent != null) {
				IRMsgAction irMsg = new IRMsgAction(IRMsgAction.ACTION_UPDATE, temevent);
				irMsgQ.add(irMsg);
				//checkQSize();
			}
		} catch (Exception e) {
			LOG.error("DI_IR_Update(): inc=" + inc.id + " " + e.getMessage(), e);
			return false;
		}
		LOG.debug(new StringBuffer("== End of DI_IR_Update() IR=").append(inc.id).append(" == "));
		return true;
	}

	public boolean DI_IR_Finish(int ir_id) {
		try {

			LOG.debug(new StringBuffer("== DI_IR_Finish():IR=").append(ir_id).append(" =="));
			//checkQSize();
			
			TEMEvent finishTemEvent = new TEMEvent();
			finishTemEvent.setIRID(ir_id);
			finishTemEvent.setVerifyState(9);
			IRMsgAction irMsg = new IRMsgAction(IRMsgAction.ACTION_FINISH, finishTemEvent);
			irMsgQ.add(irMsg);
		} catch (Exception e) {
			LOG.error(new StringBuffer("DI_IR_Finish(): IR=").append(ir_id).append(" ").append(e.getMessage()), e);

			boolean flag = false;
			return flag;
		}
		return true;
	}

	private TEMEvent constructEvent(structTEMIR inc) {
		TEMEvent temevent = null;
		StringBuffer strBuf = new StringBuffer();
		try {
			temevent = new TEMEvent();
			temevent.setIRID(inc.id);
			strBuf.append("\nIR ID =" + inc.id);
			temevent.setType(inc.type);
			strBuf.append("\nTYPE =" + inc.type);
			temevent.setStartTime(inc.sdt_date);
			strBuf.append("\nSTART TIME =" + inc.sdt_date);
			temevent.setEndTime(inc.edt_date);
			strBuf.append("\nEND TIME =" + inc.edt_date);
			temevent.setDir(inc.dir);
			strBuf.append("\nDIR =" + inc.dir);
			temevent.setRoadName(inc.road_name);
			strBuf.append("\nROAD NAME =" + inc.road_name);
			if (inc.up_point <= -99F) {
				temevent.setUpPointKm(TEMPpty.notAppKm);
				strBuf.append("\nUP PT KM =" + TEMPpty.notAppKm);
			} else {
				temevent.setUpPointKm(inc.up_point);
				strBuf.append("\nUP PT KM =" + inc.up_point);
			}
			if (inc.dn_point <= -99F) {
				temevent.setDnPointKm(TEMPpty.notAppKm);
				strBuf.append("\nDN PT KM =" + TEMPpty.notAppKm);

			} else {
				temevent.setDnPointKm(inc.dn_point);
				strBuf.append("\nDN PT KM =" + inc.dn_point);
			}

			if (inc.up_node_id <= 0) {
				temevent.setUpNodeID(TEMPpty.notAppNodeId);
				strBuf.append("\nUP NODE ID =" + TEMPpty.notAppNodeId);
			} else {
				temevent.setUpNodeID(inc.up_node_id);
				strBuf.append("\nUP NODE ID =" + inc.up_node_id);
			}

			if (inc.up_site_id <= 0) {
				temevent.setUpSiteID(TEMPpty.notAppSiteId);
				strBuf.append("\nUP SITE ID =" + TEMPpty.notAppSiteId);
			} else {
				temevent.setUpSiteID(inc.up_site_id);
				strBuf.append("\nUP SITE ID =" + inc.up_site_id);
			}

			if (inc.dn_node_id <= 0) {
				temevent.setDnNodeID(TEMPpty.notAppNodeId);
				strBuf.append("\nDN NODE ID =" + TEMPpty.notAppNodeId);
			} else {
				temevent.setDnNodeID(inc.dn_node_id);
				strBuf.append("\nDN NODE ID =" + inc.dn_node_id);
			}

			if (inc.dn_site_id <= 0) {
				temevent.setDnSiteID(TEMPpty.notAppSiteId);
				strBuf.append("\nDN SITE ID =" + TEMPpty.notAppSiteId);
			} else {
				temevent.setDnSiteID(inc.dn_site_id);
				strBuf.append("\nDN SITE ID =" + inc.dn_site_id);
			}

			temevent.setLocType(inc.loc_type);
			strBuf.append("\nLOC TYPE =" + inc.loc_type);
			temevent.setLocCode(inc.loc_code);
			strBuf.append("\nLOC CODE =" + inc.loc_code);
			temevent.setLocDetail(inc.loc_detail);
			strBuf.append("\nLOC DETAIL =" + inc.loc_detail);
			temevent.setVerifyState(inc.veri_state);
			strBuf.append("\nVERI STATE =" + inc.veri_state);
			temevent.setLaneBlockage(inc.lane_blockage);
			strBuf.append("\nLANE BLOCKAGE =" + inc.lane_blockage);
			if (inc.congt_status) {
				temevent.setCongtStatus(1);
				strBuf.append("\nCONGT STATUS = 1");
				temevent.setEwayCongtEndPointKm(inc.q_end_point);
				strBuf.append("\nQ END PT =" + inc.q_end_point);
			} else {
				temevent.setCongtStatus(0);
				strBuf.append("\nCONGT STATUS = 0");
				temevent.setEwayCongtEndPointKm(TEMPpty.notAppKm);
				strBuf.append("\nQ END PT =" + TEMPpty.notAppKm);
			}
			temevent.setCongtStartTime(inc.congt_sdt_date);
			strBuf.append("\nCONGT START TIME =" + inc.congt_sdt_date);
			temevent.setCongtEndTime(inc.congt_edt_date);
			strBuf.append("\nCONGT END TIME =" + inc.congt_edt_date);
			temevent.setWreckageRemovalTime(inc.time_of_removal);
			strBuf.append("\nWRECKAGE REMOVAL TIME =" + inc.time_of_removal);
			if (inc.cause <= 0) {
				temevent.setLinkIRID(TEMPpty.notAppIrId);
				strBuf.append("\nLINK IR ID =" + TEMPpty.notAppIrId);

			} else {
				temevent.setLinkIRID(inc.cause);
				strBuf.append("\nLINK IR ID =" + inc.cause);
			}
			temevent.setTypeDetail(inc.type_detail);
			strBuf.append("\nTYPE DETAIL =" + inc.type_detail);

			// ST 07/07/2010: map the display link, the nb of veh and the important flag
			if (inc.display_link_id <= 0) {
				temevent.setDisplayLinkIrId(TEMPpty.notAppIrId);
				strBuf.append("\nDISPLAY LINK IR ID =" + TEMPpty.notAppIrId);
			} else {
				temevent.setDisplayLinkIrId(inc.display_link_id);
				strBuf.append("\nDISPLAY LINK IR ID =" + inc.display_link_id);
			}

			temevent.setNbOfVehicle(inc.nb_of_veh);
			strBuf.append("\nNB OF VEH =" + inc.nb_of_veh);

			temevent.setImportantFlag(inc.important);
			strBuf.append("\nIMPORTANT =" + inc.important);

			LOG.trace(strBuf.toString());

		} catch (TEMException ex) {
			LOG.error("constructEvent(): " + ex.getMessage(), ex);
			return null;
		}
		return temevent;
	}

	private TEMPlan constructActTEMPlan(int ir_id, int ip_id, long activated_date, structIPCmd ap_list[]) {
		LOG.debug("== DI_Activated_IP() ==");
		TEMPlan templan = null;
		try {
			templan = new TEMPlan();
			templan.setIPID(ip_id);
			templan.setIRID(ir_id);
			templan.setIpTime(activated_date);
			String str = " IPID=" + templan.getIPID();
			str = str + " IRID=" + templan.getIRID();
			str = str + " Time=" + new Date(templan.getIpTime());
			LOG.debug(str);

			for (int i = 0; i < ap_list.length; i++) {
				structIPCmd ipCmd = ap_list[i];
				str = String.valueOf(new StringBuffer("   ").append(i).append(", ").append(ipCmd.sys_id).append(", ")
						.append(ipCmd.eqt_ctrl_type).append(", ").append(ipCmd.eqt_site_id).append(", ")
						.append(ipCmd.cmd_status).append(", ").append(ipCmd.cmd_parameter_list));
				LOG.debug(str);

				if (ipCmd.eqt_ctrl_type.equals("RVMS") || ipCmd.eqt_ctrl_type.equals("CVMS")) {
					AVMSSign obj = new AVMSSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addAVMSSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}

				if (ipCmd.eqt_ctrl_type.equals("TID")) {
					TIDSign obj = new TIDSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addTIDSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("TED")) {
					TEDSign obj = new TEDSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addTEDSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("TMD") && ipCmd.sys_id.equals("EM")) {
					TMDSign obj = new TMDSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addTMDSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("TMD") && ipCmd.sys_id.equals("ST")) {
					FMSSign obj = new FMSSign(ipCmd.eqt_site_id, ipCmd.eqt_ctrl_type);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addFMSSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("AVMS") && ipCmd.sys_id.equals("ST")) {
					FISSign obj = new FISSign(ipCmd.eqt_site_id, ipCmd.eqt_ctrl_type);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addFISSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("TTD")) {
					TTDSign obj = new TTDSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addTTDSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("TSD")) {
					TSDSign obj = new TSDSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addTSDSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("LUS")) {
					LUSSign obj = new LUSSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addLUSSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("SP")) {
					SPLock obj = new SPLock(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addSPLock(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("CL")) {
					CLLock obj = new CLLock(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addCLLock(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("LP")) {
					LPLock obj = new LPLock(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addLPLock(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("OP")) {
					OPLock obj = new OPLock(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addOPLock(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("APS")) {
					ActiveSPLock obj = new ActiveSPLock(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addActiveSPLock(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("AL")) {
					GActionList obj = new GActionList();
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addGActionList(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("GWR")) {
					GreenWindowRequest obj = new GreenWindowRequest();
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addGreenWindowRequest(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("DIVERSIONPLAN")) {
					DiversionPlan obj = new DiversionPlan();
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addDiversionPlan(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("FAX")) {
					FaxCmd obj = new FaxCmd();
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addFaxCmd(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("PAGE")) {
					PageCmd obj = new PageCmd();
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addPageCmd(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("PHONE")) {
					PhoneCmd obj = new PhoneCmd();
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addPhoneCmd(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
				}
				// For EMAS Enhancement
				if (ipCmd.eqt_ctrl_type.equals("TIP")) {
					TIPSign obj = new TIPSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addTIPSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("TEP")) {
					TEPSign obj = new TEPSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addTEPSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("TTP")) {
					TTPSign obj = new TTPSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addTTPSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
				if (ipCmd.eqt_ctrl_type.equals("TSP")) {
					TSPSign obj = new TSPSign(ipCmd.eqt_site_id);
					obj.setCommandListNoDelay(ipCmd.cmd_parameter_list);
					templan.addTSPSign(obj);
					obj.setCmdStatus(ipCmd.cmd_status.trim());
					templan.addCmdToTbl(obj);
					continue;
				}
			}

			LOG.debug("== DI_Activated_IP() ==");
		} catch (Exception cbre) {
			LOG.error("Exception caught: " + cbre.getMessage(), cbre);

			return null;
		}
		return templan;
	}

	public boolean DI_Activated_IP(int ir_id, int ip_id, long activated_date, structIPCmd ap_list[]) {
		try {
			LOG.debug(new StringBuffer("== DI_IR_ACTIVATED():IR=").append(ir_id).append(" IP=").append(ip_id).append(" =="));
			//checkQSize();
			TEMPlan templan = constructActTEMPlan(ir_id, ip_id, activated_date, ap_list);
			if (templan != null) {
				IRMsgAction irMsg = new IRMsgAction(IRMsgAction.ACTION_ACTIVATED, templan);
				irMsgQ.add(irMsg);
			}
		} catch (Exception e) {
			LOG.error("Exception caught DI_Activated_IP(): " + e.getMessage(), e);

			return false;
		}
		return true;
	}

	public boolean DI_SystemStatus(String system_id, boolean flag) {
		LOG.debug(new StringBuffer(" DI_SystemStatus(): SysID=").append(system_id).append(", Flag=").append(flag)
				.append(". TEM does not require this status, no effect.  "));
		return true;
	}

	public boolean DI_Ping() {
		return true;
	}

	public int DI_Get_AID_Status(boolean ewayFlag) {
		// 0: status ON
		// 1: status OFF
		// other: status AUTO FALSE
		int status = 1;
		return status;
	}

	public int DI_Set_AID_Status(boolean ewayFlag, boolean isSetToOn) {
		// 2: cannot change
		int actionStatus = 2;
		return actionStatus;
	}

	public int DI_IP_Manual(boolean isManual, int ir_id) {

		int status = TEMEngine.terminatePreviousRuleEngine(ir_id);
		if (status == -1) {
			LOG.debug(" DI_IP_Manual(): Did not terminate any threads. Could be due to error or thread already terminated.  ");
		} else {
			LOG.debug(new StringBuffer(" DI_IP_Manual(): Thread terminated for IR=").append(ir_id).append(
					". TEMEngine will stop generating IP for this IR.  "));
		}
		return status;
	}

	public boolean DI_Need_IP(boolean isAuto) {
		int status = 0;
		LOG.debug(new StringBuffer(" DI_Need_IP():").append(isAuto).append("  "));
		if (isAuto) {
			status = TEMIntf.updateTEMSubSysStatusToDB("IPMODE", 0);
		} else {
			status = TEMIntf.updateTEMSubSysStatusToDB("IPMODE", 1);
		}

		if (status == -1) {
			LOG.debug(new StringBuffer(" DI_Need_IP():").append(isAuto).append(" Did not save sucessfully  "));
			return false;
		} else {
			LOG.debug(new StringBuffer(" DI_Need_IP():").append(isAuto).append(". Saved sucessfully  "));
			return true;
		}
	}

	// ST 08/2010: added for RP147-EA for junction IRs handling
	public boolean DI_IRList_New(structTEMIR[] inc) {
		return addToQueue(inc, INSERT_QUEUE);

	}

	// ST 08/2010: added for RP147-EA for junction IRs handling
	public boolean DI_IRList_Update(structTEMIR[] inc) {
		return addToQueue(inc, UPDATE_QUEUE);
	}

	// ST 08/2010: added for RP147-EA for junction IRs handling
	private boolean addToQueue(structTEMIR[] inc, int queueId) {
		String logMessage = "";

		try {
			// new
			if (queueId == INSERT_QUEUE) {
				logMessage = "DI_IRList_New()";
				// update
			} else if (queueId == UPDATE_QUEUE) {
				logMessage = "DI_IRList_Update()";
			}
			LOG.debug("Received from TIM: " + logMessage);
			Vector vect = new Vector();
			TEMEvent mainEvent = null;
			for (int i = 0; i < inc.length; i++) {
				if (inc[i] != null) {
					LOG.debug(new StringBuffer("== " + logMessage + " IR=").append(inc[i].id).append(" =="));
					TEMEvent temevent = constructEvent(inc[i]);

					// add the main IR first in the engine
					if (temevent != null) {
						if (temevent.getDisplayLinkIrId() < 0) {
							if (queueId == INSERT_QUEUE) {
								mainEvent = temevent;
								TEMEngine.addNewJunMainIRToQAndTable(temevent);
							} else if (queueId == UPDATE_QUEUE) {
								TEMEngine.addUpdatedJunMainIRToQAndTable(temevent);
							}
						} else {
							vect.add(temevent);
						}
					}
				}
			}

			// add the sub IRs in the engine
			if (queueId == INSERT_QUEUE) {
				for (int j = 0; j < vect.size(); j++) {
					if (j == vect.size() - 1) {
						// add the last sub junction into the Q and table and trigger TEMEngine to process the junction event
						if (mainEvent != null) {
							TEMEngine.addLastNewJunSubIRToQAndTable((TEMEvent) vect.get(j), mainEvent);
						} else {
							LOG.error("Junction event doesn't contain a main IR.");
						}
					} else {
						TEMEngine.addNewJunSubIRToQAndTable((TEMEvent) vect.get(j));
					}
				}
			} else if (queueId == UPDATE_QUEUE) {
				for (int j = 0; j < vect.size(); j++) {
					if (j == vect.size() - 1) {
						// add the last sub junction into the Q and table and trigger TEMEngine to process the junction event
						TEMEngine.addLastUpdatedJunSubIRToQAndTable((TEMEvent) vect.get(j));
					} else {
						TEMEngine.addUpdatedJunSubIRToQAndTable((TEMEvent) vect.get(j));
					}
				}
			}

			vect.clear();
			vect = null;

		} catch (Exception e) {
			LOG.error(logMessage + ": inc=" + inc + " " + e.getMessage(), e);
			return false;
		}
		LOG.debug(new StringBuffer("== End of " + logMessage + " IR=").append(inc).append(" == "));
		return true;
	}

	public boolean DI_AppUpgrade(String destination, byte[] appFile) {
		try {
			FileUtil.saveFileToDisc(destination, appFile);
			return true;
		} catch (Exception e) {
			LOG.error("Error in DI_AppUpgrade", e);
			return false;
		}
	}

	public boolean DI_Reload_Property_File(String fileName, byte[] pptyFile) {
		String filePathAndName = TEMPpty.pptyFilePath + fileName;

		// reload the properties
		String[] temPpty = new String[1];
		temPpty[0] = filePathAndName;
		TEMPpty.reloadProperties(temPpty);
		return true;
	}

	public boolean DI_Get_PptyFile(String fileName, OctetListHolder pptyFile) {
		// return the specified ppty file for Sysadm (through TIM)
		byte[] ppty;
		try {
			ppty = FileUtil.getFile(TEMPpty.pptyFilePath + fileName);
			pptyFile.value = ppty;
		} catch (Exception e) {
			LOG.debug("Exception in DI_Get_PptyFile. Couldn't get the property file " + fileName);
			return false;
		}

		return true;

	}

	public boolean DI_Get_System_Info(short interval, SysInfoHolder sysInfo) {
		SysInfoManager sysInfoMgt = new SysInfoManager(interval);
		sysInfo.value = sysInfoMgt.getSysInfoState();

		return true;
	}
}