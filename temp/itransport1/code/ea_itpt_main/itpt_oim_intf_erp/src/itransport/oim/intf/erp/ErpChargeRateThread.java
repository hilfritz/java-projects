package itransport.oim.intf.erp;

/**
 * <p>Title: </p>
 * <p>Description: This thread is used to get the ERP charge table and ERP gantry
 * operation hours from ERP system.</p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies</p>
 * @author Wang Dongyun
 * @version 6.2
 */

import itransport.utils.DB_Connection;
import itransport.utils.DB_Connection.CONN;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

public class ErpChargeRateThread implements Runnable {
	private static Logger log = Logger.getLogger(ErpChargeRateThread.class);
	int _t_run_time;

	Timestamp _oldEFFDate = null, _currEFFDate = null, _holdOldEFFDate = null;
	Timestamp _oldOSTNChangeDate = null, _currOSTNChangeDate = null, _holdOldOSTNChangeDate = null;
	Timestamp _oldOSTNEffectiveStartDate = null, _currOSTNEffectiveStartDate = null, _holdOldOSTNEffectiveStartDate = null;

	Vector<String> _dayType_vec = new Vector<String>();// store ERP day type
	Vector<String> _zone_vec = new Vector<String>();// store ERP Zone
	Vector<String> _ostn_vec = new Vector<String>();// store ERP OSTN
	Vector<String> _rate_vec = new Vector<String>();// store ERP Rate
	Vector<String> _OSTN_operation_hour_vec = new Vector<String>();// store OSTN opreation hour
	Vector<String> _classCount_vec = new Vector<String>();// store ERP class count

	boolean _EffectiveDateChanged = false;
	boolean _OSTNOperationHourChanged = false;

	private static final int ERRCODE1 = 25402;
	private static final int ERRCODE2 = 25405;
	private static final int ERRCODE3 = 25408;

//	public static void main(String[] argv) {
//		ErpChargeRateThread crt = new ErpChargeRateThread();
//		crt.putParameter(1112);
//		crt.start();
//	}

	/**
	 * default constractor
	 **/
	public ErpChargeRateThread() {
	}

	// set the run time parameter
	public void putParameter(int run_time) {
		_t_run_time = run_time;
		log.info("Charge Rate Thread:will get the charge rate at " + _t_run_time);
	}

	/** starts this thread */
	public void start() {
		Thread t = new Thread(this);
		t.start();
	}

