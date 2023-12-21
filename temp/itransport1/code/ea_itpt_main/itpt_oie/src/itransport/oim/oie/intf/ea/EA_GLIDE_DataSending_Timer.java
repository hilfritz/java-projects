package itransport.oim.oie.intf.ea;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.corba.client.CorbaClientGLIDE;
import itransport.oim.oie.db.ope.DB_Glide_Site_Arm_Det_EA;
import itransport.oim.oie.db.ope.DB_Site_Plan_Status;
import itransport.oim.oie.util.Configs;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.sys.SystemStatusHandling;
import itransport.utils.run.Sched.SchedJob;
import itransportEA.SitePhaseStatusStruct;
import itransportEA.SitePlanStatusStruct;

public class EA_GLIDE_DataSending_Timer {
	private static Logger log = Logger.getLogger(EA_GLIDE_DataSending_Timer.class);
	private static long _lastTime;

	public static void checkTimeout() {
		long current = System.currentTimeMillis();
		long term = (current - _lastTime);
		if (term > 1000 * Configs.getGLIDE_DataSending_Timeout()) { // if we have not got msg for a long time
			SystemStatusHandling.EA_GLIDE_DataSending_Timeout();
			_lastTime = current;
		}
	}

	public static void sendDataFromGlide_PhaseTime() {

		if (CorbaClientGLIDE.isReady()) {

			Map<Integer, ArrayList<EASiteArmDetWrapper>> siteArmMap = DB_Glide_Site_Arm_Det_EA.getSiteArmList();
			Set<Integer> keys = siteArmMap.keySet();
			Vector<SitePhaseStatusStruct> vtr_phase = new Vector<SitePhaseStatusStruct>();
			itransportEA.SitePhaseStatusStruct[] phaseList = new itransportEA.SitePhaseStatusStruct[0];

			for (Iterator<Integer> i = keys.iterator(); i.hasNext();) {
				Integer site_id = i.next();

				// PHASE TIME CHANGES
				itransport.SitePhaseStatusStructHolder siteStatus = new itransport.SitePhaseStatusStructHolder();
				log.debug("GLIDE_DataSendingTimer--sendDataFromGlide_PhaseTime: OG_getSitePhaseStatus. siteId="
						+ site_id + ". START");
				int ret = CorbaClientGLIDE.OG_getSitePhaseStatus(site_id, siteStatus);

				itransport.SitePhaseStatusStruct status = siteStatus.value;

				if (ret == GlobalVars.RETURN_SUCCESS) {
					itransportEA.SitePhaseStatusStruct sitePhaseStatus = new itransportEA.SitePhaseStatusStruct();
					sitePhaseStatus.siteId = (short) status.siteId;
					sitePhaseStatus.phaseSts = status.phaseSts;
					sitePhaseStatus.phaseData = status.phaseData;
					sitePhaseStatus.phaseTimes = status.phaseTimes;

					vtr_phase.add(sitePhaseStatus);
				} else {
					log.debug("GLIDE_DataSendingTimer--sendDataFromGlide_PhaseTime: OG_getSitePhaseStatus. siteId="
							+ site_id + "Return Error.End");
				}

			}

			if (vtr_phase.size() > 0) {
				phaseList = vtr_phase.toArray(new itransportEA.SitePhaseStatusStruct[0]);
			}

			if (phaseList.length > 0) {
				if (CorbaClientEA.OI_EA_PhaseTime_Changes(phaseList) == GlobalVars.RETURN_SUCCESS) {
					log.debug("GLIDE_DataSendingTimer sendDataFromGlide_PhaseTime. OI_EA_PhaseTime_Changes success ");
				} else {
					log.debug("GLIDE_DataSendingTimer sendDataFromGlide_PhaseTime. OI_EA_PhaseTime_Changes failed");
				}
			} else {
				log.debug(
						"GLIDE_DataSendingTimer sendDataFromGlide_PhaseTime. OI_EA_PhaseTime_Changes not sent. No data from GLIDE. ");
			}
		} else {
			log.warn("sendDataFromGlide_PhaseTime(). GLIDE is not ready");
		}
	}

	public static void sendDataFromGlide_SitePlanStatus() {

		Map<Integer, ArrayList<EASiteArmDetWrapper>> siteArmMap = DB_Glide_Site_Arm_Det_EA.getSiteArmList();
		Set<Integer> keys = siteArmMap.keySet();
		Vector<SitePlanStatusStruct> vtr = new Vector<SitePlanStatusStruct>();
		itransportEA.SitePlanStatusStruct[] resultList = new itransportEA.SitePlanStatusStruct[0];
		;

		for (Iterator<Integer> i = keys.iterator(); i.hasNext();) {
			Integer site_id = i.next();

			// SITE PLAN CHANGES
			try {
				log.debug("GLIDE_DataSendingTimer.sendDataFromGlide_SitePlanStatus. readSitePlan=" + site_id);
				itransport.SitePlan_Status sps = DB_Site_Plan_Status.readSitePlanStatus(site_id);

				itransportEA.SitePlanStatusStruct result = new itransportEA.SitePlanStatusStruct();
				result.locks = sps.SS_LOCKS;

				int planNo1 = sps.SPLIT_PLAN_NO & 0x1F;
				int planNo2 = ((sps.OFFSET_PLAN_NO) * 32) & 0xE0;
				result.planNos = (byte) (planNo1 + planNo2);

				int lock1 = sps.SP_LOCKED & 0x01;
				int lock2 = (sps.OP_LOCKED * 2) & 0x02;
				int lock3 = (sps.SS_LOCKS * 128) & 0x80;
				result.locks = (byte) (lock1 + lock2 + lock3);

				result.specialFacilities = (byte) (sps.CTL_MODE * 32);

				result.siteId = site_id.shortValue();

				log.debug("GLIDE_DataSendingTimer.sendDataFromGlide_SitePlanStatus = " + result.toString());
				vtr.add(result);
			} catch (Exception e) {
				log.warn(e);
			}

		}

		if (vtr.size() > 0) {
			resultList = vtr.toArray(new itransportEA.SitePlanStatusStruct[0]);
		}

		if (resultList.length > 0) {

			log.debug("GLIDE_DataSendingTimer.sendDataFromGlide_SitePlanStatus result list=" + resultList.length);
			if (CorbaClientEA.OI_EA_SitePlan_Change(resultList) == GlobalVars.RETURN_SUCCESS) {
				log.debug("GLIDE_DataSendingTimer.sendDataFromGlide_SitePlanStatus OI_EA_SitePlan_Change success ");
			} else {
				log.debug("GLIDE_DataSendingTimersendDataFromGlide_SitePlanStatus OI_EA_SitePlan_Change failed");
			}
		} else {
			log.debug(
					"GLIDE_DataSendingTimer.sendDataFromGlide_SitePlanStatus OI_EA_SitePlan_Change not sent. No data from GLIDE. ");
		}

	}

