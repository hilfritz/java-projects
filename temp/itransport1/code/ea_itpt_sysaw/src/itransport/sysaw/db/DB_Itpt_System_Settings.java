package itransport.sysaw.db;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import org.apache.log4j.Logger;

public class DB_Itpt_System_Settings {

    private static final Logger LOG = Logger.getLogger(DB_Itpt_System_Settings.class);

    public static HashMap<String, String> getItptSystemSetting(List<String> names) {
        HashMap<String, String> settings = new HashMap<String, String>();

        SYSAWDBConn conn = null;
        ResultSet rs = null;
        PreparedStatement psmt = null;
        try {
            conn = SYSAWDBConn.getLiveConnection();
            psmt = conn.prepareStatement("select SETTING from dbo.ITPT_SYSTEM_SETTING WHERE NAME = ?");

            for (String name : names) {
                psmt.setString(1, name);
                rs = psmt.executeQuery();

                if (rs.next()) {
                    settings.put(name, rs.getString("SETTING"));
                }
            }

        } catch (Exception ex) {
            LOG.error("Error in getItptSystemSetting", ex);
            settings.clear();
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                }
            }

            if (psmt != null) {
                try {
                    psmt.close();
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

        return settings;
    }

    public static void setItptSystemSetting(HashMap<String, String> settings) {
        SYSAWDBConn conn = null;
        PreparedStatement psmt = null;

        try {
            conn = SYSAWDBConn.getLiveConnection();
            psmt = conn.prepareStatement("UPDATE dbo.ITPT_SYSTEM_SETTING SET SETTING = ? WHERE NAME = ?");

            Iterator<Entry<String, String>> it = settings.entrySet().iterator();
            while (it.hasNext()) {
                Entry<String, String> setting = it.next();
                psmt.setString(1, setting.getValue());
                psmt.setString(2, setting.getKey());
                psmt.executeUpdate();
            }
        } catch (Exception ex) {
            LOG.error("Error in setItptSystemSetting", ex);
        } finally {
            if (psmt != null) {
                try {
                    psmt.close();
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
    }
}
