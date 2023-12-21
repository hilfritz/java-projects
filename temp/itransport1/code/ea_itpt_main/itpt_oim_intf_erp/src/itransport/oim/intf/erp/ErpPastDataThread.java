package itransport.oim.intf.erp;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies</p>
 * @author Wang Dongyun
 * @version 1.0
 */

import itransport.utils.DB_Connection;
import itransport.utils.DB_Connection.CONN;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.log4j.Logger;

public class ErpPastDataThread implements Runnable {
	private static Logger log = Logger.getLogger(ErpPastDataThread.class);

	/** ERP Interface run time period for saturday */
	boolean _t_sat_run;

	/** ERP Interface run time period for sunday */
	boolean _t_sun_run;

	boolean _t_holiday_run;

	/** getting time of past data -- at 2:00 am */
	int _t_run_time;

	/** store property file name */
	Vector<String> _classCount_vec = new Vector<String>();// store ERP class count

	private int _motor_count = 0, _car_count = 0, _taxi_count = 0, _lgv_count = 0;
	private int _hgv_count = 0, _bus_count = 0, _vhgv_count = 0;

	private static final int ERRCODE1 = 25402;
	private static final int ERRCODE2 = 25405;
	private static final int ERRCODE3 = 25408;

//	public static void main(String[] argv) {
//		ErpPastDataThread pdt = new ErpPastDataThread();
//		int m_run_time = Integer.parseInt(argv[0]);
//		pdt.putParameter("data/erp.properties", m_run_time, false, false, false);
//		pdt.start();
//	}

	/**
	 * the starting point of the application get the static gantry information (gantry id and location) and display on
	 * screen synchronize the time, one minute later than txtime get the dynamic gantry inforamtion (transaction time,
	 * gantry id ,count and speed) every 5 minutes and push them to datafusion module via Corba (using Timer class)
	 * 
	 * @param String
	 *            args[0] the file name storing connection parameters
	 **/
	public ErpPastDataThread() {
	}

	public void putParameter(String filename, int run_time, boolean sat_run, boolean sun_run, boolean holiday_run) {
		// _t_dbcon = new DBConnect(filename);
		// _t_file_name = filename;
		log.info("Thread:file name is " + filename);
		_t_run_time = run_time;
		log.info("Thread:will get the pass data at " + _t_run_time);
		_t_sat_run = sat_run;
		if (_t_sat_run)
			log.info("Thread:ERP saturday is running");
		else
			log.info("Thread:ERP saturday is not running");
		_t_sun_run = sun_run;
		if (_t_sun_run)
			log.info("Thread:ERP sunday is running");
		else
			log.info("Thread:ERP sunday is not running");
		_t_holiday_run = holiday_run;
		if (_t_holiday_run)
			log.info("Thread:ERP holiday is running");
		else
			log.info("Thread:ERP holiday is not running");
	}

	/** starts this thread */
	public void start() {
		Thread t = new Thread(this);
		t.start();
	}

