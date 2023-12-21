package itransport.sysaw.db;

import java.sql.*;
import java.util.ArrayList;
import oracle.jdbc.OracleResultSet;
import org.apache.log4j.Logger;

public class HIST_IR {

    private static final Logger LOG = Logger.getLogger(HIST_IR.class);
    private static final ArrayList<String> historicalIrTableNames = new ArrayList<String>();
    private static final ArrayList<String> historicalDeletedIrTableNames = new ArrayList<String>();

    static {
        historicalIrTableNames.add("dbo.HIST_IR");
        historicalIrTableNames.add("dbo.HIST_PARTNER");
        historicalIrTableNames.add("dbo.HIST_IR_ACC");
        historicalIrTableNames.add("dbo.HIST_TOW");
        historicalIrTableNames.add("dbo.HIST_IR_RDWK");
        historicalIrTableNames.add("dbo.HIST_IR_UNATTEND_VEH");
        historicalIrTableNames.add("dbo.HIST_IR_BREAKDOWN");
        historicalIrTableNames.add("dbo.HIST_IR_OBSTACLE");
        historicalIrTableNames.add("dbo.HIST_IR_SLOWTRAF");
        historicalIrTableNames.add("dbo.HIST_IR_WEATHER");
        historicalIrTableNames.add("dbo.HIST_IR_PLANT_FAILURE");
        historicalIrTableNames.add("dbo.HIST_IR_CMD_LOG");
        historicalIrTableNames.add("dbo.HIST_IR_MISC");


        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_PARTNER");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_ACC");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_TOW");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_RDWK");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_UNATTEND_VEH");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_BREAKDOWN");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_OBSTACLE");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_SLOWTRAF");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_WEATHER");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_PLANT_FAILURE");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_CMD_LOG");
        historicalDeletedIrTableNames.add("dbo.HIST_DELETED_IR_MISC");
    }

    private static boolean isDigits(String text) {
        try {
            Integer.parseInt(text);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    public static boolean restoreDeletedIr(int irId) {
        SYSAWDBConn conn = null;
        PreparedStatement ps = null;
        boolean success = false;

        String sqlCopyTemplate = "INSERT INTO %HIST_TABLE_NAME% SELECT * FROM %HIST_DELETED_TABLE_NAME% WHERE IR_ID IN ";
        String sqlDeleteTemplate = "DELETE FROM %HIST_DELETED_TABLE_NAME% WHERE IR_ID IN ";
        try {
            conn = SYSAWDBConn.getHistConnection();
            conn.setAutoCommit(false);

            String relatedIrs = getRelatedIRsAsString(conn, irId);
            LOG.info("relatedIrs=" + relatedIrs);
            sqlCopyTemplate += "(" + relatedIrs + ")";
            sqlDeleteTemplate += "(" + relatedIrs + ")";

            for (int i = 0; i < historicalDeletedIrTableNames.size(); i++) {
                String sqlCopyQuery = sqlCopyTemplate.replace("%HIST_TABLE_NAME%", historicalIrTableNames.get(i)).replace("%HIST_DELETED_TABLE_NAME%", historicalDeletedIrTableNames.get(i));
                ps = conn.prepareStatement(sqlCopyQuery);
                int copyCount = conn.executeUpdatePStmt(ps);
                ps.close();
                LOG.info("Copied " + copyCount + " records from " + historicalDeletedIrTableNames.get(i) + " to " + historicalIrTableNames.get(i));

                String sqlDeleteQuery = sqlDeleteTemplate.replace("%HIST_DELETED_TABLE_NAME%", historicalDeletedIrTableNames.get(i));
                ps = conn.prepareStatement(sqlDeleteQuery);
                int deleteCount = conn.executeUpdatePStmt(ps);
                LOG.info("Deleted " + deleteCount + " records from " + historicalDeletedIrTableNames.get(i));
                ps.close();
            }

            conn.commit();
            success = true;
        } catch (Exception e) {
            LOG.error("Error in restoreDeletedIrL irId=" + irId, e);
            success = false;
            if (conn != null) {
                conn.rollback();
            }
        } finally {
            if (conn != null) {
                try {
                    conn.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in restoreDeletedIr()."
                            + e.getMessage(), e);
                }
            }
        }

        return success;
    }

    private static String getRelatedIRsAsString(SYSAWDBConn conn, int irId) throws SQLException {
        String sqlQuery = "SELECT IR_ID FROM dbo.HIST_DELETED_IR WHERE DISPLAY_IR_ID = ?";
        PreparedStatement psmt = conn.prepareStatement(sqlQuery);
        psmt.setInt(1, irId);
        ResultSet rs = psmt.executeQuery();

        String result = String.valueOf(irId);
        while (rs.next()) {
            result += "," + rs.getInt("IR_ID");
        }

        return result;
    }

    public static ArrayList<Incident> getDeletedIRs(String irId, String zoneId, String roadName) {
        ArrayList<Incident> irList = new ArrayList<Incident>();
        SYSAWDBConn conn = null;
        OracleResultSet rs = null;
        String sqlQuery = "SELECT * FROM dbo.HIST_DELETED_IR %CONDITION% ORDER BY IR_ID DESC";
        try {
            conn = SYSAWDBConn.getHistConnection();

            boolean filterByIrId = isDigits(irId);
            boolean filterByZoneId = isDigits(zoneId);
            boolean filterByRoadName = roadName != null && !roadName.trim().isEmpty();

            String constructedConditions = "WHERE DISPLAY_IR_ID < 0";
            if (filterByIrId || filterByZoneId || filterByRoadName) {
                if (filterByIrId) {
                    constructedConditions += " AND IR_ID=" + irId;
                }
                if (filterByZoneId) {
                    constructedConditions += " AND ZONE_ID=" + zoneId;
                }
                if (filterByRoadName) {
                    constructedConditions += " AND ROAD_NAME='" + roadName + "'";
                }

                sqlQuery = sqlQuery.replace("%CONDITION%", constructedConditions);
                LOG.debug("Filter deleted IR List with condition: " + constructedConditions);
            } else {
                sqlQuery = sqlQuery.replace("%CONDITION%", constructedConditions);
                LOG.debug("No Filtering of deleted IR List");
            }

            rs = conn.executeQuery(sqlQuery);
            while (rs.next()) {
                Incident incident = new Incident();
                incident.setIrId(rs.getInt("IR_ID"));
                incident.setZoneId(rs.getInt("ZONE_ID"));
                incident.setType(rs.getByte("TYPE"));
                incident.setStartTime(rs.getTimestamp("START_TIME"));
                incident.setEndTime(rs.getTimestamp("END_TIME"));
                incident.setRoadName(rs.getString("ROAD_NAME"));
                incident.setUpPoint(rs.getFloat("UP_POINT"));
                incident.setDownPoint(rs.getFloat("DN_POINT"));
                incident.setStartXCoor(rs.getDouble("START_X_COOR"));
                incident.setStartYCoor(rs.getDouble("START_Y_COOR"));
                incident.setEndXCoor(rs.getDouble("END_X_COOR"));
                incident.setEndYCoor(rs.getDouble("END_Y_COOR"));
                incident.setDirection(rs.getByte("DIR"));

                irList.add(incident);
            }
            LOG.info("Total deleted IR from Hist DB: " + irList.size());
        } catch (Exception e) {
            LOG.error("Error loading deleted IRs in loadDeletedIRs()", e);
            irList.clear();
        } finally {
            if (conn != null) {
                try {
                    conn.dbClose();
                } catch (Exception e) {
                    LOG.error("Error to close db connection in loadDeletedIRs()."
                            + e.getMessage(), e);
                }
            }
            return irList;
        }
    }
}