	private static void sendDataFromGlide_CycleTimeSet() {
		log.info("sendDataFromGlide_CycleTimeSet() START");

		Map<Integer, ArrayList<EASiteArmDetWrapper>> siteArmMap = DB_Glide_Site_Arm_Det_EA.getSiteArmList();
		Set<Integer> keys = siteArmMap.keySet();
		Vector<Integer> vtr = new Vector<Integer>();

		for (Iterator<Integer> i = keys.iterator(); i.hasNext();) {
			Integer key = i.next();
			vtr.add(key);
		}

		int[] siteIdList = new int[vtr.size()];

		for (int i = 0; i < vtr.size(); i++) {
			siteIdList[i] = vtr.get(i).intValue();
		}

		itransport.SMStructSeqHolder smStructList = new itransport.SMStructSeqHolder();
		int ret = CorbaClientGLIDE.OG_EA_CycleTime_Set(siteIdList, smStructList);

		if (ret == GlobalVars.RETURN_SUCCESS) {
			itransportEA.SMStruct[] sendList = new itransportEA.SMStruct[smStructList.value.length];

			for (int j = 0; j < smStructList.value.length; j++) {

				itransport.SMStruct received = smStructList.value[j];
				itransport.SMHeaderStruct rheader = received.header;

				itransportEA.SMStruct send = new itransportEA.SMStruct();

				send.regionName = received.regionName;

				send.header = new itransportEA.SMHeaderStruct();
				send.header.actCL = rheader.actCL;
				send.header.byte1 = rheader.byte1;
				send.header.byte10 = rheader.byte10;
				send.header.byte3 = rheader.byte3;
				send.header.byte4 = rheader.byte4;
				send.header.byte5 = rheader.byte5;
				send.header.byte6 = rheader.byte6;
				send.header.byte7 = rheader.byte7;
				send.header.byte8 = rheader.byte8;
				send.header.byte9 = rheader.byte9;
				send.header.ds = rheader.ds;
				send.header.nomCL = rheader.nomCL;
				send.header.repSA = rheader.repSA;
				send.header.rl = rheader.rl;
				send.header.ssNo = rheader.ssNo;

				send.plan0 = new itransportEA.SMPlan0DataStruct();
				send.plan0.phaseTimes = received.plan0.phaseTimes;

				send.salkData = new itransportEA.SMSALKDataStruct[received.salkData.length];

				for (int z = 0; z < received.salkData.length; z++) {
					send.salkData[z] = new itransportEA.SMSALKDataStruct();
					send.salkData[z].byte1 = received.salkData[z].byte1;
					send.salkData[z].byte6 = received.salkData[z].byte6;
					send.salkData[z].byte7 = received.salkData[z].byte7;
					send.salkData[z].siteID = (short) received.salkData[z].siteID;
					send.salkData[z].salkNo = received.salkData[z].salkNo;
					send.salkData[z].phaseTime = received.salkData[z].phaseTime;
					send.salkData[z].voteValue = received.salkData[z].voteValue;

					send.salkData[z].laneData = new itransportEA.SMLaneDataStruct[received.salkData[z].laneData.length];

					for (int k = 0; k < received.salkData[z].laneData.length; k++) {
						send.salkData[z].laneData[k] = new itransportEA.SMLaneDataStruct();
						send.salkData[z].laneData[k].ds = received.salkData[z].laneData[k].ds;
						send.salkData[z].laneData[k].volume = received.salkData[z].laneData[k].volume;
					}
				}

				sendList[j] = send;
			}

			if (CorbaClientEA.OI_EA_CycleTime_Set(sendList) == GlobalVars.RETURN_SUCCESS) {
				log.info("sendDataFromGlide_CycleTimeSet() End, size=" + sendList.length);
			} else {
				log.warn("sendDataFromGlide_CycleTimeSet() Failed");
			}
		} else {
			log.warn("sendDataFromGlide_CycleTimeSet() Failed, failed to get CycleTime from GLIDE. siteIdList.length="
					+ siteIdList.length);
		}

	}

	public static class Job extends SchedJob {

		@Override
		public void exec() {
			// Actual Glide implementation
			sendDataFromGlide_PhaseTime();
			sendDataFromGlide_SitePlanStatus();
			sendDataFromGlide_CycleTimeSet();
		}
	}
}
