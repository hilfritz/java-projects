package itransport.oim.intf.jeyes;

import itransport.utils.DB_Connection;
import itransport.utils.DB_Connection.CONN;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Calendar;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.log4j.Logger;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2004</p>
 * <p>Company: </p>
 * @author not attributable
 * @version 1.0
 */

class EqtWrapper {
	String EQPT_CODE;
	String EQPT_TYP;
	String EQUIPMENT_DESCRIPTION;
	String LOCATION_CODE;
	String LOCATION_DESCRIPTION;

	String Disable; //"N"--should read from, "Y"--should not read from
}

public class DB_JEyesEquipment {
	private static Timer timer=new Timer();
	private static Logger log = Logger.getLogger(DB_JEyesEquipment.class);

	public static void init () throws SQLException {
		DB_Connection.initPool(DB_Connection.CONN.OPE, Configs.getOperationJDBCURL(),
				Configs.getOperationDBUser(),
				Configs.getOperationDBPassword(), 5);

		DB_Connection.initPool(DB_Connection.CONN.STG, Configs.getStaggingJDBCURL(),
				Configs.getStaggingDBUser(),
				Configs.getStaggingDBPassword(), 5);

	}

	public static void update() {
		try {
			Set set = Configs.getUpdateEqtTypes();
			EqtWrapper[] data = readMachedAllFromStaggin(set);
			saveToOperation(data);
		}
		catch (Exception e) {
			log.error(e);
		}
	}

	private static void deleteAll(Connection conn) throws SQLException {
		String sql = "delete from dbo.JEYES_EQUIPMENT";
		Statement st = null;
		try {
			st = conn.createStatement();
			st.execute(sql);
		}
		catch (SQLException e) {
			throw e;
		}
		finally {
			DB_Connection.close(st);
		}
	}

	private static void saveToOperation(EqtWrapper[] data) throws SQLException {
		String sql =
			"INSERT INTO dbo.JEYES_EQUIPMENT(EQPT_CODE, EQPT_TYP, EQUIPMENT_DESCRIPTION, " +
			"LOCATION_CODE, LOCATION_DESCRIPTION) VALUES(?,?,?,?,?)";

		Connection conn = null;
		PreparedStatement st = null;

		//to write all record to operattion db
		try {
			conn = DB_Connection.getConnection(CONN.OPE);

			//first delete all records in the table
			deleteAll(conn);

			//then insert data into it
			st = conn.prepareStatement(sql);
			for (int i = 0; i < data.length; i++) {
				st.setString(1, data[i].EQPT_CODE);
				st.setString(2, data[i].EQPT_TYP);
				st.setString(3, data[i].EQUIPMENT_DESCRIPTION);

				st.setString(4, data[i].LOCATION_CODE);
				st.setString(5, data[i].LOCATION_DESCRIPTION);
				st.addBatch();
			}
			st.executeBatch();
		}
		catch (SQLException e) {
			conn.rollback();
			throw e;
		}
		finally {
			DB_Connection.close(st);
			DB_Connection.close(conn);
		}
	}

	private static EqtWrapper[] readMachedAllFromStaggin(Set set) throws
	SQLException {
		String sql =
			"SELECT EQPT_CODE, EQPT_TYP, EQUIPMENT_DESCRIPTION, LOCATION_CODE, " +
			"LOCATION_DESCRIPTION FROM jeyes.JEYES_EQUIPMENT WHERE Disable='N'";

		List list = new LinkedList();
		Connection conn = null;
		ResultSet rs = null;

		//to read all record from stagging server
		try {
			conn = DB_Connection.getConnection(CONN.STG);
			Statement st = conn.createStatement();
			rs = st.executeQuery(sql);

			while (rs.next()) {
				String eqt_type = rs.getString("EQPT_TYP");

				//only need those ones in the set
				if (set.contains(eqt_type)) {
					EqtWrapper wrapper = new EqtWrapper();
					wrapper.EQPT_CODE = rs.getString("EQPT_CODE");
					wrapper.EQPT_TYP = rs.getString("EQPT_TYP");
					wrapper.EQUIPMENT_DESCRIPTION = rs.getString("EQUIPMENT_DESCRIPTION");

					wrapper.LOCATION_CODE = rs.getString("LOCATION_CODE");
					wrapper.LOCATION_DESCRIPTION = rs.getString("LOCATION_DESCRIPTION");

					list.add(wrapper);
				}
			} //while
		}
		catch (SQLException e) {
			throw e;
		}
		finally {
			DB_Connection.close(rs);
			DB_Connection.close(conn);
		}
		return (EqtWrapper[]) list.toArray(new EqtWrapper[0]);
	}

	/**
	 * scheduleUpdate
	 */
	public static void scheduleUpdate() {
		long oneWeek=7L*24L*60L*60L*1000L; //(7 days in milliseconds);

		Calendar cal = Calendar.getInstance();
		long now = cal.getTime().getTime();
		log.debug("Now ="+new java.util.Date(now).toString());

		int targetDay=Configs.getUpdate_Day();
		cal.set(Calendar.DAY_OF_WEEK, targetDay);
		cal.set(Calendar.HOUR_OF_DAY, Configs.getUpdate_Hour());
		cal.set(Calendar.MINUTE, Configs.getUpdate_Minute());
		cal.set(Calendar.SECOND, Configs.getUpdate_Seconds());

		long target = cal.getTime().getTime();

		if(target<now){
			target += oneWeek;
		}
		long delay=target-now;

		log.debug("Tareget ="+new java.util.Date(target).toString());

		TimerTask task=new TimerTask(){
			public void run(){
				log.info("TimerTask Begins");
				update();
				log.info("TimerTask End");
			}
		};
		timer.scheduleAtFixedRate(task,delay,oneWeek);

	}

}