	/** major part of this thread */
	@Override
	public void run() {
		boolean first_time = true, sleep_flag = true;
		Calendar cal = null;
		int m_hour, m_min;

		while (true) {
			try {
				sleep_flag = true;
				while (sleep_flag) {
					try {
						Thread.sleep(30000); // sleep half a minutes
					} catch (Exception timeout) {
					}
					cal = Calendar.getInstance();
					m_hour = cal.get(Calendar.HOUR_OF_DAY);
					m_min = cal.get(Calendar.MINUTE);
					if (first_time) {
						sleep_flag = false;
						first_time = false;
					}
					if ((m_hour * 100 + m_min) == _t_run_time) {
						sleep_flag = false;
					}
					cal = null;
				}
				log.info("ErpChargeRateThread wake up at " + new Date().toString());
				// check if the ERP rate effective date is tally in both systems
				log.info("get ERP Rate Effective Date from ERP System");
				_currEFFDate = getERPEFFDate();
				if (_currEFFDate == null) { // ERP system down
					continue;
				}
				log.info("Effective Date from ERP System is " + _currEFFDate.toString());
				_oldEFFDate = getDBEFFDate();
				_holdOldEFFDate = _oldEFFDate;
				if (_oldEFFDate == null) {
					log.info("Effective Date from itransport System is null");
				} else {
					log.info("Effective Date from itransport System is " + _oldEFFDate.toString());
				}
				// if (!_currEFFDate.equals(_oldEFFDate) && _currEFFDate.before(new
				// Timestamp(System.currentTimeMillis())))
				if (!_currEFFDate.equals(_oldEFFDate)) { // ERP rates change
					log.info("ERP rates changed");
					getERPRateData();
					writeERPRateDataToDB();
					_oldEFFDate = _currEFFDate;
					_EffectiveDateChanged = true;
				}
				/*
				// check if the OSTN operation hour is same in both system
				log.info("get OSTN operation hour change Date from ERP System");
				_currOSTNChangeDate = getERPOSTNChangeDate();
				if (_currOSTNChangeDate == null) { // ERP system down
					continue;
				}
				log.info("OSTN change Date from ERP System is " + _currOSTNChangeDate.toString());
				log.info("get OSTN operation hour change Date from itransport System");
				_oldOSTNChangeDate = getDBOSTNChangeDate();
				_holdOldOSTNChangeDate = _oldOSTNChangeDate;
				if (_oldOSTNChangeDate == null) {
					log.info("OSTN change Date from itransport System is null");
				} else {
					log.info("OSTN change Date from itransport System is " + _oldOSTNChangeDate.toString());
				}
				if (!_currOSTNChangeDate.equals(_oldOSTNChangeDate)) { // OSTN operation hour changed
					log.info("OSTN operation hour changed");
					getOSTNOperationHour();
					writeOperationHourToDB();
					_oldOSTNChangeDate = _currOSTNChangeDate;
					_OSTNOperationHourChanged = true;
				}
				*/
				
				// logic changed for checking OSTN operation hour
				// check if the OSTN operation hour is same in both system
				// will check effective start date
				log.info("get OSTN operation hour effective start Date from ERP System");
				_currOSTNEffectiveStartDate = getERPOSTNEffectiveStartDate();
				if (_currOSTNEffectiveStartDate == null) { // ERP system down
					continue;
				}
				log.info("OSTN effective start Date from ERP System is " + _currOSTNEffectiveStartDate.toString());
				log.info("get OSTN operation hour effective start Date from itransport System");
				_oldOSTNEffectiveStartDate = getDBOSTNEffectiveStartDate();
				_holdOldOSTNEffectiveStartDate = _oldOSTNEffectiveStartDate;
				if (_oldOSTNEffectiveStartDate == null) {
					log.info("OSTN effective start Date from itransport System is null");
				} else {
					log.info("OSTN effective start Date from itransport System is " + _oldOSTNEffectiveStartDate.toString());
				}
				if (!_currOSTNEffectiveStartDate.equals(_oldOSTNEffectiveStartDate)) { // OSTN operation hour changed
					log.info("OSTN operation hour changed");
					
					cal = Calendar.getInstance();
					Timestamp currentDate = new Timestamp(cal.getTimeInMillis());
					
					//check the relation between current date and effective start date in ERP
					if (currentDate.before(_currOSTNEffectiveStartDate)){
						log.info("OSTN operation hour will be changed in future date " + _currOSTNEffectiveStartDate.toString());
						_OSTNOperationHourChanged = false;
					}
					else {
						log.info("OSTN operation hour changed and will update i-Transport DB table");
						getOSTNOperationHour();
						writeOperationHourToDB();
						_oldOSTNEffectiveStartDate = _currOSTNEffectiveStartDate;
						_OSTNOperationHourChanged = true;
					}
				}
				
				if (_EffectiveDateChanged || _OSTNOperationHourChanged) {// generate correct ERP charge rate based on
																			// charge table & operation hour
					generateERPRate();
					_EffectiveDateChanged = false;
					_OSTNOperationHourChanged = false;
				}
				try {
					Thread.sleep(3600000); // sleep one hour and go while loop for the next run time
				} catch (Exception tm) {
				}
			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	// get ERP rate related information from ERP system
	private void getERPRateData() {
		long startTime = new Date().getTime();
		try {
			getERPZone();
			getERPDayType();
			getERPOSTN();
			getERPRate();
			long endTime = new Date().getTime();
			log.info("get ERP rate data from ERP took " + (endTime - startTime) / 1000 + " seconds");
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getERPRateData " + e.toString());
		}
	}

	// get OSTN operation hour from ERP system
	private void getOSTNOperationHour() {
		Connection erpCon = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		String tempStart = null, tempEnd = null;
		try {
			_OSTN_operation_hour_vec = new Vector<String>();
			String query = "select OSTN_OP_HR_ID,ZONE_CDE,DAY_TYP_ID,STRT_TME,END_TME,SYS_DTE, EFF_STR_DT, OP_CD from v_ostn_op_hr";
			erpCon = ERPDB_Connection.getConnection();
			if (erpCon != null) {
				ps = erpCon.prepareStatement(query);
				rs = ps.executeQuery();
				while (rs.next()) {
					tempStart = rs.getTimestamp(4).toString();
					tempStart = "2000-01-01" + tempStart.substring(10);
					tempEnd = rs.getTimestamp(5).toString();
					tempEnd = "2000-01-01" + tempEnd.substring(10);
					_OSTN_operation_hour_vec.addElement("" + rs.getInt(1) + "|" + rs.getString(2) + "|" + rs.getInt(3)
							+ "|" + Timestamp.valueOf(tempStart).getTime() + "|" + Timestamp.valueOf(tempEnd).getTime()
							+ "|" + rs.getTimestamp(6).getTime()
							+ "|" + rs.getTimestamp(7).getTime()
							+ "|" + rs.getInt(8));
				}
			}
			log.info("finished geting OSTN operation hour");
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getOSTNOperationHour " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			ERPDB_Connection.close(erpCon);
		}
	}

	// get ERP rate effective date from ERP system
	private Timestamp getERPEFFDate() {
		Connection erpCon = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Timestamp ts = null;
		try {
			erpCon = ERPDB_Connection.getConnection();
			if (erpCon != null) {
				ps = erpCon
						.prepareStatement("select max(eff_strt_dte) from v_erp_chrg_tbl where eff_strt_dte<=sysdate");
				rs = ps.executeQuery();
				rs.next();
				ts = rs.getTimestamp(1);
				// ErpLink._errorLog.write("Effective Date from ERP System: "+ts.toString());
			}
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getERPEFFDate " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			ERPDB_Connection.close(erpCon);
		}
		return ts;
	}

	// get ERP OSTN operationa hour change date from ERP system
	private Timestamp getERPOSTNChangeDate() {
		Connection erpCon = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Timestamp ts = null;
		try {
			erpCon = ERPDB_Connection.getConnection();
			if (erpCon != null) {
				ps = erpCon.prepareStatement("select max(sys_dte) from v_ostn_op_hr");
				rs = ps.executeQuery();
				rs.next();
				ts = rs.getTimestamp(1);
				// ErpLink._errorLog.write("OSTN change Date from ERP System: "+ts.toString());
			}
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getERPOSTNChnageDate " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			ERPDB_Connection.close(erpCon);
		}
		return ts;
	}
	
	// get ERP OSTN operationa hour effective date from ERP system
	private Timestamp getERPOSTNEffectiveStartDate() {
		Connection erpCon = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Timestamp ts = null;
		try {
			erpCon = ERPDB_Connection.getConnection();
			if (erpCon != null) {
				ps = erpCon.prepareStatement("select max(eff_str_dt) from v_ostn_op_hr");
				rs = ps.executeQuery();
				rs.next();
				ts = rs.getTimestamp(1);
				// ErpLink._errorLog.write("OSTN change Date from ERP System: "+ts.toString());
			}
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getERPOSTNEffectiveStartDate " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			ERPDB_Connection.close(erpCon);
		}
		return ts;
	}

	// get ERP day type information from ERP system
	private void getERPDayType() {
		Connection erpCon = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			_dayType_vec = new Vector<String>();
			String query = "select DAY_TYP_ID,DAY_TYP_DESC from v_day_typ";
			erpCon = ERPDB_Connection.getConnection();
			if (erpCon != null) {
				ps = erpCon.prepareStatement(query);
				rs = ps.executeQuery();
				while (rs.next()) {
					// modified by WDY on 20080520 for CRF #103
					if (rs.getInt(1) == 2) // Saturday
					{
						_dayType_vec.addElement("" + rs.getInt(1) + "|" + "Saturday");
					} else {
						_dayType_vec.addElement("" + rs.getInt(1) + "|" + rs.getString(2));
					}
				}
			}
			log.info("finished getting ERP day type");
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getERPDayType " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			ERPDB_Connection.close(erpCon);
		}
	}

	// get ERP OSTN information from ERP system
	private void getERPOSTN() {
		Connection erpCon = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			_ostn_vec = new Vector<String>();
			String query = "select OSTN_ID,OSTN_LOC,ZONE_CDE from ostn";
			erpCon = ERPDB_Connection.getConnection();
			if (erpCon != null) {
				ps = erpCon.prepareStatement(query);
				rs = ps.executeQuery();
				while (rs.next()) {
					_ostn_vec.addElement("" + rs.getInt(1) + "|" + rs.getString(2) + "|" + rs.getString(3));
				}
			}
			log.info("finished getting ERP ostn");
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getERPOSTN " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			ERPDB_Connection.close(erpCon);
		}
	}

	// get ERP ZONE information from ERP system
	private void getERPZone() {
		Connection erpCon = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			_zone_vec = new Vector<String>();
			String query = "select ZONE_CDE,ZONE_NAME from V_ZONE where UPPER(ZONE_NAME)<>'TEST' order by ZONE_CDE";
			erpCon = ERPDB_Connection.getConnection();
			if (erpCon != null) {
				ps = erpCon.prepareStatement(query);
				rs = ps.executeQuery();
				while (rs.next()) {
					_zone_vec.addElement("" + rs.getString(1) + "|" + rs.getString(2));
				}
			}
			log.info("finished geting ERP ZONE");
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getERPZone " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			ERPDB_Connection.close(erpCon);
		}
	}

