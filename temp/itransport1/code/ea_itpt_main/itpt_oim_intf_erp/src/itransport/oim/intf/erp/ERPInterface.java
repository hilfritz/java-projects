/**
 * @File name ErpLink.java
 * @Project name TI-HUB
 * This class gets the gantry static information, and dynamic information (traffic report)
 * from ERP system every 5 minutes. The result are returned as Vecotrs and push
 * them to datafusion module. It will connect/disconnect before/after every retrieval of data from ERP
 * @Author Wang Dong Yun
 * ******************************************************
 * V6.2: Take gentry operation hour as consideration
 *       to get the correct ERP charge rate
 * ******************************************************
 */

package itransport.oim.intf.erp;

import itransport.ERPTrafficMeasure;
import itransport.oim.erp.corba.ERP_OIE_Interface;
import itransport.utils.DB_Connection;
import itransport.utils.DB_Connection.CONN;
import itransport.utils.PropertiesUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.Properties;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Vector;

import org.apache.log4j.Logger;

public class ERPInterface {
	private static Logger log = Logger.getLogger(ERPInterface.class);

	/** hashtable to store ERP OSID mapping to LINK ID */
	protected static Hashtable<Integer, Integer> _table = null;
	// ERP system database parameters
	protected static String _ERPurl;
	protected static String _ERPusername;
	protected static String _ERPpasswd;
	// i-transport operational database parameters
	protected static String _url_Ope;
	protected static String _userName;
	protected static String _passWord;
	// i-transport historical database parameters
	protected static String _url_His;
	protected static String _userName_His;
	protected static String _passWord_His;
	protected static ERP_OIE_Interface _intf = null;
	// protected static boolean _dataStatus = false;
	protected static boolean _dataStatus = true;

	/**
	 * ERP Interface run time period (using 24 hours format) for weekdays If this interface should be run from 7:00 in
	 * the morning to 8:30 in the evening, from_time_ = 600, to_time_ = 2030
	 */
	private static int _from_time = 0;
	private static int _to_time = 0;

	/** ERP Interface run time period for saturday */
	private static boolean _sat_run;
	private static int _sat_from_time;
	private static int _sat_to_time;

	/** ERP Interface run time period for sunday */
	private static boolean _sun_run;
	private static int _sun_from_time;
	private static int _sun_to_time;

	/** ERP Interface run time period for public holidays */
	private static boolean _holiday_run;
	private static int _holiday_from_time;
	private static int _holiday_to_time;

	private static boolean _m_run;
	private static int _early_from_time, _m_from_time, _m_to_time;

	private static int _pastdata_run_time;

	/** timer */
	private Timer _timer = null;

	final int TIME_INTERVAL = 5; // the time interval is 5 minutes in minute
	final int START_DELAY = 1; // one minute later

	// for gentry operation hour
	private static int _time_of_get_rate;

	// for retriving traffic data only for operation hour
	private static int todayFlag = 1; // 1: weekday, 2: saturday, 3: sunday, 4: public holiday

