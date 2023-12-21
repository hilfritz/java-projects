package itransport.sysaw.db;

import java.sql.SQLException;
import java.util.ArrayList;
import oracle.jdbc.OracleResultSet;
import org.apache.log4j.Logger;

public class DB_IR {

    private static final Logger LOG = Logger.getLogger(DB_IR.class);

    public static ArrayList<Ir_Type> getIrTypes() {
        ArrayList<Ir_Type> irTypesResult = new ArrayList<Ir_Type>();

        SYSAWDBConn conn = null;
        OracleResultSet rs = null;
        try {
            conn = SYSAWDBConn.getLiveConnection();
            String sqlStr = "select TYPE_ID, TYPE_DESC from dbo.IR_TYPE order by type_id";
            rs = conn.executeQuery(sqlStr);

            while (rs.next()) {
                irTypesResult.add(new Ir_Type(rs.getInt("TYPE_ID"), rs.getString("TYPE_DESC")));
            }
        } catch (Exception ex) {
            LOG.error("Error in getIrTypes", ex);
            irTypesResult.clear();
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                }
            }

            if (conn != null) {
                try {
                    conn.dbClose();
                } catch (SQLException ex) {
                }
            }
        }

        return irTypesResult;
    }
}