	// get ERP charge rate information from ERP System
	private void getERPRate() {
		String mZone = null, temp = null;
		Connection erpCon = null;
		PreparedStatement ps = null, ps2 = null;
		ResultSet rs = null, rsinfo = null;
		Timestamp effDate = null;
		String query = "select zone_cde, day_typ_id, veh_chrg_cls, chrg_amt, strt_tme,"
				+ "end_tme, eff_strt_dte from v_erp_chrg_tbl where zone_cde=? and day_typ_id in (1,2) "
				+ "and veh_chrg_cls in (102,104,105,107,151,201) and eff_strt_dte=? order by day_typ_id, "
				+ "veh_chrg_cls,strt_tme";

		String query1 = "select ZONE_CDE from v_erp_chrg_tbl group by ZONE_CDE order by ZONE_CDE";

		_rate_vec = new Vector<String>();
		String tempStart = null, tempEnd = null;

		try {
			erpCon = ERPDB_Connection.getConnection();
			if (erpCon != null) {
				ps = erpCon.prepareStatement(query1); // get all the zone
				rs = ps.executeQuery();
				while (rs.next()) {
					effDate = null;
					mZone = rs.getString(1);
					// temp = "select EFF_STRT_DTE from v_erp_chrg_tbl where ZONE_CDE=? order by EFF_STRT_DTE desc";
					temp = "select EFF_STRT_DTE from v_erp_chrg_tbl where ZONE_CDE=? and EFF_STRT_DTE<=sysdate order by EFF_STRT_DTE desc";
					ps2 = erpCon.prepareStatement(temp); // get max effective date for each zone
					ps2.setString(1, mZone);
					rsinfo = ps2.executeQuery();
					if (rsinfo.next()) {
						effDate = rsinfo.getTimestamp(1);
					}
					rsinfo.close();
					ps2.close();

					if (effDate != null) {
						ps2 = erpCon.prepareStatement(query);
						ps2.setString(1, mZone);
						ps2.setTimestamp(2, effDate);
						rsinfo = ps2.executeQuery();
						while (rsinfo.next()) {
							tempStart = rsinfo.getTimestamp(5).toString();
							tempStart = "2000-01-01" + tempStart.substring(10);
							tempEnd = rsinfo.getTimestamp(6).toString();
							tempEnd = "2000-01-01" + tempEnd.substring(10);
							_rate_vec.addElement(rsinfo.getString(1) + "|" + rsinfo.getInt(2) + "|" + rsinfo.getInt(3)
									+ "|" + rsinfo.getFloat(4) + "|" + Timestamp.valueOf(tempStart).getTime() + "|"
									+ Timestamp.valueOf(tempEnd).getTime() + "|" + _currEFFDate.getTime());
						}
						rsinfo.close();
						ps2.close();
					}
				}
			}
			log.info("finished getting ERP rate");
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getERPRate " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(rsinfo);
			DB_Connection.close(ps);
			DB_Connection.close(ps2);
			ERPDB_Connection.close(erpCon);
			effDate = null;
		}
	}

