package itransport.tim;

import java.sql.BatchUpdateException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

/**
 * <p>
 * Title: TI-Hub Application
 * </p>
 * <p>
 * Description: This class is used to generate VMS_LINK_MAPPING. It will based on data from EWAY_LAYOUT,
 * EWAY_KM_LINK_MAPPING, EAC_OBJECT_LAYOUT, EAC_KM_LINK_MAPPING. This class will be only run when there are new vms/avms
 * added.
 * </p>
 */

public class VmsLinkMapping {
	private static final Logger log = Logger.getLogger(VmsLinkMapping.class);
	
	private Connection conn = null;

	ArrayList equipIdList = new ArrayList();
	ArrayList linkIdList = new ArrayList();

	ArrayList ewayLayout = new ArrayList();
	ArrayList eaLayout = new ArrayList();
	ArrayList ewayKmLinkMapping = new ArrayList();
	ArrayList eaKmLinkMapping = new ArrayList();

	public VmsLinkMapping() {
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		VmsLinkMapping vmsLinkMap = new VmsLinkMapping();
		vmsLinkMap.getConnection();
		vmsLinkMap.initEway();
		vmsLinkMap.initEa();

		vmsLinkMap.mapEwayVMS();
		vmsLinkMap.mapEaVMS();
		vmsLinkMap.writeInDB();
		vmsLinkMap.closeConnection();

	}