	/** process the messages */
	@Override
	public void run() {
		boolean m_run, sleep_flag = true;
		Calendar cal = null, last_day = null;
		int m_hour, m_min;

		while (true) {
			// wait till the proper running time
			try {
				sleep_flag = true;
				while (sleep_flag) {
					try {
						Thread.sleep(30000); // sleep halp a minutes
					} catch (Exception timeout) {
					}
					cal = Calendar.getInstance();
					m_hour = cal.get(Calendar.HOUR_OF_DAY);
					m_min = cal.get(Calendar.MINUTE);
					if ((m_hour * 100 + m_min) == _t_run_time) {
						sleep_flag = false;
					}
					cal = null;
				}
				log.info("ErpPastDataThread wake up at " + new Date().toString());
				// check the yesterday's time to see if it's in the running period
				last_day = Calendar.getInstance();
				last_day.add(Calendar.DATE, -1);
				if (Holidays.isHoliday(last_day.getTime().getTime())) {
					m_run = _t_holiday_run;
				} else if (last_day.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
					m_run = _t_sat_run;
				} else if (last_day.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
					m_run = _t_sun_run;
				} else { // weekdays
					m_run = true;
				}
				if (m_run) // ERP is in operation yesterday, get the count by vehicle class
				{
					log.info("get ERP Past Data");
					getPastData();
					writeToDB();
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

	/**
	 * get vehicle count by classification for yesterday
	 */
	private void getPastData() {
		long startTime = new Date().getTime();
		try {
			getERPClassCount();
			long endTime = new Date().getTime();
			log.info("get past data from ERP took " + (endTime - startTime) / 1000 + " seconds");
		} catch (Exception e) {
			log.error("ErpPastDataThread.getPastData " + e.toString());
		}
	}

	// get ERP count from ERP system
	private void getERPClassCount() {
		Connection erpCon = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		long txtime = -1;
		int osid = -1;

		SimpleDateFormat simpleDate = new SimpleDateFormat("yyyyMMdd HHmmss");
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		String end_date = simpleDate.format(cal.getTime());
		cal.add(Calendar.DAY_OF_MONTH, -1);
		String start_date = simpleDate.format(cal.getTime());

		String queryInfo = "select txtime,osid,veh_chrg_cls,tx_count from mis_histtrfrep where txtime>=to_date('"
				+ start_date + "','YYYYMMDD HH24MISS') and txtime<to_date('" + end_date
				+ "','YYYYMMDD HH24MISS') order by txtime,osid";
		log.info("Thread:" + queryInfo);
		_classCount_vec = new Vector<String>();
		try {
			Integer link_id;
			long mtime;
			int mosid, mcls, mcount;
			erpCon = ERPDB_Connection.getConnection();
			if (erpCon != null) {
				ps = erpCon.prepareStatement(queryInfo);
				rs = ps.executeQuery();
				while (rs.next()) {
					mtime = rs.getTimestamp(1).getTime();
					mosid = rs.getInt(2);
					mcls = rs.getInt(3);
					mcount = rs.getInt(4);
					if (txtime == -1 & osid == -1) { // first record
						txtime = mtime;
						osid = mosid;
					}
					if (mtime == txtime) { // same time
						if (mosid == osid) { // same osid
							calCount(mcls, mcount);
						} else { // changed osid
							link_id = ERPInterface._table.get(new Integer(osid));
							if (link_id != null) {
								// log.info("" + osid + "|" + link_id.intValue() + "|" + txtime + "|" + _motor_count +
								// "|" +
								// _car_count + "|" + _taxi_count + "|" + _lgv_count + "|" + _hgv_count + "|" +
								// _bus_count + "|" + _vhgv_count);
								_classCount_vec.add("" + link_id.intValue() + "|" + txtime + "|" + _motor_count + "|"
										+ _car_count + "|" + _taxi_count + "|" + _lgv_count + "|" + _hgv_count + "|"
										+ _bus_count + "|" + _vhgv_count);
							}
							osid = mosid;
							_motor_count = 0;
							_car_count = 0;
							_taxi_count = 0;
							_lgv_count = 0;
							_hgv_count = 0;
							_bus_count = 0;
							_vhgv_count = 0;
							calCount(mcls, mcount);
						}
					} else { // time changed
						link_id = ERPInterface._table.get(new Integer(osid));
						if (link_id != null) {
							// log.info("" + osid + "|" + link_id.intValue() + "|" + txtime + "|" + _motor_count + "|" +
							// _car_count + "|" + _taxi_count + "|" + _lgv_count + "|" + _hgv_count + "|" +
							// _bus_count + "|" + _vhgv_count);
							_classCount_vec.add("" + link_id.intValue() + "|" + txtime + "|" + _motor_count + "|"
									+ _car_count + "|" + _taxi_count + "|" + _lgv_count + "|" + _hgv_count + "|"
									+ _bus_count + "|" + _vhgv_count);
						}
						txtime = mtime;
						osid = mosid;
						_motor_count = 0;
						_car_count = 0;
						_taxi_count = 0;
						_lgv_count = 0;
						_hgv_count = 0;
						_bus_count = 0;
						_vhgv_count = 0;
						calCount(mcls, mcount);
					}
				}
				// write the last record
				link_id = ERPInterface._table.get(new Integer(osid));
				if (link_id != null) {
					// log.info("" + osid + "|" + link_id.intValue() + "|" + txtime + "|" + _motor_count + "|" +
					// _car_count + "|" + _taxi_count + "|" + _lgv_count + "|" + _hgv_count + "|" +
					// _bus_count + "|" + _vhgv_count);
					_classCount_vec.add("" + link_id.intValue() + "|" + txtime + "|" + _motor_count + "|" + _car_count
							+ "|" + _taxi_count + "|" + _lgv_count + "|" + _hgv_count + "|" + _bus_count + "|"
							+ _vhgv_count);
				}
			}
			log.info(_classCount_vec.size() + " records got from ERP for the past count"); // added by Wang Dongyun on
																							// 22/04/2005
		} catch (Exception ex) {
			log.error("ErpPastDataThread.getERPClassCount " + ex.toString());
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(ps);
			ERPDB_Connection.close(erpCon);
		}
	}

	// write ERP count to i-transport historical DB
	private void writeToDB() {
		try {
			writeClassCount();
		} catch (SQLException e) {
			try {
				writeClassCount();
			} catch (SQLException se) {
				log.error("ErpPastDataThread.writeToDB " + se.toString());
			}
		}
	}

	// write ERP count into i-transport historical database
	private void writeClassCount() throws SQLException {
		Connection conn = null;
		String VCCInsert = "insert into dbo.HIST_ERP_COUNT (LINK_ID,DATE_TIME,MOTOR_COUNT,CAR_COUNT,"
				+ "TAXI_COUNT,LGV_COUNT,HGV_COUNT,BUS_COUNT,VHGV_COUNT) values (?,?,?,?,?,?,?,?,?)";
		PreparedStatement ps = null;
		StringTokenizer st = null;
		try {
			conn = DB_Connection.getConnection(CONN.HIST, false);
			ps = conn.prepareStatement(VCCInsert);
			for (int i = 0; i < _classCount_vec.size(); i++) {
				st = new StringTokenizer(_classCount_vec.elementAt(i), "|");
				ps.setInt(1, Integer.parseInt(st.nextToken()));
				ps.setTimestamp(2, new Timestamp(Long.parseLong(st.nextToken())));
				ps.setInt(3, Integer.parseInt(st.nextToken()));
				ps.setInt(4, Integer.parseInt(st.nextToken()));
				ps.setInt(5, Integer.parseInt(st.nextToken()));
				ps.setInt(6, Integer.parseInt(st.nextToken()));
				ps.setInt(7, Integer.parseInt(st.nextToken()));
				ps.setInt(8, Integer.parseInt(st.nextToken()));
				ps.setInt(9, Integer.parseInt(st.nextToken()));
				ps.executeUpdate();
			}
			conn.commit();
			log.info("**** write hist erp count(" + _classCount_vec.size() + ") at "
					+ new Date(System.currentTimeMillis()).toString());
		} catch (SQLException se) {
			log.error("ErpPastDataThread.writeClassCount " + se.toString());
			int errcode = se.getErrorCode();
			if (errcode == ERRCODE1 || errcode == ERRCODE2 || errcode == ERRCODE3) {
				throw se;
			} else {
				conn.rollback();
			}
		} catch (Exception e) {
			log.error("ErpPastDataThread.writeClassCount " + e.toString());
		} finally {
			DB_Connection.close(ps);
			DB_Connection.close(conn);
			st = null;
			_classCount_vec = null;
		}
	}

	// calculate trffic count by vehicle classification
	private void calCount(int vehClass, int mcount) {
		switch (vehClass) {
		case 1:
		case 3:
		case 71:
		case 72:
		case 73:
		case 74:
		case 75:
		case 76:
		case 77:
		case 101:
		case 107:
			_motor_count += mcount;
			break;
		case 2:
		case 4:
		case 102:
		case 103:
		case 106:
		case 108:
		case 109:
			_car_count += mcount;
			break;
		case 105:
			_taxi_count += mcount;
			break;
		case 104:
			_lgv_count += mcount;
			break;
		case 151:
		case 152:
			_hgv_count += mcount;
			break;
		case 153:
		case 154:
		case 155:
		case 156:
		case 203:
		case 204:
		case 205:
		case 206:
		case 161:
		case 162:
		case 163:
		case 211:
		case 212:
		case 213:
			_bus_count += mcount;
			break;
		case 201:
		case 202:
			_vhgv_count += mcount;
			break;
		default:
			break;
		}
	}
}