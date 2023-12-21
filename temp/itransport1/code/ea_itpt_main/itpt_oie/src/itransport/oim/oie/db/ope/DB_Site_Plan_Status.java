package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET</p>
 * @author: Wang Dongyun
 * @version 1.0, 10 Jun 2003
 */

import itransport.CyclePlanStruct;
import itransport.LinkPlanStruct;
import itransport.PhaseSplitDetailStruct;
import itransport.SSOffsetPlanStruct;
import itransport.SiteOffsetPlanStruct;
import itransport.SitePlanStatusStruct;
import itransport.SitePlan_Status;
import itransport.SiteSplitPlanStruct;
import itransport.SplitPlanStruct;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.site.SitePhaseTime_Item;
import itransport.utils.DB_Connection;

public class DB_Site_Plan_Status {
	private static Logger log = Logger.getLogger(DB_Site_Plan_Status.class);

	public static SitePlan_Status readSitePlanStatus(int site_id) throws SQLException {

		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		log.debug("DB_Site_Plan_Status.readSitePlanStatus() START");
		try {
			conn = DB_Connection.getOperationConnection();
			// String query =
			// "select * from DBO.SITE_PLAN_STATUS where SITE_ID = ?";
			String query = "SELECT SITE_ID,SPLIT_PLAN_NO,OFFSET_PLAN_NO,LINK_PLAN_NO,CYCLE_TIME,CTL_MODE,SP_LOCKED,OP_LOCKED,SS_LOCKS FROM dbo.SITE_PLAN_STATUS where SITE_ID = ?";

			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, site_id);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				SitePlan_Status returnStruct = new SitePlan_Status();
				returnStruct.SITE_ID = rs.getShort("SITE_ID");
				returnStruct.SPLIT_PLAN_NO = rs.getShort("SPLIT_PLAN_NO");
				returnStruct.OFFSET_PLAN_NO = rs.getShort("OFFSET_PLAN_NO");
				returnStruct.LINK_PLAN_NO = rs.getShort("LINK_PLAN_NO");
				returnStruct.CYCLE_TIME = rs.getShort("CYCLE_TIME");
				returnStruct.CTL_MODE = rs.getShort("CTL_MODE");
				returnStruct.SP_LOCKED = rs.getByte("SP_LOCKED");
				returnStruct.OP_LOCKED = rs.getByte("OP_LOCKED");
				returnStruct.SS_LOCKS = rs.getByte("SS_LOCKS");
				log.debug("DB_Site_Plan_Status.readSitePlanStatus() END");
				return returnStruct;
			} // rs.next()
			else {
				throw new SQLException("Unable to find Site ID [" + site_id + "] in table DBO.SITE_PLAN_STATUS");
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	} // end readSitePlanStatus()