	// write ERP related informaion into i-transport operational database
	private void writeERPRateDataToDB() {
		try {
			writeDayTypeDB();
		} catch (SQLException e) {
			try {
				writeDayTypeDB();
			} catch (SQLException se) {
				log.error("ErpPastDataThread.writeERPRateDataToDB " + e.toString());
			}
		}
		try {
			writeZoneDB();
		} catch (SQLException e) {
			try {
				writeZoneDB();
			} catch (SQLException se) {
				log.error("ErpPastDataThread.writeERPRateDataToDB " + e.toString());
			}
		}
		try {
			writeOSTNDB();
		} catch (SQLException e) {
			try {
				writeOSTNDB();
			} catch (SQLException se) {
				log.error("ErpPastDataThread.writeERPRataDataToDB " + e.toString());
			}
		}
		try {
			writeRateDB();
		} catch (SQLException e) {
			try {
				writeRateDB();
			} catch (SQLException se) {
				log.error("ErpPastDataThread.writeERPRateDataToDB " + e.toString());
			}
		}
	}

	// write OSTN operation hour to i-transport operational database
	private void writeOperationHourToDB() {
		// write ERP related informaion into i-transport operational database
		try {
			writeOSTNOperationHourToDB();
		} catch (SQLException e) {
			try {
				writeOSTNOperationHourToDB();
			} catch (SQLException se) {
				log.error("ErpChargeRateThread.writeOperationHourToDB " + e.toString());
			}
		}
	}

	// write OTSN operation hour to i-transport operational database
	private void writeOSTNOperationHourToDB() throws SQLException {
		Connection conn = null;
		String OpHrInsert = "insert into dbo.ERP_OP_HR (OSTN_OP_HR_ID,ZONE,DAY_TYPE_ID,START_TIME,END_TIME,SYS_TIME,EFF_STR_DT,OP_CD) values (?,?,?,?,?,?,?,?)";
		String OpHrTruncate = "truncate table dbo.ERP_OP_HR REUSE STORAGE";
		PreparedStatement ps = null;
		StringTokenizer st = null;

		try {

			conn = DB_Connection.getConnection(CONN.OPE, false);

			ps = conn.prepareStatement(OpHrTruncate);
			ps.executeUpdate();
			ps.close();
			ps = conn.prepareStatement(OpHrInsert);
			for (int i = 0; i < _OSTN_operation_hour_vec.size(); i++) {
				st = new StringTokenizer(_OSTN_operation_hour_vec.elementAt(i), "|");
				ps.setInt(1, Integer.parseInt(st.nextToken()));
				ps.setString(2, st.nextToken());
				ps.setInt(3, Integer.parseInt(st.nextToken()));
				ps.setTimestamp(4, new Timestamp(Long.parseLong(st.nextToken())));
				ps.setTimestamp(5, new Timestamp(Long.parseLong(st.nextToken())));
				ps.setTimestamp(6, new Timestamp(Long.parseLong(st.nextToken())));
				ps.setTimestamp(7, new Timestamp(Long.parseLong(st.nextToken())));
				ps.setInt(8, Integer.parseInt(st.nextToken()));
				ps.executeUpdate();
			}
			conn.commit();
			log.info("**** write OSTN operation hour at " + new Date(System.currentTimeMillis()).toString());
		} catch (SQLException se) {
			log.error("ErpChargeRateTThread.writeOSTNOperationHourDB " + se.toString());
			int errcode = se.getErrorCode();
			if (errcode == ERRCODE1 || errcode == ERRCODE2 || errcode == ERRCODE3) {
				throw se;
			} else {
				conn.rollback();
			}
		} catch (Exception ee) {
			log.error("ErpChargeRateThread.writeOSTNOperationHourDB " + ee.toString());
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
			st = null;
			_OSTN_operation_hour_vec = null;
		}
	}

