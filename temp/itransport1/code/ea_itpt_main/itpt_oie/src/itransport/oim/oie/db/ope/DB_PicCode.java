package itransport.oim.oie.db.ope;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedList;

import org.apache.log4j.Logger;

import itransport.ITSPicCodeStruct;
import itransport.PicCodeStruct;
import itransport.oim.oie.util.GlobalVars;
import itransport.oim.oie.util.Utilities;
import itransport.utils.DB_Connection;

/**
 * <p>
 * Title: DB_PicCode
 * </p>
 * <p>
 * Description: Handles Database Access to PicCode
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
 * 
 *          introduce ITS ID to all of function dec 2006
 */

public class DB_PicCode {
	private static Logger log = Logger.getLogger(DB_PicCode.class);

	public static ArrayList<PicCodeStruct> retrieveBySystem(String system, String path) throws Exception {
		return retrieveBySystemAndType(system, null, path);
	}

	public static ArrayList<PicCodeStruct> retrieveBySystemAndType(String system, String type, String path)
			throws Exception {
		ArrayList<PicCodeStruct> result = new ArrayList<PicCodeStruct>();

		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		try {
			conn = DB_Connection.getOperationConnection();
			String systemAndTypeQuery = "select CODE_ID, PIC_FILE_NAME from DBO.PIC_CODE where ITS_ID = ? AND EQUIP_TYPE = ?";
			String systemQuery = "select CODE_ID, PIC_FILE_NAME from DBO.PIC_CODE where ITS_ID = ?";

			if (type != null) {
				pstmt = conn.prepareStatement(systemAndTypeQuery);
				pstmt.setString(2, type);
			} else {
				pstmt = conn.prepareStatement(systemQuery);
			}

			pstmt.setString(1, system);
			rs = pstmt.executeQuery();

			while (rs.next()) {
				PicCodeStruct vmsImage = new PicCodeStruct();
				String filename = rs.getString("PIC_FILE_NAME");

				vmsImage.BITMAP = Utilities.readByteFromFile(path + filename);
				vmsImage.CODE_ID = rs.getShort("CODE_ID");

				if (vmsImage.BITMAP != null && vmsImage.BITMAP.length > 0) {
					result.add(vmsImage);
				}
			}
		} catch (Exception ex) {
			log.error("Error in retrieveBySystem: system=" + system + ", type=" + type + ", path=" + path);
			throw ex;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}

		return result;
	}

