package itransport.oim.oie.intf.ea;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientEA;
import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;
import itransportEA.PhaseSplitDetailStruct;
import itransportEA.SplitPlanStruct;

public class EA_GLIDE_SitePlan_Set {
	private static Logger log = Logger.getLogger(EA_GLIDE_SitePlan_Set.class);

	public static void sendSitePlanSet() {
		log.debug("sendSitePlanSet() Start");

		ArrayList<SplitPlanStruct> splitPlanStructList = init_sitePlan_set();
		log.debug("GLIDE Site Split Plans to send to EA: " + splitPlanStructList);

		SplitPlanStruct[] splitPlanStructArray = splitPlanStructList.toArray(new SplitPlanStruct[] {});
		CorbaClientEA.OI_EA_SitePlan_Set(splitPlanStructArray);

		log.debug("EA_GLIDE_SitePlan_Set--OI_EA_SitePlan_Set End");

	}

	public static ArrayList<SplitPlanStruct> init_sitePlan_set() {
		log.debug("EA_GLIDE_DataSending.init_set() start");

		final String sql = "SELECT sp.SITE_ID, sp.SPLIT_PLAN_NO, sp.FLAGS, sp.DCL, sp.LATE_DEMAND_THRESHOLD,"
				+ "sp.PHASE_ID, sp.SPLIT_VAL, sp.FEATURES, sp.NEXT_PHASE, sp.ALLOW_LATE_DEMANDS "
				+ "FROM dbo.SITE_SPLIT_PLAN sp "
				+ "WHERE sp.SITE_ID in (select eal.SITE_ID from dbo.EAC_GLIDE_SITE_ARM_DET eal) ";

		PreparedStatement st = null;
		ResultSet rs = null;
		Connection conn = null;
		List<SplitPlanStruct> splitPlanStructList = new ArrayList<SplitPlanStruct>();
		HashMap<String, SplitPlanStruct> map = new HashMap<String, SplitPlanStruct>();

		try {
			conn = DB_Connection.getOperationConnection();
			st = conn.prepareStatement(sql);
			rs = st.executeQuery();
			while (rs.next()) {

				int siteID = rs.getInt(1);
				int planNo = rs.getInt(2);
				int flags = rs.getInt(3);
				int dcl = rs.getInt(4);
				int lateDemandThreshold = rs.getInt(5);
				String phaseId = rs.getString(6);
				int splitVal = rs.getInt(7);
				int features = rs.getInt(8);
				String nextPhase = rs.getString(9);
				int allowLateDemands = rs.getInt(10);

				log.debug("%%%%%%%%%%%%%%%%%%%%%%EA_GLIDE_DataSending.init_set, siteID=" + siteID + ", planNo=" + planNo
						+ ", flags=" + flags + ", dcl=" + dcl + ", lateDemandThreshold=" + lateDemandThreshold
						+ ", phaseId=" + phaseId + ", splitVal=" + splitVal + " ,features=" + features + ", nextPhase="
						+ nextPhase + ", allowLateDemands=" + allowLateDemands + "%%%%%%%%%%%%%%%");

				String key = siteID + "_" + planNo;
				if (!map.containsKey(key)) {
					SplitPlanStruct _spdata = new SplitPlanStruct();
					PhaseSplitDetailStruct[] _psdata = new PhaseSplitDetailStruct[1];
					_psdata[0] = new PhaseSplitDetailStruct();
					_spdata = new SplitPlanStruct();
					_psdata[0].phaseId = phaseId.charAt(0);
					_psdata[0].splitVal = (short) splitVal;
					_psdata[0].features = (byte) features;
					_psdata[0].nextPhase = nextPhase.charAt(0);
					_psdata[0].allowLateDemands = (byte) allowLateDemands;

					_spdata.siteID = (short) siteID;
					_spdata.planNo = (short) planNo;
					_spdata.flags = (byte) flags;
					_spdata.dcl = (short) dcl;
					_spdata.lateDemandThreshold = (short) lateDemandThreshold;
					_spdata.phaseSeq = _psdata;

					map.put(key, _spdata);
					log.debug("init_SitePlan_set--SplitPlanStructList= " + _spdata);

				} else {
					SplitPlanStruct _spdata = map.get(key);

					PhaseSplitDetailStruct[] _psdata = _spdata.phaseSeq;
					PhaseSplitDetailStruct[] _psdata_new = new PhaseSplitDetailStruct[_psdata.length + 1];
					int len = _psdata.length + 1;

					for (int i = 0; i < _psdata.length; i++) {
						_psdata_new[i] = _psdata[i];
					}

					_psdata_new[len - 1] = new PhaseSplitDetailStruct();
					_psdata_new[len - 1].phaseId = phaseId.charAt(0);
					_psdata_new[len - 1].splitVal = (short) splitVal;
					_psdata_new[len - 1].features = (byte) features;
					_psdata_new[len - 1].nextPhase = nextPhase.charAt(0);
					_psdata_new[len - 1].allowLateDemands = (byte) allowLateDemands;

					_spdata.phaseSeq = _psdata_new;
					map.put(key, _spdata);

					log.debug("init_SitePlan_set--SplitPlanStructList= " + _spdata);
				}

			}

			Iterator<SplitPlanStruct> iter = map.values().iterator();

			while (iter.hasNext()) {
				splitPlanStructList.add(iter.next());
			}

			log.debug("EA_GLIDE_DataSending.init_sitePlan_set() success.size=" + splitPlanStructList.size());

		} catch (SQLException e) {
			ErrorHandling.DBError("EA_GLIDE_DataSending.init_sitePlan_set() failed", e);
			// return false;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
		return (ArrayList<SplitPlanStruct>) splitPlanStructList;
	}
}