	// write ERP day type information into i-transport operational database
	private void writeDayTypeDB() throws SQLException {
		Connection conn = null;
		String dayInsert = "insert into dbo.ERP_DAY_TYPE (DAY_TYPE_ID,DAY_TYPE_DESC) values (?,?)";
		String dayTruncate = "truncate table dbo.ERP_DAY_TYPE REUSE STORAGE";
		PreparedStatement ps = null;
		StringTokenizer st = null;

		try {

			conn = DB_Connection.getConnection(CONN.OPE, false);

			ps = conn.prepareStatement(dayTruncate);
			ps.executeUpdate();
			ps.close();
			ps = conn.prepareStatement(dayInsert);
			for (int i = 0; i < _dayType_vec.size(); i++) {
				st = new StringTokenizer(_dayType_vec.elementAt(i), "|");
				ps.setInt(1, Integer.parseInt(st.nextToken()));
				ps.setString(2, st.nextToken());
				ps.execute();
			}
			conn.commit();
			log.info("**** write erp day type at " + new Date(System.currentTimeMillis()).toString());
		} catch (SQLException se) {
			log.error("ErpCharageRateThread.writeDayTypeDB " + se.toString());
			int errcode = se.getErrorCode();
			if (errcode == ERRCODE1 || errcode == ERRCODE2 || errcode == ERRCODE3) {
				throw se;
			} else {
				conn.rollback();
			}
		} catch (Exception ee) {
			log.error("ErpChargeRateThread.writeDayTypeDB " + ee.toString());
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
			st = null;
			_dayType_vec = null;
		}
	}

	// write ERP ZONE information into i-transport operational database
	private void writeZoneDB() throws SQLException {
		Connection conn = null;
		String zoneInsert = "insert into dbo.ERP_ZONE (ZONE,ZONE_NAME) values (?,?)";
		String zoneTruncate = "truncate table dbo.ERP_ZONE REUSE STORAGE";
		PreparedStatement ps = null;
		StringTokenizer st = null;
		try {
			conn = DB_Connection.getConnection(CONN.OPE, false);
			ps = conn.prepareStatement(zoneTruncate);
			ps.executeUpdate();
			ps.close();
			ps = conn.prepareStatement(zoneInsert);
			for (int i = 0; i < _zone_vec.size(); i++) {
				st = new StringTokenizer(_zone_vec.elementAt(i), "|");
				ps.setString(1, st.nextToken());
				ps.setString(2, st.nextToken());
				ps.execute();
			}
			conn.commit();
			log.info("**** write erp zone at " + new Date(System.currentTimeMillis()).toString());
		} catch (SQLException se) {
			log.error("ErpChargeRateThread.writeZoneDB " + se.toString());
			int errcode = se.getErrorCode();
			if (errcode == ERRCODE1 || errcode == ERRCODE2 || errcode == ERRCODE3) {
				throw se;
			} else {
				conn.rollback();
			}
		} catch (Exception e) {
			log.error("ErpChargeRateThread.writeZoneDB " + e.toString());
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
			st = null;
			_zone_vec = null;
		}
	}

