package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;

import org.apache.log4j.Logger;

import itransport.FaxIrItemStruct;
import itransport.oim.oie.util.ErrorHandling;
import itransport.oim.oie.util.GlobalVars;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: DB_FaxTemplate
 * </p>
 * <p>
 * Description: Database accesses to FaxTemplate table
 * </p>
 * <p>
 * Copyright: Copyright (c) 2003
 * </p>
 * <p>
 * Company: CET
 * </p>
 * 
 * @author Chan Siew Keong
 * @version 1.0, 10 Jun 2003
 */

public class DB_FaxTemplate {
	private static Logger log = Logger.getLogger(DB_FaxTemplate.class);

	public static int updateTemplate(String templ_type, FaxIrItemStruct[] structList) throws SQLException {
		log.debug("DB_FaxTemplate.updateTemplate() START");

		int count = 0;
		try {
			if (GlobalVars.isPlatformMode()) {
				count = _updateTemplate(templ_type, structList, false);
//				try {
//					_updateTemplate(templ_type, structList, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_FaxTemplate.updateTemplate() END");
		return count;
	} // end updateTemplate()

	/**
	 * Updates the fax template from the DB as specified in parameter
	 * 
	 * @param templ_type   the template type
	 * @param structList   the list of fax IR item
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _updateTemplate(String templ_type, FaxIrItemStruct[] structList, boolean isFallbackDB)
			throws SQLException {
		String update, delete;
		PreparedStatement pstmt = null;
		Connection conn = null;
		int deleteCount = 0, insertCount = 0;
		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return (deleteCount + insertCount);
			}
			DB_Connection.setAutoCommit(conn, false);

			delete = "delete from DBO.FAX_TEMPLATE where TEMPL_TYPE = ?";
			pstmt = conn.prepareStatement(delete);
			pstmt.setString(1, templ_type);
			deleteCount += pstmt.executeUpdate();

			update = "insert into DBO.FAX_TEMPLATE (IR_FIELDS, DISP_SEQ, FIELD_DESC, TEMPL_TYPE) " + "values (?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			for (int i = 0; i < structList.length; i++) {
				pstmt.setString(1, structList[i].IR_FIELD);
				pstmt.setShort(2, structList[i].DISP_SEQ);
				pstmt.setString(3, structList[i].FIELD_DESC);
				pstmt.setString(4, templ_type);
				insertCount += pstmt.executeUpdate();
			}
			DB_Connection.commit(conn);
		} catch (SQLException e) {
			DB_Connection.rollback(conn);
			throw e;
		} finally {
			DB_Connection.setAutoCommit(conn, true);
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return (deleteCount + insertCount);
	} // end _updateTemplate()

	public static FaxIrItemStruct[] retrieveTemplate(String templ_type) throws SQLException {
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		FaxIrItemStruct[] returnStruct = null;

		short dispSeq;
		String irField;
		String fld_desc;

		log.debug("DB_FaxTemplate.retrieveTemplate() START");

		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select IR_FIELDS,DISP_SEQ, FIELD_DESC from DBO.FAX_TEMPLATE "
					+ "where TEMPL_TYPE = ? ORDER BY DISP_SEQ";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, templ_type);
			rs = pstmt.executeQuery();
			LinkedList<FaxIrItemStruct> vtr = new LinkedList<FaxIrItemStruct>();
			while (rs.next()) {
				irField = GlobalVars.ChangeNull(rs.getString("IR_FIELDS"));
				dispSeq = rs.getShort("DISP_SEQ");
				fld_desc = GlobalVars.ChangeNull(rs.getString("FIELD_DESC"));
				FaxIrItemStruct faxStruct = new FaxIrItemStruct(irField, dispSeq, fld_desc);
				vtr.add(faxStruct);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new FaxIrItemStruct[0]);
			} else {
				returnStruct = new FaxIrItemStruct[0];
			}
			log.debug("DB_FaxTemplate.retrieveTemplate() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveTemplate()

	public static int generateFaxNo() { // Feb. 17, 2004, added by Chen Gang
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement pstmt = null;
		final String sql = "SELECT dbo.Fax_Ref_Seq.nextval FROM dual";
		try {
			conn = DB_Connection.getOperationConnection();
			pstmt = conn.prepareStatement(sql);
			rs = pstmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				return GlobalVars.INVALIDATE_FAX;
			}
		} catch (SQLException e) {
			ErrorHandling.DBError(e);
			return GlobalVars.INVALIDATE_FAX;
		} finally {
			DB_Connection.close(conn);
			DB_Connection.close(pstmt);
		}
	}

	public DB_FaxTemplate() {
	}

}