	/**
	 * the starting point of the application every 5 minutes and push them to datafusion module via Corba (using Timer
	 * class)
	 * 
	 * @param String
	 *            args[0] the file name storing connection parameters
	 **/
	public static void main(String args[]) {
		if (args.length < 2) {
			System.err.println("Usage Error");
			System.err.println("Usage: java itransport.oim.erpintf.ErpLink erp_property_fname oiengine_property_fname");
			System.exit(1);
		}

		// set Singapore time zone
		SimpleTimeZone stz = new SimpleTimeZone(28800000, "SGT");
		TimeZone.setDefault(stz);

		// get connection parameters and do initialization
		ERPInterface erp_link = new ERPInterface(args);

		// start another thread that will get ERP past data from ERP system
		ErpPastDataThread pdt = new ErpPastDataThread();
		pdt.putParameter(args[0], _pastdata_run_time, _sat_run, _sun_run, _holiday_run);
		pdt.start();
		// start another thread that will get ERP rate and ERP gantry operation hour from ERP system
		ErpChargeRateThread crt = new ErpChargeRateThread();
		crt.putParameter(_time_of_get_rate);
		crt.start();

		// reload ERP mapping table every mid-night if the ERP mapping table changed
		Calendar cal = Calendar.getInstance();
		// long curr = cal.getTime().getTime();
		cal.add(Calendar.DAY_OF_MONTH, 1);
		cal.set(Calendar.HOUR_OF_DAY, 0);
		cal.set(Calendar.MINUTE, 0);
		cal.set(Calendar.SECOND, 0);
		log.info("MappingUpdateThread will start at " + cal.getTime().toString());
		// long next = cal.getTime().getTime();
		new MappingUpdateThread().startTimer((int) (cal.getTime().getTime() - System.currentTimeMillis()));
		// get current ERP traffic data
		boolean run_flag = true, sleep_flag = true;
		while (run_flag) {
			// check the current time to see if it's in the running period
			cal = Calendar.getInstance();
			int current_time = (cal.get(Calendar.HOUR_OF_DAY)) * 100 + cal.get(Calendar.MINUTE);
			// long curr_milli = System.currentTimeMillis();//cal.getTime()).getTime();
			log.info("the current time is " + current_time);

			// check if the ERP is in operation currently, and record the ERP operation hours
			if (Holidays.isHoliday(System.currentTimeMillis())) {
				_m_run = _holiday_run;
				_m_from_time = _holiday_from_time;
				_m_to_time = _holiday_to_time;
				todayFlag = 4;
			} else if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
				_m_run = _sat_run;
				_m_from_time = _sat_from_time;
				_m_to_time = _sat_to_time;
				todayFlag = 2;
			} else if (cal.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
				_m_run = _sun_run;
				_m_from_time = _sun_from_time;
				_m_to_time = _sun_to_time;
				todayFlag = 3;
			} else // weekdays
			{
				_m_run = true;
				_m_from_time = _from_time;
				_m_to_time = _to_time;
				todayFlag = 1;
			}

			// calculate sleep time
			if (_m_run) {
				if (current_time < _m_from_time) // ERP is not in operation now. Sleep till start time
				{
					// cal.set(Calendar.HOUR_OF_DAY,_m_from_time / 100);
					// cal.set(Calendar.MINUTE,_m_from_time % 100);
					// cal.set(Calendar.SECOND,0);
					// sleep_milli = (cal.getTime()).getTime() - System.currentTimeMillis();
					sleep_flag = true;
					while (sleep_flag) {
						try {
							Thread.sleep(30000); // sleep halp a minutes
						} catch (Exception timeout) {
						}
						cal = Calendar.getInstance();
						if ((cal.get(Calendar.HOUR_OF_DAY) * 100 + cal.get(Calendar.MINUTE)) == _m_from_time) {
							sleep_flag = false;
						}
					}
					log.info("main thread wake up at" + new Date().toString());
					// log.info("main thread wake up at" + new Date().toString());
				} else {
					if (current_time > _m_to_time) // ERP is not in operation now. Sleep till start time of next day
					{
						// cal.add(Calendar.DAY_OF_MONTH,1);
						// cal.set(Calendar.HOUR_OF_DAY,_early_from_time / 100);
						// cal.set(Calendar.MINUTE,_early_from_time % 100);
						// cal.set(Calendar.SECOND,0);
						// sleep_milli = (cal.getTime()).getTime() - System.currentTimeMillis();
						sleep_flag = true;
						while (sleep_flag) {
							try {
								Thread.sleep(30000); // sleep halp a minutes
							} catch (Exception timeout) {
							}
							cal = Calendar.getInstance();
							if ((cal.get(Calendar.HOUR_OF_DAY) * 100 + cal.get(Calendar.MINUTE)) == _early_from_time) {
								sleep_flag = false;
							}
						}
						log.info("main thread wake up at" + new Date().toString()); // added by Wang Dongyun on
																					// 22/04/2005
						// log.info("main thread wake up at" + new Date().toString());
					}
				}
			} else {// ERP is not in operation today. Sleep till start time of next day
					// cal.add(Calendar.DATE,1);
					// cal.set(Calendar.HOUR_OF_DAY,_early_from_time / 100);
					// cal.set(Calendar.MINUTE,_early_from_time % 100);
					// cal.set(Calendar.SECOND,0);
					// sleep_milli = (cal.getTime()).getTime() - System.currentTimeMillis();
				sleep_flag = true;
				while (sleep_flag) {
					try {
						Thread.sleep(30000); // sleep halp a minutes
					} catch (Exception timeout) {
					}
					cal = Calendar.getInstance();
					if ((cal.get(Calendar.HOUR_OF_DAY) * 100 + cal.get(Calendar.MINUTE)) == _early_from_time) {
						sleep_flag = false;
					}
				}
				log.info("main thread wake up at" + new Date().toString()); // added by Wang Dongyun on 22/04/2005
				// log.info("main thread wake up at" + new Date().toString());
			}
			// sleep for the necessary time period
			// if (sleep_milli > 0)
			// {
			// log.info("main thread need to sleep till "+cal.getTime().toString());
			// try
			// {
			// log.info("main thread sleeping .... at" + new Date().toString());
			// Thread.sleep(sleep_milli);
			// log.info("main thread wake up at" + new Date().toString());
			// continue;
			// }
			// catch(Exception ie)
			// {
			// ErpLink._errorLog.write("ErpLink.main "+ie.toString());
			// ie.printStackTrace();
			// }
			// }
			log.info("start running this interface");
			// get gantry dynamic information every TIME_INTERVAL and push it to DEM for fusion
			log.info("Synchronize...");
			erp_link.getDynamicInfo();
			// Sleep till the start time of next day
			cal = Calendar.getInstance();
			sleep_flag = true;
			while (sleep_flag) {
				try {
					Thread.sleep(30000); // sleep halp a minutes
				} catch (Exception timeout) {
				}
				cal = Calendar.getInstance();
				if ((cal.get(Calendar.HOUR_OF_DAY) * 100 + cal.get(Calendar.MINUTE)) == _early_from_time) {
					sleep_flag = false;
				}
			}
			// curr_milli =cal.getTime().getTime();
			// cal.add(Calendar.DAY_OF_MONTH,1);
			// cal.set(Calendar.HOUR_OF_DAY,_early_from_time / 100);
			// cal.set(Calendar.MINUTE,_early_from_time % 100);
			// cal.set(Calendar.SECOND,0);
			// log.info("main thread will sleep again till "+cal.getTime().toString());
			// sleep_milli = (cal.getTime()).getTime() - System.currentTimeMillis();
			// try
			// {
			// log.info("main thread sleeping again... at "+new Date().toString());
			// Thread.sleep(sleep_milli);
			// log.info("main thread wake up again at "+ new Date().toString());
			// }
			// catch(Exception se)
			// {
			// ErpLink._errorLog.write("ErpLink.ErpLink "+se.toString());
			// se.printStackTrace();
			// }
			log.info("main thread wake up again at" + new Date().toString()); // added by Wang Dongyun on 22/04/2005
			// log.info("main thread wake up again at" + new Date().toString());
		}
	}

	/**
	 * the constructor,get the connection parameters and set the local time zone. get the ERP link mappig and store it
	 * in a hashtable.
	 * 
	 * @param String
	 *            [] args storing the property file name (erp and oiengine)
	 **/
	public ERPInterface(String[] args) {
		// _dbcon = new DBConnect(args[0]);
		try {
			Properties pp = new Properties();
			PropertiesUtil.initApplicationProperties(args[0], pp);

			_ERPurl = pp.getProperty("url");
			_ERPusername = pp.getProperty("username");
			_ERPpasswd = pp.getProperty("password");
			JCU mjcu = new JCU();
			_ERPpasswd = mjcu.decrypt(_ERPpasswd);

			_url_Ope = pp.getProperty("url_itDB");
			_userName = pp.getProperty("username_itDB");
			_passWord = pp.getProperty("password_itDB");
			_passWord = mjcu.decrypt(_passWord);

			_url_His = pp.getProperty("url_His_itDB");
			_userName_His = pp.getProperty("username_His_itDB");
			_passWord_His = pp.getProperty("password_His_itDB");
			_passWord_His = mjcu.decrypt(_passWord_His);

			// Init DB Access
			DB_Connection.initPool(DB_Connection.CONN.OPE, ERPInterface._url_Ope, ERPInterface._userName,
					ERPInterface._passWord, 5);

			DB_Connection.initPool(DB_Connection.CONN.HIST, ERPInterface._url_His, ERPInterface._userName_His,
					ERPInterface._passWord_His, 5);

		} catch (Exception e) {
			log.error("ErpLink.ErpLink ", e);
			System.exit(1);
		}

		createHashtable();
		new ERPCorbaClientThread().start();
		readPropFile(args[0]);
	}

	protected static void createHashtable() {

		ResultSet rs = null;
		Connection conn = null;
		Statement st = null;
		String query1 = "select OS_ID,LINK_ID from dbo.ERP_LINK_MAPPING";

		try {

			conn = DB_Connection.getConnection(CONN.OPE, false);

			st = conn.createStatement();
			rs = st.executeQuery(query1);
			// synchronized (_table)
			// {
			_table = new Hashtable<Integer, Integer>();
			while (rs.next()) {
				_table.put(new Integer(rs.getInt(1)), new Integer(rs.getInt(2)));
			}
			// }
		} catch (Exception e) {
			log.error("ErpLink.createHashtable ", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	/**
	 * read the property file
	 * 
	 * @param String
	 *            file_name property file name
	 */
	private void readPropFile(String file_name) {
		try {
			Properties pp = PropertiesUtil.getApplicationProperties();

			// commented by Wang Dongyun , this time slot will get from operation hour table
			_from_time = Integer.parseInt(pp.getProperty("from_time"));
			_to_time = Integer.parseInt(pp.getProperty("to_time"));
			// end commented
			_pastdata_run_time = Integer.parseInt(pp.getProperty("pastdata_run_time"));

			String str = pp.getProperty("sat");
			str = (str.substring(0, 1)).toUpperCase();
			if ((str.equals("Y")) || (str.equals("T"))) {
				_sat_run = true;
				log.info("ERP Gantry in operation on saturday");
			} else {
				_sat_run = false;
				log.info("ERP Gantry no operation on saturday");
			}
			_sat_from_time = Integer.parseInt(pp.getProperty("sat_from_time"));
			_sat_to_time = Integer.parseInt(pp.getProperty("sat_to_time"));

			str = pp.getProperty("sun");
			str = (str.substring(0, 1)).toUpperCase();
			if ((str.equals("Y")) || (str.equals("T"))) {
				_sun_run = true;
				log.info("ERP Gantry in operation on sunday");
			} else {
				_sun_run = false;
				log.info("ERP Gantry no operation on sunday");
			}
			_sun_from_time = Integer.parseInt(pp.getProperty("sun_from_time"));
			_sun_to_time = Integer.parseInt(pp.getProperty("sun_to_time"));

			str = pp.getProperty("holiday");
			str = (str.substring(0, 1)).toUpperCase();
			if ((str.equals("Y")) || (str.equals("T"))) {
				_holiday_run = true;
				log.info("ERP Gantry in operation on public holidays");
			} else {
				_holiday_run = false;
				log.info("ERP Gantry no operation on public holidays");
			}
			_holiday_from_time = Integer.parseInt(pp.getProperty("holiday_from_time"));
			_holiday_to_time = Integer.parseInt(pp.getProperty("holiday_to_time"));
			_early_from_time = _from_time;
			if (_early_from_time > _sat_from_time) {
				_early_from_time = _sat_from_time;
			}
			if (_early_from_time > _sun_from_time) {
				_early_from_time = _sun_from_time;
			}
			if (_early_from_time > _holiday_from_time) {
				_early_from_time = _holiday_from_time;
			}
			// added by Wang Dongyun on 13/09/2006 for gantry operation hour
			// _day_of_get_rate = Integer.parseInt(pp.getProperty("DAY_OF_GET_RATE"));
			_time_of_get_rate = Integer.parseInt(pp.getProperty("TIME_OF_GET_RATE"));
		} catch (Exception e) {
			log.error("ErpLink.readPropFile ", e);
			System.exit(1);
		}
	}

	/**
	 * get gantry dynamic information every TIME_INTERVAL minutes
	 */
	private void getDynamicInfo() {
		_timer = new java.util.Timer();
		_timer.schedule(new getTrafficInfoJob(), Converter.synchro(TIME_INTERVAL, START_DELAY),
				TIME_INTERVAL * 60 * 1000);
	}

	class getTrafficInfoJob extends TimerTask {
		String query = null;

		public getTrafficInfoJob() {
		}

		@Override
		public void run() {
			try {
				getTrafficInfo();
			} catch (SQLException e) {
				log.error(e);
			}
		}

		public void getTrafficInfo() throws SQLException {
			Date dt_curr;
			Date dt_delay;
			long start_time;
			long end_time;

			Calendar cal = Calendar.getInstance();
			// cal.add(Calendar.MINUTE,-START_DELAY);
			cal.set(Calendar.SECOND, 0);
			dt_curr = cal.getTime();
			cal.add(Calendar.MINUTE, -TIME_INTERVAL);
			dt_delay = cal.getTime();
			SimpleDateFormat simpleDate = new SimpleDateFormat("yyyyMMdd HHmmss");
			String currTime_ = simpleDate.format(dt_curr);
			String delayTime_ = simpleDate.format(dt_delay);
			String queryInfo = "select txtime,osid,tx_count,ave_speed,occupancy from trfrep where txtime > to_date('"
					+ delayTime_ + "', 'YYYYMMDD HH24MISS') and txtime <= to_date('" + currTime_
					+ "', 'YYYYMMDD HH24MISS')";
			// String queryInfo = "select txtime,osid,tx_count,ave_speed,occupancy from trfrep where txtime > to_date('"
			// + "20030923 094600" + "', 'YYYYMMDD HH24MISS') and txtime <= to_date('" + "20030923 095100" +
			// "', 'YYYYMMDD HH24MISS')";
			log.info(queryInfo);
			start_time = (new Date()).getTime();
			// get ERP traffic data
			Vector<ERPTrafficMeasure> gantry_rec = getGantryInfo(queryInfo);
			ERPTrafficMeasure mm;
			for (int i = 0; i < gantry_rec.size(); i++) {
				mm = gantry_rec.elementAt(i);
				log.info(new Date(mm.dateTime).toString() + "," + mm.LinkID + "," + mm.AverageSpeed + "," + mm.Volume
						+ "," + mm.Occupancy);
			}
			mm = null;
			end_time = (new Date()).getTime();
			log.info("the time used for retrieving data is " + (end_time - start_time) + " milliseconds");
			Runtime rt = Runtime.getRuntime();
			log.info("current total memory is " + rt.totalMemory() + " free memory is " + rt.freeMemory());
			// send data to DEM
			try {
				if (gantry_rec.isEmpty()) {
					// _dataStatus = false;
					log.info("There is no data received from ERP this time");
					// log.info("There is no data received from ERP this time");
					log.info("");
				} else {
					ERPTrafficMeasure[] measure = gantry_rec.toArray(new ERPTrafficMeasure[0]);
					start_time = (new Date()).getTime();
					log.info("ERPO_Traffic_Measure start, size=" + measure.length);
					_intf.ERPO_Traffic_Measure(measure);
					log.info("ERPO_Traffic_Measure end");
					// _dataStatus = true;
					end_time = (new Date()).getTime();
					log.info("the time used for sending data to OI Engine is " + (end_time - start_time)
							+ " milliseconds");
					measure = null;
				}
			} catch (Exception ex) {
				_dataStatus = false;
				log.error("ErpLink.getTrafficInfo " + ex.toString());
				// ex.printStackTrace();
			}
			gantry_rec = null;
			// check if the current time is within the ERP operation hours
			cal = Calendar.getInstance();
			int curr_time = (cal.get(Calendar.HOUR_OF_DAY)) * 100 + cal.get(Calendar.MINUTE);
			if ((curr_time < _m_from_time) || (curr_time > _m_to_time)) {
				log.info("timer stop at " + new Date().toString());
				_timer.cancel();
				this.cancel();
				return;
			}
		}

		/**
		 * get the dynamic gantry information every 5 minutes.
		 * 
		 * @param String
		 *            query the query string which will be excuted.
		 * @throws SQLException
		 */
		public Vector<ERPTrafficMeasure> getGantryInfo(String query) throws SQLException {
			Connection erpCon = null;
			Connection conn = null;
			PreparedStatement ps = null;
			Vector<ERPTrafficMeasure> temp_info = new Vector<ERPTrafficMeasure>();
			ResultSet rsinfo = null;
			Integer mID = null, mLink = null;

			try {
				erpCon = ERPDB_Connection.getConnection();
				if (erpCon == null) {
					_dataStatus = false;
					return temp_info;
				}
				_dataStatus = true;

				conn = DB_Connection.getConnection(CONN.OPE, false);

				ps = erpCon.prepareStatement(query);
				rsinfo = ps.executeQuery();
				while (rsinfo.next()) {
					mID = new Integer(rsinfo.getInt(2));
					if (checkGantryInOperation(conn, mID.intValue(), rsinfo.getTimestamp(1), todayFlag)) {
						// synchronized (_table)
						// {
						mLink = _table.get(mID);
						// }
						if (mLink != null) {
							// change count unit from vehicle/5 minutes to vehicle/hour
							// convert the speed from cm/s to km/hr
							temp_info.add(new ERPTrafficMeasure(rsinfo.getTimestamp(1).getTime(), mLink.intValue(),
									(int) (rsinfo.getInt(4) * 0.036), rsinfo.getInt(3) * 12, rsinfo.getInt(5)));
						}
					}
				}
				// rsinfo.close();
			} catch (Exception e) {
				log.error("ErpLink.getGantryInfo ", e);
				// e.printStackTrace();
			} finally {
				DB_Connection.close(rsinfo);
				DB_Connection.close(ps);
				ERPDB_Connection.close(erpCon);
				DB_Connection.close(conn);
			}
			return temp_info;
		}

		private boolean checkGantryInOperation(Connection mconn, int gantryID, Timestamp ts, int mdayFlag) {
			// Connection conn = null;
			PreparedStatement ps = null;
			ResultSet rs = null;
			Calendar calGantry = null, calStart, calEnd = null;
			String mQ = "select START_TIME,END_TIME from dbo.ERP_OSTN a, dbo.ERP_OP_HR b " + "where b.DAY_TYPE_ID="
					+ mdayFlag + " and a.OSTN_ID=" + gantryID
					+ " and a.ZONE=b.ZONE and a.ZONE not like 'TG%' and a.ZONE not like 'TZ%'";
			boolean flag = false;

			try {
				calGantry = Calendar.getInstance();
				calGantry.setTime(new Date(ts.getTime()));
				ps = mconn.prepareStatement(mQ);
				rs = ps.executeQuery();
				while (rs.next()) {
					calStart = Calendar.getInstance();
					calStart.setTime(new Date(rs.getTimestamp(1).getTime()));
					log.debug("" + calStart.get(Calendar.YEAR) + "-" + calStart.get(Calendar.MONTH) + "-"
							+ calStart.get(Calendar.DAY_OF_MONTH) + " " + calStart.get(Calendar.HOUR_OF_DAY) + ":"
							+ calStart.get(Calendar.MINUTE));
					calEnd = Calendar.getInstance();
					calEnd.setTime(new Date(rs.getTimestamp(2).getTime()));
					log.debug("" + calEnd.get(Calendar.YEAR) + "-" + calEnd.get(Calendar.MONTH) + "-"
							+ calEnd.get(Calendar.DAY_OF_MONTH) + " " + calEnd.get(Calendar.HOUR_OF_DAY) + ":"
							+ calEnd.get(Calendar.MINUTE));
					calGantry.set(Calendar.YEAR, calStart.get(Calendar.YEAR));
					calGantry.set(Calendar.MONTH, calStart.get(Calendar.MONTH));
					calGantry.set(Calendar.DAY_OF_MONTH, calStart.get(Calendar.DAY_OF_MONTH));
					log.debug("" + calGantry.get(Calendar.YEAR) + "-" + calGantry.get(Calendar.MONTH) + "-"
							+ calGantry.get(Calendar.DAY_OF_MONTH) + " " + calGantry.get(Calendar.HOUR_OF_DAY) + ":"
							+ calGantry.get(Calendar.MINUTE));
					if (calGantry.after(calStart) && !calGantry.after(calEnd)) {
						flag = true;
						break;
					}
				}
			} catch (Exception e) {
				log.error("ErpLink.getGantryInfo", e);
			} finally {
				DB_Connection.close(rs);
				DB_Connection.close(ps);
			}
			return flag;
		}
	}
}