	// write ERP OSTN information into i-transport operational database
	private void writeOSTNDB() throws SQLException {
		Connection conn = null;
		String ostnInsert = "insert into dbo.ERP_OSTN (OSTN_ID,OSTN_LOC,ZONE) values (?,?,?)";
		String ostnTruncate = "truncate table dbo.ERP_OSTN REUSE STORAGE";
		PreparedStatement ps = null;
		StringTokenizer st = null;
		try {
			conn = DB_Connection.getConnection(CONN.OPE, false);
			ps = conn.prepareStatement(ostnTruncate);
			ps.executeUpdate();
			ps.close();
			ps = conn.prepareStatement(ostnInsert);
			for (int i = 0; i < _ostn_vec.size(); i++) {
				st = new StringTokenizer(_ostn_vec.elementAt(i), "|");
				ps.setInt(1, Integer.parseInt(st.nextToken()));
				ps.setString(2, st.nextToken());
				ps.setString(3, st.nextToken());
				ps.execute();
			}
			conn.commit();
			log.info("**** write erp ostn at " + new Date(System.currentTimeMillis()).toString());
		} catch (SQLException se) {
			log.error("ErpPastDataThread.writeOSTNDB " + se.toString());
			int errcode = se.getErrorCode();
			if (errcode == ERRCODE1 || errcode == ERRCODE2 || errcode == ERRCODE3) {
				throw se;
			} else {
				conn.rollback();
			}
		} catch (Exception e) {
			log.error("ErpChargeRateThread.writeOSTNDB: " + e.toString());
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
			st = null;
			_ostn_vec = null;
		}
	}

	// copy old rate into OLD_ERP_RATE table in i-transport operational database
	// write the new ERP rate into table ERP_RATE_TEMP of i-transport operational database
	private void writeRateDB() throws SQLException {
		Connection conn = null;
		String rateInsert = "insert into dbo.ERP_RATE_TEMP (ZONE,DAY_TYPE_ID,VCC,CHRG_AMT,START_TIME,END_TIME,EFF_START_DATE) values (?,?,?,?,?,?,?)";
		String rateTruncate = "truncate table dbo.ERP_RATE_TEMP REUSE STORAGE";
		PreparedStatement ps = null;
		StringTokenizer st = null;
		try {
			conn = DB_Connection.getConnection(CONN.OPE, false);

			// write the latest ERP rates into erp_rate table
			ps = conn.prepareStatement(rateTruncate);
			ps.executeUpdate();
			ps.close();
			ps = conn.prepareStatement(rateInsert);
			for (int i = 0; i < _rate_vec.size(); i++) {
				st = new StringTokenizer(_rate_vec.elementAt(i), "|");
				ps.setString(1, st.nextToken());
				ps.setInt(2, Integer.parseInt(st.nextToken()));
				ps.setInt(3, Integer.parseInt(st.nextToken()));
				ps.setFloat(4, Float.parseFloat(st.nextToken()));
				ps.setTimestamp(5, new Timestamp(Long.parseLong(st.nextToken())));
				ps.setTimestamp(6, new Timestamp(Long.parseLong(st.nextToken())));
				ps.setTimestamp(7, new Timestamp(Long.parseLong(st.nextToken())));
				ps.executeUpdate();
			}
			conn.commit();
			log.info("**** write erp rate at " + new Date(System.currentTimeMillis()).toString());
		} catch (SQLException se) {
			log.error("ErpChargeRateThread.writeRateD: " + se.toString());
			int errcode = se.getErrorCode();
			if (errcode == ERRCODE1 || errcode == ERRCODE2 || errcode == ERRCODE3) {
				throw se;
			} else {
				conn.rollback();
			}
		} catch (Exception e) {
			log.error("ErpChargeRateThread.writeRateDB " + e.toString());
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
			st = null;
			_rate_vec = null;
		}
	}

