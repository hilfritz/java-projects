package itransport.oim.oie.ir;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.IRSpeed;
import itransport.IRSpeedBandList;
import itransport.IRSpeedPicCodeList;
import itransport.oim.oie.corba.CorbaEventChannel;
import itransport.utils.DB_Connection;
import itransport.utils.StringUtil;
import itransport.utils.run.Sched.SchedJob;

public class IRSpeedChecker {
	private static final Logger log = Logger.getLogger(IRSpeedChecker.class);

	private static final IRSpeedChecker instance = new IRSpeedChecker();

	private IRSpeedChecker() {

	}

	public static IRSpeedChecker getInstance() {
		return instance;
	}

	private static IRSpeed getNotFoundIRSpeed() {
		return new IRSpeed(-1, -1, "ËMAS");
	}

	private static boolean isNotFoundIRSpeed(IRSpeed irSpeed) {
		return irSpeed.irId == -1;
	}

	public boolean recordNewIR(int irId) {
		IRSpeed irSpeed = this.getIRSpeed(irId);
		if (isNotFoundIRSpeed(irSpeed)) {
			return false;
		} else {
			return pushIRSpeedToIW(irSpeed);
		}
	}

	public boolean recordUpdatedIR(int irId) {
		IRSpeed irSpeed = this.getIRSpeed(irId);
		if (isNotFoundIRSpeed(irSpeed)) {
			return false;
		} else {
			return pushIRSpeedToIW(irSpeed);
		}
	}

	private boolean pushIRSpeedToIW(IRSpeed irSpeed) {
		List<IRSpeed> irSpeedList = new ArrayList<IRSpeed>();
		irSpeedList.add(irSpeed);
		return pushIRSpeedToIW(irSpeedList);
	}

	private boolean pushIRSpeedToIW(List<IRSpeed> irSpeed) {
		try {
			CorbaEventChannel.sendIRSpeedToAllCCM(irSpeed.toArray(new IRSpeed[0]));
		} catch (Exception e) {
			log.error("Error in pushing IRSpeed Event to all CCM.", e);
			return false;
		}
		return true;
	}

	public List<IRSpeed> getAllIRSpeed() {
		log.info("getAllIRSpeed() Start");
		List<IRSpeed> result = new ArrayList<IRSpeed>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DB_Connection.getOperationConnection();

			final String query = " SELECT IR_ID, SPEED, COLOUR_TYPE FROM DBO.VIEW_IR_SPEED_INDICATOR";
			st = con.prepareStatement(query);

			rs = st.executeQuery();

			while (rs.next()) {
				int irId = rs.getInt("IR_ID");
				double speed = rs.getDouble("SPEED");
				String colourType = StringUtil.toString(rs.getString("COLOUR_TYPE"));

				result.add(new IRSpeed(irId, speed, colourType));
			}
			log.info("getAllIRSpeed() End, ret.length=" + result.size());
		} catch (SQLException e) {
			log.error("Error when selecting for getAllIRSpeed();", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
		return result;
	}

	public IRSpeed getIRSpeed(int ir_id) {
		log.info("getIRSpeed Start, ir_id=" + ir_id);
		IRSpeed result = null;
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DB_Connection.getOperationConnection();

			final String query = " SELECT IR_ID, SPEED, COLOUR_TYPE FROM DBO.VIEW_IR_SPEED_INDICATOR WHERE IR_ID=?";
			st = con.prepareStatement(query);
			int i = 1;
			st.setInt(i++, ir_id);

			rs = st.executeQuery();

			if (rs.next()) {
				int irId = rs.getInt("IR_ID");
				double speed = rs.getDouble("SPEED");
				String colourType = StringUtil.toString(rs.getString("COLOUR_TYPE"));

				result = new IRSpeed(irId, speed, colourType);
			} else {
				result = getNotFoundIRSpeed();
			}
			log.info("getIRSpeed() End, result=" + result.speed);
		} catch (SQLException e) {
			log.error("Error when selecting for getIRSpeed(int ir_id);", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
		return result;
	}

	public List<IRSpeedPicCodeList> getIRSpeedIWPicCodeConfig() {
		log.info("getIRSpeedIWPicCodeConfig() Start");
		List<IRSpeedPicCodeList> result = new ArrayList<IRSpeedPicCodeList>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DB_Connection.getOperationConnection();

			final String query = "SELECT COLOUR_CODE, DESCRIPTION, PIC_FILE FROM DBO.IR_SPEED_PIC_CODE";
			st = con.prepareStatement(query);

			rs = st.executeQuery();

			while (rs.next()) {
				String colourCode = StringUtil.toString(rs.getString("COLOUR_CODE"));
				String description = StringUtil.toString(rs.getString("DESCRIPTION"));
				String picFile = StringUtil.toString(rs.getString("PIC_FILE"));

				result.add(new IRSpeedPicCodeList(colourCode, description, picFile));
			}
			log.info("getIRSpeedIWPicCodeConfig() End, ret.length=" + result.size());
		} catch (SQLException e) {
			log.error("Error when selecting for getIRSpeedIWPicCodeConfig();", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
		return result;
	}

	public List<IRSpeedBandList> getIRSpeedBandConfig() {
		log.info("getIRSpeedBandConfig() Start");
		List<IRSpeedBandList> result = new ArrayList<IRSpeedBandList>();
		Connection con = null;
		PreparedStatement st = null;
		ResultSet rs = null;

		try {
			con = DB_Connection.getOperationConnection();

			final String query = "SELECT COLOUR_CODE, LOWER_SPEED, UPPER_SPEED, COLOUR_TYPE FROM DBO.IR_SPEED_BAND";
			st = con.prepareStatement(query);

			rs = st.executeQuery();

			while (rs.next()) {
				String colourCode = StringUtil.toString(rs.getString("COLOUR_CODE"));
				String colourType = StringUtil.toString(rs.getString("COLOUR_TYPE"));
				double lowerSpeed = rs.getDouble("LOWER_SPEED");
				double upperSpeed = rs.getDouble("UPPER_SPEED");

				result.add(new IRSpeedBandList(colourCode, (int) lowerSpeed, (int) upperSpeed, colourType));
			}
			log.info("getIRSpeedBandConfig() End, ret.length=" + result.size());
		} catch (SQLException e) {
			log.error("Error when selecting for getIRSpeedBandConfig();", e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(st);
			DB_Connection.close(con);
		}
		return result;
	}

	public static class Job extends SchedJob {
		@Override
		public void exec() {
			log.info("IRSpeedChecker - Speed Refresh Start...");
			List<IRSpeed> allSpeed = IRSpeedChecker.getInstance().getAllIRSpeed();
			log.info("IRSpeedChecker - Retrieved all IR Speed.");
			IRSpeedChecker.getInstance().pushIRSpeedToIW(allSpeed);
			log.info("IRSpeedChecker - Speed Refresh End...");
		}
	}
}
