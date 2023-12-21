package itransport.sysaw.db;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import oracle.jdbc.OracleResultSet;
import org.apache.log4j.Logger;

public class DB_Equipment {

    private static final Logger LOG = Logger.getLogger(DB_Equipment.class);
    public static final String SYSTEM_EA = "EA";
    public static final String SYSTEM_EMAS = "EMAS";

    public static ArrayList<Equipment> getMismatchEquipments() {
        ArrayList<Equipment> mismatchEquipments = new ArrayList<Equipment>();
        SYSAWDBConn conn = null;
        try {
            conn = SYSAWDBConn.getLiveConnection();

            mismatchEquipments.addAll(getMismatchEmasEquipments(conn));
            mismatchEquipments.addAll(getMismatchEaEquipments(conn));
            LOG.info("Total mismatch equipments detected: " + mismatchEquipments.size());
        } catch (Exception ex) {
            LOG.error("Error in getMismatchEquipments", ex);
            mismatchEquipments.clear();
        } finally {
            if (conn != null) {
                try {
                    conn.dbClose();
                } catch (SQLException ex) {
                    LOG.error("Error in closing db connection", ex);
                }
            }
        }

        return mismatchEquipments;
    }

    private static ArrayList<Equipment> getMismatchEmasEquipments(SYSAWDBConn conn) throws SQLException {
        ArrayList<Equipment> mismatchEquipments = new ArrayList<Equipment>();

        String sqlQuery = "select eqt_id from GISDBO.GIS_FELS_TRAFFIC_ATTR where eqt_type in ('wcs', 'dtt') and eqt_id not in (select equip_id from dbo.emas_equip_mapping)";
        OracleResultSet rs = conn.executeQuery(sqlQuery);

        while (rs.next()) {
            Equipment equipment = new Equipment();
            equipment.setSystem(SYSTEM_EMAS);
            equipment.setEquipmentId(rs.getString("eqt_id"));

            mismatchEquipments.add(equipment);
        }
        rs.close();

        return mismatchEquipments;
    }

    private static ArrayList<Equipment> getMismatchEaEquipments(SYSAWDBConn conn) throws SQLException {
        ArrayList<Equipment> mismatchEquipments = new ArrayList<Equipment>();

        String sqlQuery = "select eqpt_code from dbo.eac_equipment where eqpt_typ = 'DET' and eqpt_code not in (select equip_id from dbo.eac_equip_mapping)";
        OracleResultSet rs = conn.executeQuery(sqlQuery);

        while (rs.next()) {
            Equipment equipment = new Equipment();
            equipment.setSystem(SYSTEM_EA);
            equipment.setEquipmentId(rs.getString("eqpt_code"));

            mismatchEquipments.add(equipment);
        }
        rs.close();

        return mismatchEquipments;
    }

    public static boolean assignLinkIdToEquipment(Equipment equipment) {
        boolean result = false;
        SYSAWDBConn conn = null;
        PreparedStatement psmt = null;

        try {
            conn = SYSAWDBConn.getLiveConnection();
            conn.setAutoCommit(false);

            if (SYSTEM_EMAS.equals(equipment.getSystem())) {
                psmt = conn.prepareStatement("INSERT INTO dbo.emas_equip_mapping (EQUIP_ID, LINK_ID) values (?, ?)");
                psmt.setString(1, equipment.getEquipmentId());
                psmt.setInt(2, equipment.getLinkId());
            } else if (SYSTEM_EA.equals(equipment.getSystem())) {
                psmt = conn.prepareStatement("INSERT INTO dbo.eac_equip_mapping (EQUIP_ID, LINK_ID) values (?, ?)");
                psmt.setString(1, equipment.getEquipmentId());
                psmt.setInt(2, equipment.getLinkId());
            } else {
                throw new Exception("Unknown system: " + equipment.getSystem());
            }

            psmt.executeUpdate();
            conn.commit();
            result = true;
        } catch (Exception ex) {
            LOG.error("Error in assignLinkIdToEquipment", ex);
            if (conn != null) {
                conn.rollback();
            }
            result = false;
        } finally {
            if (psmt != null) {
                try {
                    psmt.close();
                } catch (SQLException ex) {
                    LOG.error("Error in closing prepared statement", ex);
                }
            }

            if (conn != null) {
                try {
                    conn.dbClose();
                } catch (SQLException ex) {
                    LOG.error("Error in closing db connection", ex);
                }
            }
        }

        return result;
    }
}