	// get ERP rate effective date from i-transport operational database
	private Timestamp getDBEFFDate() {
		Connection conn = null;
		String rateInsert = "select max(EFF_START_DATE) from dbo.ERP_RATE_TEMP";
		PreparedStatement ps = null;
		ResultSet rs = null;
		Timestamp ts = null;
		try {

			conn = DB_Connection.getConnection(CONN.OPE, false);

			ps = conn.prepareStatement(rateInsert);
			rs = ps.executeQuery();
			if (rs.next()) {
				ts = rs.getTimestamp(1);
			}
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getDBEFFDate " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return ts;
	}

	// get OSTN operation hour change date from i-transport operational database
	private Timestamp getDBOSTNChangeDate() {
		Connection conn = null;
		String rateInsert = "select max(SYS_TIME) from dbo.ERP_OP_HR";
		PreparedStatement ps = null;
		ResultSet rs = null;
		Timestamp ts = null;
		try {
			conn = DB_Connection.getConnection(CONN.OPE, false);
			ps = conn.prepareStatement(rateInsert);
			rs = ps.executeQuery();
			if (rs.next()) {
				ts = rs.getTimestamp(1);
			}
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getDBOSTNChangeDate " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return ts;
	}
	
	// get OSTN operation hour effective date from i-transport operational database
	private Timestamp getDBOSTNEffectiveStartDate() {
		Connection conn = null;
		String rateInsert = "select max(EFF_STR_DT) from dbo.ERP_OP_HR";
		PreparedStatement ps = null;
		ResultSet rs = null;
		Timestamp ts = null;
		try {
			conn = DB_Connection.getConnection(CONN.OPE, false);
			ps = conn.prepareStatement(rateInsert);
			rs = ps.executeQuery();
			if (rs.next()) {
				ts = rs.getTimestamp(1);
			}
		} catch (Exception e) {
			log.error("ErpChargeRateThread.getDBOSTNEffectiveStartDate " + e.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			DB_Connection.close(conn);
		}
		return ts;
	}

	/**
	 * check the ERP charge table against the operation hour table. If the time slots of ERP charge rate are located in
	 * the period of ERP operational hour, the ERP charge is valid, otherwise there will be no charge for the time slots.
	 * If there is no record in ERP operation hour for the ERP zone, then there will be no ERP charge for the ERP zone
	 */
	private void generateERPRate() {
		log.info("start ERP Rate Generation");
		Connection conn = null;
		String truncateTxt = "truncate table dbo.ERP_RATE";
		String insertTxt = "insert into dbo.ERP_RATE select * from dbo.ERP_RATE_TEMP";
		String checkTxt = "select ZONE,DAY_TYPE_ID from dbo.ERP_RATE_TEMP group by ZONE,DAY_TYPE_ID";
		String checkOPHrTxt = "select START_TIME,END_TIME,OP_CD from dbo.ERP_OP_HR where ZONE=? and DAY_TYPE_ID=?";
		String checkRateTimeTxt = "select START_TIME,END_TIME,VCC from dbo.ERP_RATE_TEMP where ZONE=? and DAY_TYPE_ID=? order by VCC,START_TIME,END_TIME";
		PreparedStatement ps = null, truncatePS = null, insertPS = null, checkPS = null, OPHrPS = null, RateTimePS = null, updatePS = null, updateEffDatePS = null, deleteRatePS = null;

		ResultSet checkRS = null, OPHrRS = null, RateTimeRS = null;
		String checkZone = null;
		int checkDayTypeID = 0;
		Vector<Timestamp> OPStartTime = null, OPEndTime = null;
		Vector<Integer> OPStatus = null;
		Timestamp startTime = null, endTime = null, tmpStartTime = null, tmpEndTime = null;
		int tmpStatus = 0;
		int vcc = 0;
		boolean updateFlag = true;

		try {
			// get database connection

			conn = DB_Connection.getConnection(CONN.OPE, false);

			// erp rates changed, copy erp_rate to old_erp_rate table
			// delete duplicated old erp rate if any
			ps = conn
					.prepareStatement("delete from dbo.OLD_ERP_RATE where EFF_START_DATE=(select max(EFF_START_DATE) from dbo.ERP_RATE)");
			ps.executeUpdate();
			ps.close();
			// keep old erp rate in the OLD_ERP_RATE table
			ps = conn
					.prepareStatement("insert into dbo.OLD_ERP_RATE(ZONE,DAY_TYPE_ID,VCC,CHRG_AMT,START_TIME,END_TIME,EFF_START_DATE) select * from dbo.ERP_RATE");
			ps.executeUpdate();
			ps.close();
			log.info("copy erp_rate to old_erp_rate table");
			String updateString = null;
//			if (_oldEFFDate.before(_oldOSTNChangeDate)) {
//				updateString = "update dbo.OLD_ERP_RATE set EFF_END_DATE=(select trunc(max(SYS_TIME)+0.5)-1 from dbo.ERP_OP_HR) where EFF_START_DATE=(select max(EFF_START_DATE) from dbo.ERP_RATE)";
//			} else {
//				updateString = "update dbo.OLD_ERP_RATE set EFF_END_DATE=(select trunc(max(EFF_START_DATE))-1 from dbo.ERP_RATE_TEMP) where EFF_START_DATE=(select max(EFF_START_DATE) from dbo.ERP_RATE)";
//			}
			if (_oldEFFDate.before(_oldOSTNEffectiveStartDate)) {
				updateString = "update dbo.OLD_ERP_RATE set EFF_END_DATE=(select trunc(max(SYS_TIME)+0.5)-1 from dbo.ERP_OP_HR) where EFF_START_DATE=(select max(EFF_START_DATE) from dbo.ERP_RATE)";
			} else {
				updateString = "update dbo.OLD_ERP_RATE set EFF_END_DATE=(select trunc(max(EFF_START_DATE))-1 from dbo.ERP_RATE_TEMP) where EFF_START_DATE=(select max(EFF_START_DATE) from dbo.ERP_RATE)";
			}
			ps = conn.prepareStatement(updateString);
			ps.executeUpdate();
			ps.close();
			log.info("update eff_end_date in old_erp_rate table");
			// delete old records in ERP_RATE table
			truncatePS = conn.prepareStatement(truncateTxt);
			truncatePS.executeUpdate();
			DB_Connection.close(truncatePS);
			log.info("delete old records in ERP_RATE table");
			// insert ERP rate from ERP_RATE_TEMP table to ERP_RATE table
			insertPS = conn.prepareStatement(insertTxt);
			insertPS.executeUpdate();
			DB_Connection.close(insertPS);
			log.info("insert ERP rate from ERP_RATE_TEMP table to ERP_RATE table");
			// get ZONE & day type ID from ERP_RATE_TEMP table
			checkPS = conn.prepareStatement(checkTxt);
			checkRS = checkPS.executeQuery();
			while (checkRS.next()) {
				checkZone = checkRS.getString(1);
				checkDayTypeID = checkRS.getInt(2);
				// get OSTN start time & end time from ERP_OP_HR table
				OPHrPS = conn.prepareStatement(checkOPHrTxt);
				OPHrPS.setString(1, checkZone);
				OPHrPS.setInt(2, checkDayTypeID);
				OPHrRS = OPHrPS.executeQuery();
				OPStartTime = new Vector<Timestamp>();
				OPEndTime = new Vector<Timestamp>();
				OPStatus = new Vector<Integer>();
				while (OPHrRS.next()) {
					// store OSTN start time & end time in vectors for the specified Zone & Day type ID
					OPStartTime.addElement(OPHrRS.getTimestamp(1));
					OPEndTime.addElement(OPHrRS.getTimestamp(2));
					OPStatus.addElement(OPHrRS.getInt(3));
				}
				if (OPStartTime.size() == 0) {// the specified zone and day type ID not in the operation hour table, set
												// charge rate to 0 (OSTN not in operation)
					updatePS = conn
							.prepareStatement("update dbo.ERP_RATE set CHRG_AMT=0.0 where ZONE=? and DAY_TYPE_ID=?");
					updatePS.setString(1, checkZone);
					updatePS.setInt(2, checkDayTypeID);
					updatePS.executeUpdate();
				} else {// the corresponding OSTN is operation, check it operation hour
					RateTimePS = conn.prepareStatement(checkRateTimeTxt);
					RateTimePS.setString(1, checkZone);
					RateTimePS.setInt(2, checkDayTypeID);
					RateTimeRS = RateTimePS.executeQuery();
					while (RateTimeRS.next()) {
						updateFlag = true;
						startTime = RateTimeRS.getTimestamp(1);
						endTime = RateTimeRS.getTimestamp(2);
						vcc = RateTimeRS.getInt(3);
						for (int i = 0; i < OPStartTime.size(); i++) {
							tmpStartTime = OPStartTime.elementAt(i);
							tmpEndTime = OPEndTime.elementAt(i);
							tmpStatus = OPStatus.elementAt(i);
							if ((startTime.equals(tmpStartTime) || startTime.after(tmpStartTime))
									&& (endTime.before(tmpEndTime) || endTime.equals(tmpEndTime))
									&& (tmpStatus == 1)) {
								updateFlag = false;
								break;
							}
						}
						if (updateFlag) {
							updatePS = conn
									.prepareStatement("update dbo.ERP_RATE set CHRG_AMT=0.0 where ZONE=? and DAY_TYPE_ID=? and VCC=? and START_TIME=? and END_TIME=?");
							updatePS.setString(1, checkZone);
							updatePS.setInt(2, checkDayTypeID);
							updatePS.setInt(3, vcc);
							updatePS.setTimestamp(4, startTime);
							updatePS.setTimestamp(5, endTime);
							updatePS.executeUpdate();
						}
					}
				}
			}
			//if (_OSTNOperationHourChanged && _oldEFFDate.before(_oldOSTNChangeDate)) {
			if (_OSTNOperationHourChanged && _oldEFFDate.before(_oldOSTNEffectiveStartDate)) {
				log.info("need to change effecitve date as operation hour changed");
//				updateEffDatePS = conn
//						.prepareStatement("update dbo.ERP_RATE set EFF_START_DATE=(select trunc(max(SYS_TIME)+0.5) from dbo.ERP_OP_HR)");
				updateEffDatePS = conn
						.prepareStatement("update dbo.ERP_RATE set EFF_START_DATE=(select trunc(max(EFF_STR_DT)+0.5) from dbo.ERP_OP_HR)");
				updateEffDatePS.executeUpdate();
			}
			// delete rates that are zera
			// deleteRatePS = conn.prepareStatement(deleteTxt);
			// deleteRatePS.executeUpdate();
			conn.commit();
			log.info("finish ERP Rate Generation");
		} catch (Exception e) {
			log.error("ErpChargeRateThread.generateERPRate ", e);
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(checkRS);
			DB_Connection.close(OPHrRS);
			DB_Connection.close(RateTimeRS);
			DB_Connection.close(checkPS);
			DB_Connection.close(OPHrPS);
			DB_Connection.close(RateTimePS);
			DB_Connection.close(insertPS);
			DB_Connection.close(truncatePS);
			DB_Connection.close(updatePS);
			DB_Connection.close(updateEffDatePS);
			DB_Connection.close(deleteRatePS);
			DB_Connection.close(conn);
		}
	}
}