	public static void updateSitePlanStatus(SitePlanStatusStruct planStatus) throws SQLException {
		String uquery = "UPDATE dbo.SITE_PLAN_STATUS SET " + "SPLIT_PLAN_NO=?, OFFSET_PLAN_NO=?,CTL_MODE=?,"
				+ "SP_LOCKED=?,OP_LOCKED=?,SS_LOCKS=? WHERE SITE_ID=?";

		Connection conn = null;
		PreparedStatement ps = null;
		try {
			conn = DB_Connection.getOperationConnection();
			ps = conn.prepareStatement(uquery);

			ps.setInt(1, planStatus.planNos & 0x1F);
			ps.setInt(2, (planStatus.planNos & 0xE0) / 32); // bits 6,7,8
			ps.setInt(3, (planStatus.specialFacilities & 0xE0) / 32); // bits
																		// 6,7,8

			ps.setInt(4, planStatus.locks & 0x01);
			ps.setInt(5, (planStatus.locks & 0x02) / 2);
			ps.setInt(6, (planStatus.locks & 0x80) / 128);

			ps.setInt(7, planStatus.siteId);

			ps.executeUpdate();
		} catch (SQLException e) {
			// DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	}

	public static boolean isSplitPlanZero(int siteID) throws SQLException, Exception {
		boolean ret = false;

		PreparedStatement pstmt = null;
		Connection conn = null;
		ResultSet rs = null;
		int splitPlanNo = 0;

		try {
			conn = DB_Connection.getOperationConnection();

			String query = "select SPLIT_PLAN_NO from DBO.SITE_PLAN_STATUS where SITE_ID = ? ";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, siteID);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				splitPlanNo = rs.getInt("SPLIT_PLAN_NO");
			} else {
				throw new Exception("Error - Site ID [" + siteID + "] not found!!!");
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		if (splitPlanNo == 0) {
			ret = true;
		} else {
			ret = false;

		}
		return ret;
	} // end isSplitPlanZero()

	public static SitePhaseTime_Item[] getSitePhaseTime(int siteID) throws SQLException, Exception {
		log.debug("DB_Site_Plan_Status.getSitePhaseTime() START");
		// algorithm : calculation of phase time
		// IF SPLIT_PLAN_NO == 0 (ie operator has trimed it)
		// read the phase_time from the PT_A, PT_B... fields in
		// SITE_PLAN_STATUS.
		// ELSE...
		// 1st, get the split_val and cycle_time with PhaseID from
		// SITE_SPLIT_PLAN
		// 1) split_val X <---- Y ---->
		// bit 15 14 13... 0 (ie X is bit 15 MSB) 14->0 is Y
		// 2) cycle_time
		//
		// if X==0 (Y is a percentage)
		// then if Y==1 phase_time = 0
		// else if Y==0 phase_time = (100 - sum(rest of phase_time)) to be done
		// later after whole list is out; code=-1;
		// else (Y not 0 or 1) phase_time = (cycle_time * Y) / 100
		//
		// else if X==1
		// then if Y==1 phase_time = 0
		// else if Y==0 phase_time = (cycle_time - sum(rest of phase_time)) to
		// be done later; code=-10
		// else (Y not 0 or 1) phase_time = Y
		//
		// error conditions:
		// 1) any of phase_time goes negative
		// 2) if there is more than one stretch phase

		PreparedStatement pstmt = null;
		Connection conn = null;
		ResultSet rs = null;
		SitePhaseTime_Item[] returnStruct = null;
		String query = "";

		int splitPlanNo = 0;
		long[] splitValArr = new long[7]; // prepare for phase A - G max
		for (int i = 0; i < 7; i++) {
			splitValArr[i] = -1; // -1 if unused. Initialized as such.

		}
		int splitVal = 0;
		String phaseID = "";
		List<SitePhaseTime_Item> list = new LinkedList<SitePhaseTime_Item>();

		try {
			conn = DB_Connection.getOperationConnection();

			// Check if split plan number is 0. YES => get phaseTime from table
			// directly
			query = "select SPLIT_PLAN_NO, CYCLE_TIME, PT_A, PT_B, PT_C, PT_D, PT_E, "
					+ "PT_F, PT_G from DBO.SITE_PLAN_STATUS where SITE_ID = ? ";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, siteID);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				splitPlanNo = rs.getInt("SPLIT_PLAN_NO");
				rs.getInt("CYCLE_TIME");
//				if (GlobalVars.isFallbackMode()) {
//					ShortHolder nomCLHolder = new ShortHolder();
//					ShortHolder reqCLHolder = new ShortHolder();
//					int ret2 = CorbaClientGLIDE.OG_getSiteCycleTimeStatus(
//							siteID, nomCLHolder, reqCLHolder);
//					if (ret2 >= 0) {
//						cycleTime = reqCLHolder.value;
//					}
//				}
				splitValArr[0] = rs.getInt("PT_A");
				splitValArr[1] = rs.getInt("PT_B");
				splitValArr[2] = rs.getInt("PT_C");
				splitValArr[3] = rs.getInt("PT_D");
				splitValArr[4] = rs.getInt("PT_E");
				splitValArr[5] = rs.getInt("PT_F");
				splitValArr[6] = rs.getInt("PT_G");
			} else {
				throw new Exception("Error - Site ID [" + siteID + "] not found!!!");
			}

			if (splitPlanNo == 0) {
				// if splitPlanNo == 0 => operator has trimmed the values.
				// use the phaseTime from the table values.
				for (int i = 0; i < 7; i++) {
					if (splitValArr[i] != -1) {

						// phase_time = getPhaseTime(splitValArr[i], cycleTime);
						switch (i) {
						case 0:
							phaseID = "A";
							break;
						case 1:
							phaseID = "B";
							break;
						case 2:
							phaseID = "C";
							break;
						case 3:
							phaseID = "D";
							break;
						case 4:
							phaseID = "E";
							break;
						case 5:
							phaseID = "F";
							break;
						case 6:
							phaseID = "G";
							break;
						default:
							break;
						}
						SitePhaseTime_Item item = new SitePhaseTime_Item(phaseID, splitValArr[i]);// phase_time);
						list.add(item);
					}
				} // end for

			} // end of splitPlanNo == 0
			else {
				// need to get phaseTime from calculations using SITE_SPLIT_PLAN
				// and SITE_PLAN_STATUS
				// release resources
				DB_Connection.close(rs);
				DB_Connection.close(pstmt);

				query = "select DISTINCT B.SPLIT_VAL, B.PHASE_ID from "
						+ "DBO.SITE_PLAN_STATUS A, DBO.SITE_SPLIT_PLAN B where " + "B.SITE_ID = ? and "
						+ "(A.SITE_ID = B.SITE_ID and A.SPLIT_PLAN_NO = B.SPLIT_PLAN_NO) ORDER BY PHASE_ID";
				pstmt = conn.prepareStatement(query);
				pstmt.setInt(1, siteID);
				rs = pstmt.executeQuery();

				while (rs.next()) {
					splitVal = rs.getInt("SPLIT_VAL");
					phaseID = GlobalVars.ChangeNull(rs.getString("PHASE_ID"));
					// phase_time = getPhaseTime(splitVal, cycleTime);

					SitePhaseTime_Item item = new SitePhaseTime_Item(phaseID, splitVal);// phase_time);
					// int _negativeCount = 0;
					// if (phase_time > 0) {
					// // avoid adding the coded values (negative).
					// totalPhaseTime += phase_time;
					// }
					// else {
					// _negativeCount++;
					// // if more than one negative tag - error condition (2)
					// if (_negativeCount > 1) {
					// throw new
					// Exception("Error in processing getSitePhaseTime(siteID=["
					// + siteID + "] : more than one stretch phase detected.");
					// }
					// }
					list.add(item);
				} // while
			} // end else (splitPlanNo != 0)

			// Convert to array
			returnStruct = list.toArray(new SitePhaseTime_Item[0]);

			// // fill in the coded values - this applies for case if
			// splitPlanNo !=0.
			// // handle the stretch phase.
			// for (int i = 0; i < returnStruct.length; i++) {
			// if (returnStruct[i].phaseTime == _CODE_Y_PERCENTAGE) {
			// returnStruct[i].phaseTime = (100 - totalPhaseTime);
			// }
			// if (returnStruct[i].phaseTime <= _CODE_Y_VALUE) {
			// returnStruct[i].phaseTime = (cycleTime - totalPhaseTime);
			// }
			//
			// // if phase time is negative, error condition (1)
			// if (returnStruct[i].phaseTime < 0) {
			// throw new
			// Exception("Error in processing getSitePhaseTime(siteID=[" +
			// siteID + "] : phase time goes negative [" +
			// returnStruct[i].phaseTime +
			// "]");
			// }
			// }

			log.debug("DB_Site_Plan_Status.getSitePhaseTime() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	}

	public static String getSiteInventory(int siteID) throws SQLException {
		log.debug("DB_Site_Plan_Status.getSiteInventory() START");

		PreparedStatement pstmt = null;
		Connection conn = null;
		ResultSet rs = null;
		String returnVal = "";

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select TELE_LINE_NO from " + "DBO.SITE_INVENTORY where " + "SITE_ID = ? ";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, siteID);
			rs = pstmt.executeQuery();

			if (rs.next()) {
				returnVal = GlobalVars.ChangeNull(rs.getString("TELE_LINE_NO"));
			}
			log.debug("DB_Site_Plan_Status.getSiteInventory() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnVal;
	} // end getSiteInventory()

	public static SiteSplitPlanStruct getSplitPlans(short siteID) throws SQLException {
		// Note: the SiteSplitPlanStruct has 3 levels of structures. In the
		// course of
		// reading up from the DB, each level is implemented in a DB access to
		// read up the
		// corresponding data, even though they are all from the same table.
		//
		// The split Plan (main) has multiple split plans, & each split plan has
		// multiple phase Details.
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		String sql = "SELECT DISTINCT ALLOW_LATE_DEMANDS, DCL, LATE_DEMAND_THRESHOLD FROM "
				+ "DBO.SITE_SPLIT_PLAN WHERE SITE_ID = ? ";
		short allowLateDemands, dcl, lateDemandThreshold;
		try {
			conn = DB_Connection.getOperationConnection();

			// filling in the main - SiteSplitPlanStruct
			ps = conn.prepareStatement(sql);
			ps.setInt(1, siteID);
			rs = ps.executeQuery();

			if (rs.next()) {
				allowLateDemands = rs.getShort("ALLOW_LATE_DEMANDS");
				dcl = rs.getShort("DCL");
				lateDemandThreshold = rs.getShort("LATE_DEMAND_THRESHOLD");

				// filling in the split plans - SplitPlanStruct[]
				SplitPlanStruct[] splitPlan = readsplitPlan(conn, siteID);
				// end filling in the split plans - SplitPlanStruct[]
				return new SiteSplitPlanStruct(siteID, dcl, allowLateDemands, lateDemandThreshold, splitPlan);
			} else {
				return null;
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
	} // end getSplitPlans()

	private static SplitPlanStruct[] readsplitPlan(Connection conn, int site_id) {
		String querySplitPlans = "SELECT DISTINCT FLAGS, SPLIT_PLAN_NO from DBO.SITE_SPLIT_PLAN WHERE "
				+ "SITE_ID = ? ORDER BY SPLIT_PLAN_NO";
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<SplitPlanStruct> listSplitPlan = new LinkedList<SplitPlanStruct>();

		byte flags;
		short planNo;

		try {
			ps = conn.prepareStatement(querySplitPlans);
			ps.setInt(1, site_id);
			rs = ps.executeQuery();

			while (rs.next()) {
				flags = rs.getByte("FLAGS");
				planNo = rs.getShort("SPLIT_PLAN_NO");

				// filling in the phase details
				PhaseSplitDetailStruct[] phaseDetail = readPhaseSplitDetail(conn, site_id, planNo);
				// end filling in the phase details

				listSplitPlan.add(new SplitPlanStruct(planNo, flags, phaseDetail));
				// listSplitPlan.add(new SplitPlanStruct(new
				// Integer(0).shortValue(),planNo, flags,new
				// Integer(0).shortValue(),new Integer(0).shortValue(),
				// phaseDetail));
			}
			return listSplitPlan.toArray(new SplitPlanStruct[0]);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new SplitPlanStruct[0];
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	private static PhaseSplitDetailStruct[] readPhaseSplitDetail(Connection conn, int siteID, short planNo) {
		String queryPhaseDetails = "SELECT DISTINCT PHASE_ID, SPLIT_VAL, FEATURES, NEXT_PHASE,ALLOW_LATE_DEMANDS FROM DBO.SITE_SPLIT_PLAN where "
				+ "SITE_ID = ? and SPLIT_PLAN_NO = ? ORDER BY PHASE_ID";
		List<PhaseSplitDetailStruct> listPhaseDetail = new LinkedList<PhaseSplitDetailStruct>();
		ResultSet rs = null;
		PreparedStatement ps = null;
		char nextPhase, phaseID;
		short splitVal;
		byte features;
		try {
			ps = conn.prepareStatement(queryPhaseDetails);
			ps.setInt(1, siteID);
			ps.setShort(2, planNo);
			rs = ps.executeQuery();

			while (rs.next()) {
				String tmpStr = rs.getString("NEXT_PHASE");
				if ((tmpStr == null) || (tmpStr.equals(""))) {
					tmpStr = " ";
				}
				nextPhase = tmpStr.charAt(0);
				tmpStr = rs.getString("PHASE_ID");
				if ((tmpStr == null) || (tmpStr.equals(""))) {
					tmpStr = " ";
				}
				phaseID = tmpStr.charAt(0);
				splitVal = rs.getShort("SPLIT_VAL");
				features = rs.getByte("FEATURES");
				// allowLateDemands = rs.getShort("ALLOW_LATE_DEMANDS");
				listPhaseDetail.add(new PhaseSplitDetailStruct(phaseID, splitVal, features, nextPhase));
			}
			return listPhaseDetail.toArray(new PhaseSplitDetailStruct[0]);
		} catch (Exception e) {
			ErrorHandling.DBError(e);
			return new PhaseSplitDetailStruct[0];
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
		}
	}

	public static SiteOffsetPlanStruct[] getOffsetPlans(short siteID) throws SQLException {
		log.debug("DB_Site_Plan_Status.getOffsetPlans() START");
		String tmpStr;
		PreparedStatement pstmt = null;
		Connection conn = null;
		ResultSet rs = null;
		SiteOffsetPlanStruct[] returnStruct = null;

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select DISTINCT COORDINATED_PHASE, HCL_OFFSET, LCL_OFFSET, MASTER_INT_NUM, "
					+ "MASTER_PHASE, PLAN_NO, SLAVE_INTERSECTION, SLAVE_OFFSET from " + "DBO.SITE_OFFSET_PLAN where "
					+ "SITE_ID = ? ORDER BY PLAN_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, siteID);
			rs = pstmt.executeQuery();

			short hclOffset, lclOffset, masterIntNum, planNo, slaveOffset;
			char coordinatedPhase, masterPhase;
			byte slaveIntersection;
			List<SiteOffsetPlanStruct> list = new LinkedList<SiteOffsetPlanStruct>();
			while (rs.next()) {
				tmpStr = rs.getString("COORDINATED_PHASE");
				if ((tmpStr == null) || (tmpStr.equals(""))) {
					tmpStr = " ";
				}
				coordinatedPhase = tmpStr.charAt(0);
				hclOffset = rs.getShort("HCL_OFFSET");
				lclOffset = rs.getShort("LCL_OFFSET");
				masterIntNum = rs.getShort("MASTER_INT_NUM");
				tmpStr = rs.getString("MASTER_PHASE");
				if ((tmpStr == null) || (tmpStr.equals(""))) {
					tmpStr = " ";
				}
				masterPhase = tmpStr.charAt(0);
				planNo = rs.getShort("PLAN_NO");
				slaveIntersection = rs.getByte("SLAVE_INTERSECTION");
				slaveOffset = rs.getShort("SLAVE_OFFSET");
				list.add(new SiteOffsetPlanStruct(planNo, lclOffset, hclOffset, slaveIntersection, coordinatedPhase,
						masterIntNum, slaveOffset, masterPhase));
			}
			returnStruct = list.toArray(new SiteOffsetPlanStruct[0]);
			log.debug("DB_Site_Plan_Status.getOffsetPlans() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getOffsetPlans()

	public static SSOffsetPlanStruct[] getSSOffsetPlans(String region, short ssNo) throws SQLException {
		log.debug("DB_Site_Plan_Status.getSSOffsetPlans() START");

		PreparedStatement pstmt = null;
		Connection conn = null;
		ResultSet rs = null;
		SSOffsetPlanStruct[] returnStruct = null;

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select DISTINCT HCL_OFFSET, LCL_OFFSET, INTERPOLATE, " + "PLAN_NO  from "
					+ "DBO.SS_OFFSET_PLAN where " + "REGION_NAME = ? and SS_NO = ? ORDER BY PLAN_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, region);
			pstmt.setShort(2, ssNo);
			rs = pstmt.executeQuery();

			short hclOffset, lclOffset, planNo;
			byte interpolate;
			List<SSOffsetPlanStruct> list = new LinkedList<SSOffsetPlanStruct>();
			while (rs.next()) {
				hclOffset = rs.getShort("HCL_OFFSET");
				lclOffset = rs.getShort("LCL_OFFSET");
				planNo = rs.getShort("PLAN_NO");
				interpolate = rs.getByte("INTERPOLATE");
				list.add(new SSOffsetPlanStruct(planNo, lclOffset, hclOffset, interpolate));
			}
			returnStruct = list.toArray(new SSOffsetPlanStruct[0]);
			log.debug("DB_Site_Plan_Status.getSSOffsetPlans() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getSSOffsetPlans()

	public static LinkPlanStruct[] getLinkPlans(String region, short ssNo) throws SQLException {
		log.debug("DB_Site_Plan_Status.getLinkPlans() START");
		String tmpStr;
		PreparedStatement pstmt = null;
		Connection conn = null;
		ResultSet rs = null;
		LinkPlanStruct[] returnStruct = null;

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select DISTINCT HCL, LCL, PHASE_ID, " + "PLAN_NO, SITE_ID  from "
					+ "DBO.SS_LINK_PLAN where " + "REGION_NAME = ? and SS_NO = ? ORDER BY PLAN_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, region);
			pstmt.setShort(2, ssNo);
			rs = pstmt.executeQuery();

			short hcl, lcl, planNo, siteID;
			char phaseID;
			List<LinkPlanStruct> list = new LinkedList<LinkPlanStruct>();
			while (rs.next()) {
				hcl = rs.getShort("HCL");
				lcl = rs.getShort("LCL");
				tmpStr = rs.getString("PHASE_ID");
				if ((tmpStr == null) || (tmpStr.equals(""))) {
					tmpStr = " ";
				}
				phaseID = tmpStr.charAt(0);
				planNo = rs.getShort("PLAN_NO");
				siteID = rs.getShort("SITE_ID");
				list.add(new LinkPlanStruct(planNo, lcl, hcl, siteID, phaseID));
			}
			returnStruct = list.toArray(new LinkPlanStruct[0]);
			log.debug("DB_Site_Plan_Status.getLinkPlans() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getLinkPlans()

	public static CyclePlanStruct[] getCyclePlans(String region, short ssNo) throws SQLException {
		log.debug("DB_Site_Plan_Status.getCyclePlans() START");

		PreparedStatement pstmt = null;
		Connection conn = null;
		ResultSet rs = null;
		CyclePlanStruct[] returnStruct = null;

		try {
			conn = DB_Connection.getOperationConnection();
			String query = "select DISTINCT CYCLE_LENGTH, CYCLE_PLAN_NO from " + "DBO.SS_CYCLE_PLAN where "
					+ "REGION = ? and SS_NO = ? ORDER BY CYCLE_PLAN_NO";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, region);
			pstmt.setShort(2, ssNo);
			rs = pstmt.executeQuery();

			short planNo, cycleLength;
			List<CyclePlanStruct> list = new LinkedList<CyclePlanStruct>();
			while (rs.next()) {
				cycleLength = rs.getShort("CYCLE_LENGTH");
				planNo = rs.getShort("CYCLE_PLAN_NO");
				list.add(new CyclePlanStruct(planNo, cycleLength));
			}
			returnStruct = list.toArray(new CyclePlanStruct[0]);
			log.debug("DB_Site_Plan_Status.getCyclePlans() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end getCyclePlans()

	public static void update(int site_id, byte link_plan_no, short cycle_time) throws SQLException {

		String sql = "UPDATE dbo.SITE_PLAN_STATUS SET LINK_PLAN_NO=?,CYCLE_TIME=? WHERE SITE_ID=?";
		Connection con = null;
		PreparedStatement st = null;
		try {
			con = DB_Connection.getOperationConnection();
			st = con.prepareStatement(sql);
			int i = 1;
			st.setLong(i++, link_plan_no);
			st.setLong(i++, cycle_time);
			st.setInt(i++, site_id);
			st.executeUpdate();
		} // try
		catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
	}

	// added by Chen Gang, Nov. 14, 2003
	public static void updatePhaseTime(int site_id, String[] phase_ids, long[] phase_times) throws SQLException {
		// phase_ids will be one of the chars "A" B,....G. phase times is
		// corresponding time update to
		// table SITE_PLAN_STATUS, field PT_A, PT_B, PT_C, PT_D, PT_E, PT_F,
		// PT_G.
		if (phase_ids.length == 0 || phase_times.length == 0) {
			throw new SQLException("Length of Phase IDs or Phase Times Can Not be Zero");
		}

		if (phase_ids.length != phase_times.length) {
			throw new SQLException("Length of Phase IDs and Phase Times Not Equal");
		}

		String sql = "Update dbo.SITE_PLAN_STATUS set ";
		sql += " PT_" + phase_ids[0] + "=? ";
		for (int i = 1; i < phase_ids.length; i++) {
			sql += ", PT_" + phase_ids[i] + "=? ";
		}

		sql += " Where SITE_ID=?";

		Connection conn = null;
		PreparedStatement pst = null;
		try {
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);

			int i = 0;
			for (; i < phase_ids.length; i++) {
				pst.setLong(i + 1, phase_times[i]);

			}
			pst.setInt(i + 1, site_id);

			pst.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

//	public static void main(String args[]) throws Exception {
//		String propertiesFile = args[0];
//		if (!Configs.loadProperties(propertiesFile)) { // properties must be
//														// loaded before doing
//														// anything
//			System.out.println("Load properties file " + propertiesFile
//					+ " failed");
//			System.exit(0);
//		}
//
//		// init database connection before any database operation
//		GlobalVars.initDBPools();
//
//		try {
//			updatePhaseTime(101, new String[] { "a", "b", "g" }, new long[] {
//					-2, -3, -4 });
//		} catch (SQLException ex) {
//			ex.printStackTrace();
//		}
//	}
}
