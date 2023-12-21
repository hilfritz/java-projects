package itransport.oim.intf.emas2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.log4j.Logger;

import itransport.Recipient_Struct;
import itransport.Recipient_Struct_SeqHolder;

public class Misc {
	private static Logger log = Logger.getLogger(Misc.class);

	public static int readRecipients(Recipient_Struct_SeqHolder seq) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		seq.value = new Recipient_Struct[0];
//		final String sql = "SELECT NVL(e.rec_mr, -1), NVL(e.rec_name, CHR(0)), NVL(e.rec_fname, CHR(0)), "
//				+ "NVL(e.rec_nbfax, CHR(0)), NVL(e.rec_nbpag, CHR(0)), NVL(e.rec_nbtel1, CHR(0)), "
//				+ "NVL(e.rec_nbtel2, CHR(0)), NVL(e.rec_nbtel3, CHR(0)), NVL(c.grp_lab, CHR(0)), "
//				+ "NVL(a.dif_lab, CHR(0)) FROM recipients e, group_desc d, pro_grp c, diff_desc b, dif_grp a "
//				+ "WHERE e.rec_id = d.rec_id(+) and d.grp_code = c.grp_code "
//				+ "and c.grp_code = b.grp_code and b.dif_code = a.dif_code";
		final String sql = "SELECT NVL(e.rec_mr, -1), NVL(e.rec_name, CHR(0)), NVL(e.rec_fname, CHR(0)), "
				+ "NVL(e.rec_nbfax, CHR(0)), NVL(e.rec_nbpag, CHR(0)), NVL(e.rec_nbtel1, CHR(0)), "
				+ "NVL(e.rec_nbtel2, CHR(0)), NVL(e.rec_nbtel3, CHR(0)), NVL(c.grp_lab, CHR(0)), NVL(a.dif_lab, CHR(0)) "
				+ "FROM recipients e RIGHT OUTER JOIN group_desc d ON e.rec_id = d.rec_id "
				+ "INNER JOIN pro_grp c ON d.grp_code = c.grp_code "
				+ "INNER JOIN diff_desc b ON c.grp_code = b.grp_code "
				+ "INNER JOIN dif_grp a ON b.dif_code = a.dif_code";
		try {
			conn = DB_Connection.getEmasConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();

			List<Recipient_Struct> r = new LinkedList<Recipient_Struct>();
			while (rs.next()) {
				Recipient_Struct item = new Recipient_Struct();
				int i = 1;
				item.mr = rs.getInt(i++);
				item.name = rs.getString(i++);
				item.fname = rs.getString(i++);

				item.nbfax = rs.getString(i++);
				item.nbpager = rs.getString(i++);
				item.nbtel1 = rs.getString(i++);

				item.nbtel2 = rs.getString(i++);
				item.nbtel3 = rs.getString(i++);
				item.grplabel = rs.getString(i++);
				item.diflabel = rs.getString(i++);

				r.add(item);
			}
			seq.value = r.toArray(new Recipient_Struct[r.size()]);
			return GlobalVars.RETURN_SUCCESS;
		} catch (SQLException e) {
			log.error("readRecipients Failed", e);
			DB_Connection.rollback(conn);
			return GlobalVars.RETURN_FAILED;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
	}
}