	/**
	 * Retrieves all entries from PIC_CODE table
	 * 
	 * @return A structure containing all pic code entries
	 * @throws SQLException
	 */
	public static PicCodeStruct[] retrieveAll(String directory) throws SQLException {
		log.debug("DB_PicCode.retrieveAll() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		PicCodeStruct[] returnStruct = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select CODE_ID, CODE_DESC, PIC_FILE_NAME from DBO.PIC_CODE";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			LinkedList<PicCodeStruct> vtr = new LinkedList<PicCodeStruct>();
			short codeID;
			String codeDesc, picFileName;
			byte[] bitmap;
			while (rs.next()) {
				codeID = rs.getShort("CODE_ID");
				codeDesc = GlobalVars.ChangeNull(rs.getString("CODE_DESC"));
				picFileName = GlobalVars.ChangeNull(rs.getString("PIC_FILE_NAME"));

				bitmap = Utilities.readByteFromFile(directory + picFileName);

				PicCodeStruct picCode = new PicCodeStruct(codeID, codeDesc, picFileName, bitmap);
				vtr.add(picCode);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new PicCodeStruct[0]);
			} else {
				returnStruct = new PicCodeStruct[0];
			}
			log.debug("DB_PicCode.retrieveAll() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveAll()

	/**
	 * Retrieves all entries from PIC_CODE table
	 * 
	 * @return A structure containing all pic code entries
	 * @throws SQLException
	 */
	public static ITSPicCodeStruct[] retrieveITS(String directory, String its_id, String pic_type) throws SQLException {
		log.debug("DB_PicCode.retrieveITS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		ITSPicCodeStruct[] returnStruct = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select CODE_ID, CODE_DESC, PIC_FILE_NAME, ITS_ID, EQUIP_TYPE, SLOT_STATUS from DBO.PIC_CODE where ITS_ID=? and EQUIP_TYPE =? ";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, its_id);
			pstmt.setString(2, pic_type);
			rs = pstmt.executeQuery();
			LinkedList<ITSPicCodeStruct> vtr = new LinkedList<ITSPicCodeStruct>();
			short codeID, slotSTATUS;
			String codeDesc, picFileName, picITSID, picType;
			byte[] bitmap;
			while (rs.next()) {
				codeID = rs.getShort("CODE_ID");
				codeDesc = GlobalVars.ChangeNull(rs.getString("CODE_DESC"));
				picFileName = GlobalVars.ChangeNull(rs.getString("PIC_FILE_NAME"));
				picITSID = GlobalVars.ChangeNull(rs.getString("ITS_ID"));
				picType = GlobalVars.ChangeNull(rs.getString("EQUIP_TYPE"));
				slotSTATUS = rs.getShort("SLOT_STATUS");
				bitmap = Utilities.readByteFromFile(directory + picFileName + its_id + pic_type);

				ITSPicCodeStruct picCode = new ITSPicCodeStruct(codeID, codeDesc, picFileName, picITSID, picType,
						slotSTATUS, bitmap);
				vtr.add(picCode);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new ITSPicCodeStruct[0]);
			} else {
				returnStruct = new ITSPicCodeStruct[0];
			}
			log.debug("DB_PicCode.retrieveITS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrieveAll()

	/**
	 * Retrieves one entries from PIC_CODE table
	 * 
	 * @return A structure containing one pic code entries
	 * @throws SQLException
	 */
	public static ITSPicCodeStruct[] retrievePicCodeITS(String directory, String its_id, String pic_type, short code_ID)
			throws SQLException {
		log.debug("DB_PicCode.retrievePicCodeITS() START");
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		Connection conn = null;
		ITSPicCodeStruct[] returnStruct = null;
		try {
			conn = DB_Connection.getOperationConnection();
			final String query = "select CODE_ID, CODE_DESC, PIC_FILE_NAME, ITS_ID, EQUIP_TYPE,SLOT_STATUS from DBO.PIC_CODE where ITS_ID=? and EQUIP_TYPE =? and CODE_ID =?";
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, its_id);
			pstmt.setString(2, pic_type);
			pstmt.setShort(3, code_ID);
			rs = pstmt.executeQuery();
			LinkedList<ITSPicCodeStruct> vtr = new LinkedList<ITSPicCodeStruct>();
			short codeID, slotSTATUS;
			String codeDesc, picFileName, picITSID, picType;
			byte[] bitmap;
			while (rs.next()) {
				codeID = rs.getShort("CODE_ID");
				codeDesc = GlobalVars.ChangeNull(rs.getString("CODE_DESC"));
				picFileName = GlobalVars.ChangeNull(rs.getString("PIC_FILE_NAME"));
				picITSID = GlobalVars.ChangeNull(rs.getString("ITS_ID"));
				picType = GlobalVars.ChangeNull(rs.getString("EQUIP_TYPE"));
				slotSTATUS = rs.getShort("SLOT_STATUS");
				bitmap = Utilities.readByteFromFile(directory + picFileName + its_id + pic_type);

				ITSPicCodeStruct picCode = new ITSPicCodeStruct(codeID, codeDesc, picFileName, picITSID, picType,
						slotSTATUS, bitmap);
				vtr.add(picCode);
			}
			if (vtr.size() != 0) {
				returnStruct = vtr.toArray(new ITSPicCodeStruct[0]);
			} else {
				returnStruct = new ITSPicCodeStruct[0];
			}
			log.debug("DB_PicCode.retrievePicCodeITS() END");
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(rs);
			DB_Connection.close(pstmt);
			DB_Connection.close(conn);
		}
		return returnStruct;
	} // end retrievePicCodeITS()

	/**
	 * Inserts a pic code into the database
	 * 
	 * @param picCode The Pic Code to be inserted
	 * @return Number of rows inserted
	 * @throws SQLException
	 */
	public static int insertPicCode(PicCodeStruct picCode, String directory) throws SQLException {
		log.debug("DB_PicCode.insertPicCode() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _insertPicCode(picCode, directory, false);
//				try {
//					_insertPicCode(picCode, directory, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_PicCode.insertPicCode() END");
		return count;
	} // end insertPicCode()

	/**
	 * Inserts a pic code into the database
	 * 
	 * @param picCode The Pic Code to be inserted
	 * @return Number of rows inserted
	 * @throws SQLException
	 */
	public static int insertPicCodeITS(ITSPicCodeStruct picCode, String directory) throws SQLException {
		log.debug("DB_PicCode.insertPicCodeITS() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _insertPicCodeITS(picCode, directory, false);
//				try {
//					_insertPicCodeITS(picCode, directory, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_PicCode.insertPicCode() END");
		return count;
	} // end insertPicCodeITS()

	/**
	 * Inserts the PIC information the DB as specified in parameter
	 * 
	 * @param picCode      the PIC code
	 * @param directory    the directory of the bitmap file
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _insertPicCode(PicCodeStruct picCode, String directory, boolean isFallbackDB)
			throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			// write to database
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "insert into DBO.PIC_CODE (CODE_ID, CODE_DESC, PIC_FILE_NAME) values (?,?,?)";
			pstmt = conn.prepareStatement(update);
			pstmt.setShort(1, picCode.CODE_ID);
			pstmt.setString(2, picCode.DESCRIPTION);
			pstmt.setString(3, picCode.PIC_FILE_NAME);
			count = pstmt.executeUpdate();

			// write picture to file
			Utilities.logByteToFile(directory + picCode.PIC_FILE_NAME, picCode.BITMAP);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _insertPicCode()

	/**
	 * Inserts the PIC information the DB as specified in parameter introduce ITS ID
	 * 
	 * @param picCode      the PIC code
	 * @param directory    the directory of the bitmap file
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Yang xiaobo
	 */
	public static int _insertPicCodeITS(ITSPicCodeStruct picCode, String directory, boolean isFallbackDB)
			throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			// write to database
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "insert into DBO.PIC_CODE (CODE_ID, CODE_DESC, PIC_FILE_NAME, ITS_ID, EQUIP_TYPE) values (?,?,?,?,?)";
			pstmt = conn.prepareStatement(update);
			pstmt.setShort(1, picCode.CODE_ID);
			pstmt.setString(2, picCode.DESCRIPTION);
			pstmt.setString(3, picCode.PIC_FILE_NAME);
			pstmt.setString(4, picCode.ITS_ID);
			pstmt.setString(5, picCode.PIC_TYPE);
			count = pstmt.executeUpdate();

			// write picture to file
			Utilities.logByteToFile(directory + picCode.PIC_FILE_NAME + picCode.ITS_ID + picCode.PIC_TYPE,
					picCode.BITMAP);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _insertPicCodeITS()

	/**
	 * Deletes a pic code from database
	 * 
	 * @param codeID The pic Code ID to remove
	 * @return number of rows removed
	 * @throws SQLException
	 */
	public static int removePicCode(short codeID) throws SQLException {
		log.debug("DB_PicCode.removePicCode() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _removePicCode(codeID, false);
//				try {
//					_removePicCode(codeID, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_PicCode.removePicCode() END");
		return count;
	} // end removePicCode

	/**
	 * Deletes a pic code from database
	 * 
	 * @param codeID The pic Code ID to remove
	 * @return number of rows removed
	 * @throws SQLException
	 */
	public static int removePicCodeITS(short codeID, String its_id, String pic_type) throws SQLException {
		log.debug("DB_PicCode.removePicCode() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _removePicCodeITS(codeID, its_id, pic_type, false);
//				try {
//					_removePicCodeITS(codeID, its_id, pic_type, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_PicCode.removePicCode() END");
		return count;
	} // end removePicCodeITS

	/**
	 * Removes the PIC code from the DB as specified in parameter
	 * 
	 * @param codeID       the ID of the pic code
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _removePicCode(short codeID, boolean isFallbackDB) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "delete from DBO.PIC_CODE where CODE_ID = ?";
			pstmt = conn.prepareStatement(update);
			pstmt.setShort(1, codeID);
			count = pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _removePicCode

	/**
	 * Removes the PIC code from the DB as specified in parameter
	 * 
	 * @param codeID       the ID of the pic code
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Yang xiaobo
	 */
	public static int _removePicCodeITS(short codeID, String its_id, String pic_type, boolean isFallbackDB)
			throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "delete from DBO.PIC_CODE where CODE_ID = ? and ITS_ID=? and EQUIP_TYPE=?";
			pstmt = conn.prepareStatement(update);
			pstmt.setShort(1, codeID);
			pstmt.setString(2, its_id);
			pstmt.setString(3, pic_type);
			count = pstmt.executeUpdate();
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _removePicCodeITS

	/**
	 * Updates a pic code in the database
	 * 
	 * @param picc The new piccode
	 * @return Number of rows modified
	 * @throws SQLException
	 */
	public static int updatePicCode(itransport.PicCodeStruct picCode, String directory) throws SQLException {
		log.debug("DB_PicCode.updatePicCode() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _updatePicCode(picCode, directory, false);
//				try {
//					_updatePicCode(picCode, directory, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_PicCode.updatePicCode() END");
		return count;
	} // end updatePicCode

	/**
	 * Updates a pic code in the database
	 * 
	 * @param picc The new piccode
	 * @return Number of rows modified
	 * @throws SQLException
	 */
	public static int updatePicCodeITS(itransport.ITSPicCodeStruct picCode, String directory) throws SQLException {
		log.debug("DB_PicCode.updatePicCode() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _updatePicCodeITS(picCode, directory, false);
//				try {
//					_updatePicCodeITS(picCode, directory, true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_PicCode.updatePicCode() END");
		return count;
	} // end updatePicCodeITS

	/**
	 * updates the PIC code information from the DB as specified in parameter
	 * 
	 * @param picCode      the PIC code information
	 * @param directory    the directory of the PIC bitmap
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Wang Dongyun
	 */
	public static int _updatePicCode(itransport.PicCodeStruct picCode, String directory, boolean isFallbackDB)
			throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			// write on db
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "update DBO.PIC_CODE set CODE_DESC = ?, PIC_FILE_NAME = ? where CODE_ID = ?";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, picCode.DESCRIPTION);
			pstmt.setString(2, picCode.PIC_FILE_NAME);
			pstmt.setShort(3, picCode.CODE_ID);
			count = pstmt.executeUpdate();

			// write picture to file
			Utilities.logByteToFile(directory + picCode.PIC_FILE_NAME, picCode.BITMAP);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _updatePicCode

	/**
	 * updates the PIC code information from the DB as specified in parameter
	 * 
	 * @param picCode      the PIC code information
	 * @param directory    the directory of the PIC bitmap
	 * @param isFallbackDB Updated to FB-DB?
	 * @return Number of rows affected
	 * @throws SQLException
	 * @author Yang xiaobo
	 */
	public static int _updatePicCodeITS(itransport.ITSPicCodeStruct picCode, String directory, boolean isFallbackDB)
			throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			// write on db
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "update DBO.PIC_CODE set CODE_DESC = ?, PIC_FILE_NAME = ? where CODE_ID = ? and ITS_ID = ? and EQUIP_TYPE =?";
			pstmt = conn.prepareStatement(update);
			pstmt.setString(1, picCode.DESCRIPTION);
			pstmt.setString(2, picCode.PIC_FILE_NAME);
			pstmt.setShort(3, picCode.CODE_ID);
			pstmt.setString(4, picCode.ITS_ID);
			pstmt.setString(5, picCode.PIC_TYPE);
			count = pstmt.executeUpdate();

			// write picture to file
			Utilities.logByteToFile(directory + picCode.PIC_FILE_NAME + picCode.ITS_ID + picCode.PIC_TYPE,
					picCode.BITMAP);
		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _updatePicCodeITS

	/**
	 * updates the PIC Slot implement status information from the DB as specified in
	 * parameter
	 * 
	 * @param codeID
	 * @param itsID
	 * @param picTYPE
	 * @param slotSTATUS
	 * @param isFallbackDB
	 * @return
	 * @throws SQLException
	 * @author Yang xiaobo
	 */
	public static int _updateSlotStatusITS(short codeID, String itsID, String picTYPE, short slotSTATUS,
			boolean isFallbackDB) throws SQLException {
		PreparedStatement pstmt = null;
		Connection conn = null;
		int count = 0;

		try {
			// write on db
			if (!isFallbackDB) {
				conn = DB_Connection.getOperationConnection();
			} else {
//				conn = DB_Connection.getFallbackConnection();
				return count;
			}
			final String update = "update DBO.PIC_CODE set SLOT_STATUS = ? where CODE_ID = ? and ITS_ID = ? and EQUIP_TYPE =?";
			pstmt = conn.prepareStatement(update);
			pstmt.setShort(1, slotSTATUS);
			pstmt.setShort(2, codeID);
			pstmt.setString(3, itsID);
			pstmt.setString(4, picTYPE);
			count = pstmt.executeUpdate();

		} catch (SQLException e) {
			throw e;
		} finally {
			DB_Connection.close(pstmt);
			if (!isFallbackDB) {
				DB_Connection.close(conn);
			} else {
				DB_Connection.close(conn);
			}
		}
		return count;
	} // end _updatePicCodeITS

	/**
	 * updates the PIC Slot implement status information
	 * 
	 * @param codeID
	 * @param itsID
	 * @param picTYPE
	 * @param slotSTATUS
	 * @return
	 * @throws SQLException
	 */
	public static int updateSlotStatusITS(short codeID, String itsID, String picTYPE, short slotSTATUS)
			throws SQLException {
		log.debug("DB_PicCode.updateSlotStatusITS() START");
		int count = 0;

		try {
			if (GlobalVars.isPlatformMode()) {
				count = _updateSlotStatusITS(codeID, itsID, picTYPE, slotSTATUS, false);
//				try {
//					_updateSlotStatusITS(codeID, itsID, picTYPE, slotSTATUS,
//							true);
//				} catch (Exception e) {
//					ErrorHandling.DBError_FB(e);
//				}
			}
		} catch (SQLException e) {
			throw e;
		}

		log.debug("DB_PicCode.updateSlotStatusITS() END");
		return count;
	} // end updateSlotStatusITS

	public DB_PicCode() {
	}

}