	private void initEway() {
		PreparedStatement ps = null;
		ResultSet rs = null;
		String value = "";

		try {
			ps = this.conn
					.prepareStatement("SELECT OBJ_ID, ROAD_NAME, DIR, REF_POINT FROM DBO.EWAY_LAYOUT WHERE OBJ_TYPE in ('TMD', 'TED','TID', 'TTD') ORDER BY ROAD_NAME, DIR, REF_POINT");
			rs = ps.executeQuery();
			while (rs.next()) {

				value = rs.getString("OBJ_ID") + "|" + rs.getString("ROAD_NAME") + "|" + rs.getString("DIR") + "|"
						+ rs.getString("REF_POINT");
				ewayLayout.add(value);
			}

			ps = this.conn
					.prepareStatement("SELECT EWAY_NAME, DIR, KM_MARK, LINK_ID FROM EWAY_KM_LINK_MAPPING ORDER BY EWAY_NAME, DIR, KM_MARK");
			rs = ps.executeQuery();
			while (rs.next()) {
				value = rs.getString("LINK_ID") + "|" + rs.getString("EWAY_NAME") + "|" + rs.getString("DIR") + "|"
						+ rs.getString("KM_MARK");
				ewayKmLinkMapping.add(value);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error(e);
		} finally {
			try {
				if (rs != null)
					rs.close();

				if (ps != null)
					ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				log.error(e);
			}
		}
	}

	private void initEa() {
		PreparedStatement ps = null;
		ResultSet rs = null;
		String value = "";

		try {
			ps = this.conn
					.prepareStatement("SELECT lay.OBJ_ID, lay.OBJ_LOCATION_ID, lay.DIR, lay.REF_POINT FROM EAC_OBJECT_LAYOUT lay WHERE lay.OBJ_TYPE IN ('CVMS', 'RVMS') ORDER by lay.OBJ_LOCATION_ID, lay.DIR, lay.REF_POINT");
			rs = ps.executeQuery();
			while (rs.next()) {
				value = rs.getString("OBJ_ID") + "|" + rs.getString("OBJ_LOCATION_ID") + "|" + rs.getString("DIR")
						+ "|" + rs.getString("REF_POINT");
				eaLayout.add(value);
			}

			ps = this.conn
					.prepareStatement("SELECT EAC_ID, DIR, KM_MARK, LINK_ID FROM EAC_KM_LINK_MAPPING ORDER BY EAC_ID, DIR, KM_MARK");
			rs = ps.executeQuery();
			while (rs.next()) {
				value = rs.getString("LINK_ID") + "|" + rs.getString("EAC_ID") + "|" + rs.getString("DIR") + "|"
						+ rs.getString("KM_MARK");
				eaKmLinkMapping.add(value);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			log.error(e);
		} finally {
			try {
				if (rs != null)
					rs.close();

				if (ps != null)
					ps.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				log.error(e);
			}
		}
	}

	private void mapEwayVMS() {

		String ewayName = "";
		int dir = 0;
		float kmMark = 0.00f;
		String linkId = "";

		String oldEwayName = "";
		int oldDir = 0;
		float oldKmMark = 0.00f;
		String oldLinkId = "";

		String value = "";
		String equipID = "";
		StringTokenizer strTok;

		String roadName = "";
		int equipDir = 0;
		float equipRefPt = 0.00f;

		while (!ewayLayout.isEmpty()) {

			value = (String) ewayLayout.remove(0);
			strTok = new StringTokenizer(value, "|");
			equipID = strTok.nextToken();

			roadName = strTok.nextToken();
			equipDir = Integer.parseInt(strTok.nextToken());
			equipRefPt = Float.parseFloat(strTok.nextToken());

			for (int i = 0; i < ewayKmLinkMapping.size(); i++) {

				value = (String) ewayKmLinkMapping.get(i);
				strTok = new StringTokenizer(value, "|");
				linkId = strTok.nextToken();
				ewayName = strTok.nextToken();
				dir = Integer.parseInt(strTok.nextToken());
				kmMark = Float.parseFloat(strTok.nextToken());

				if (!oldEwayName.isEmpty()) {
					if (ewayName.equals(roadName) && equipDir == dir) {
						if (equipRefPt >= oldKmMark && equipRefPt < kmMark) {
							equipIdList.add(equipID);
							linkIdList.add(oldLinkId);
							break;
						}
					}
				}

				oldEwayName = ewayName;
				oldDir = dir;
				oldKmMark = kmMark;
				oldLinkId = linkId;
			}

		}

	}

	private void mapEaVMS() {

		String eacId = "";
		int dir = 0;
		float kmMark = 0.00f;
		String linkId = "";

		String oldEacID = "";
		int oldDir = 0;
		float oldKmMark = 0.00f;
		String oldLinkId = "";

		String value = "";
		String equipID = "";
		StringTokenizer strTok;

		String roadName = "";
		int equipDir = 0;
		float equipRefPt = 0.00f;

		while (!eaLayout.isEmpty()) {

			value = (String) eaLayout.remove(0);
			strTok = new StringTokenizer(value, "|");
			equipID = strTok.nextToken();

			roadName = strTok.nextToken();
			equipDir = Integer.parseInt(strTok.nextToken());
			equipRefPt = Float.parseFloat(strTok.nextToken());

			for (int i = 0; i < eaKmLinkMapping.size(); i++) {

				value = (String) eaKmLinkMapping.get(i);
				strTok = new StringTokenizer(value, "|");
				linkId = strTok.nextToken();
				eacId = strTok.nextToken();
				dir = Integer.parseInt(strTok.nextToken());
				kmMark = Float.parseFloat(strTok.nextToken());

				if (!oldEacID.isEmpty()) {
					if (eacId.equals(roadName) && equipDir == dir) {
						if (equipRefPt >= oldKmMark && equipRefPt < kmMark) {
							equipIdList.add(equipID);
							linkIdList.add(oldLinkId);
							break;
						}
					}
				}

				oldEacID = eacId;
				oldDir = dir;
				oldKmMark = kmMark;
				oldLinkId = linkId;
			}

		}
	}

	private void writeInDB() {

		log.info("Equipment list size is: " + equipIdList.size());
		log.info("Link list size is: " + linkIdList.size());
		for (int i = 0; i < equipIdList.size(); i++) {
			log.info(equipIdList.get(i) + "," + linkIdList.get(i));
		}

		try { // Disable auto-commit
			conn.setAutoCommit(false);
			// Create a prepared statement
			String sql = "INSERT INTO VMS_LINK_MAPPING VALUES(?, ?)";
			PreparedStatement pstmt = conn.prepareStatement(sql);
			// Insert data
			for (int i = 0; i < equipIdList.size(); i++) {
				pstmt.setString(1, (String) equipIdList.get(i));
				pstmt.setInt(2, Integer.parseInt((String) linkIdList.get(i)));
				pstmt.addBatch();
			}
			// Execute the batch
			int[] updateCounts = pstmt.executeBatch();

			// Since there were no errors, commit
			conn.commit();
		} catch (BatchUpdateException e) {
			// Not all of the statements were successfully executed
			int[] updateCounts = e.getUpdateCounts();

			// Either commit the successfully executed statements or rollback the entire batch
			try {
				conn.rollback();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				log.error(e1);
			}
		} catch (SQLException e) {

		}
	}

	private void getConnection() {

		String cxString = "jdbc:oracle:thin:@10.180.8.54:1521:itrdev";
		String user = "dbo";
		String pwd = "dbo";

		try {
			DriverManager.registerDriver(new oracle.jdbc.OracleDriver());
			Class.forName("oracle.jdbc.driver.OracleDriver");
			this.conn = DriverManager.getConnection(cxString, user, pwd);

			// ps = this.conn.prepareStatement("truncate table dbo.EAC_LINK_MAPPING");
			// ps.executeUpdate();
			// ps = this.conn.prepareStatement("truncate table dbo.EAC_KM_LINK_MAPPING");
			// ps.executeUpdate();
			// this.conn.commit();
		} catch (final Exception e) {
			try {
				log.error(e);
				System.exit(0);
			} catch (final Exception ss) {
			}
		}
	}

	private void closeConnection() {
		try {
			this.conn.close();
		} catch (final Exception e) {
			log.error(e);
			System.exit(0);
		} finally {
			this.conn = null;
		}
	}

}
