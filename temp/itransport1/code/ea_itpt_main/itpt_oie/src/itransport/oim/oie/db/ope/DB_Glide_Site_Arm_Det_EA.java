package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import itransport.oim.oie.intf.ea.EASiteArmDetWrapper;
import itransport.oim.oie.util.ErrorHandling;
import itransport.utils.DB_Connection;

public class DB_Glide_Site_Arm_Det_EA {
	private static Logger log = Logger.getLogger(DB_Glide_Site_Arm_Det_EA.class);

	// map between control box id (key) and site id (value)
	private static Map<Integer, ArrayList<EASiteArmDetWrapper>> _site_arm_EA = new HashMap<Integer, ArrayList<EASiteArmDetWrapper>>(); // Key
																																		// is
																																		// site_id
	public final static int INVALID_ARM_ID = -1;

	public synchronized static int getArmNo(int siteId, String det_id) {
		log.debug("DB_Glide_Site_Arm_Det_EA.getArmNo, siteId = " + siteId + ", detID = " + det_id);
		ArrayList<EASiteArmDetWrapper> list = _site_arm_EA.get(new Integer(siteId));
		if (list == null)
			return INVALID_ARM_ID;

		for (EASiteArmDetWrapper wrapper : list) {
			if (wrapper.detExist(det_id))
				return wrapper.armNo;
		}

		return -1;
	}

	public synchronized static Map<Integer, ArrayList<EASiteArmDetWrapper>> getSiteArmList() {
		return _site_arm_EA;
	}

	public synchronized static boolean siteIDExits(int siteId) {
		// synchronized(_site_box){
		return _site_arm_EA.containsKey(new Integer(siteId));
	}

	public synchronized static boolean siteID_ArmId_Exits(int siteId, int armId) {

		ArrayList<EASiteArmDetWrapper> wrapperList = _site_arm_EA.get(new Integer(siteId));

		for (Object wrapper : wrapperList.toArray()) {
			if (((EASiteArmDetWrapper) wrapper).armNo == armId)
				return true;
		}

		return false;
	}

	public synchronized static void init() {
		Connection conn = null;
		final String sql = "SELECT SITE_ID,ARM_NO, DETECTOR from dbo.EAC_GLIDE_SITE_ARM_DET";
		PreparedStatement pst = null;
		ResultSet rs = null;

		try {
			log.info("Retrieve data from DB table: dbo.EAC_GLIDE_SITE_ARM_DET");
			conn = DB_Connection.getOperationConnection();
			pst = conn.prepareStatement(sql);
			rs = pst.executeQuery();
			// synchronized(_site_box){
			_site_arm_EA.clear();
			while (rs.next()) {
				int site_id = rs.getInt("SITE_ID");
				int arm_no = rs.getInt("ARM_NO");
				String detector = rs.getString("DETECTOR");

				log.debug(site_id + ", " + arm_no + ", " + detector);
				if (!_site_arm_EA.containsKey(new Integer(site_id))) {
					// a new link id need to be found
					EASiteArmDetWrapper siteArmDetWrapper = new EASiteArmDetWrapper((short) site_id, (short) arm_no,
							detector);
					ArrayList<EASiteArmDetWrapper> wrapperList = new ArrayList<EASiteArmDetWrapper>();
					wrapperList.add(siteArmDetWrapper);
					_site_arm_EA.put(new Integer(site_id), wrapperList);

				} else {
					// the Site ID already in the buffer
					ArrayList<EASiteArmDetWrapper> wrapperList = _site_arm_EA.get(new Integer(site_id));

					EASiteArmDetWrapper siteArmDetWrapper = new EASiteArmDetWrapper((short) site_id, (short) arm_no,
							detector);

					wrapperList.add(siteArmDetWrapper);
					_site_arm_EA.put(new Integer(site_id), wrapperList);

				}

			}
			log.info("Successfully retrieve data from DB table: dbo.EAC_GLIDE_SITE_ARM_DET");
			// }
		} // try
		catch (SQLException e) {
			ErrorHandling.DBError(e);
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pst);
			DB_Connection.close(conn);
		}
	}

}
