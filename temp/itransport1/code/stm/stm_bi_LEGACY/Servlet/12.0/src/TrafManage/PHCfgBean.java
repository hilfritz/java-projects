package TrafManage;

import javax.naming.*;

import java.sql.*;

import javax.sql.*;

import java.io.*;

import TrafManage.*;

/**
 * <h2>Compass travel application</h2>
 * <p>This class ia a JavaBean that compass travel JSPs
 * use to encapsulate information for a trip.</p>
 */
public class PHCfgBean implements Serializable {

    private String siteID;
    private String SignalGroup;
    private String SigGrp1;
    private String ArmPH1;
    private String ArmPH2;
    private String ArmPH3;
    private String ArmPH4;
    private int TotalPH;
    private String[] SigGrpNo = { "0", "0", "0", "0" };

    /**
     * Sets the trip ID
     * @param tripId - Trip ID
     */
    public void setsiteID(String siteID) {
        this.siteID = siteID;
        retrieve(siteID);
    }

    /**
     * Retrieves the trip ID
     */
    public String getsiteID() {
        return siteID;
    }

    /**
     * Retrieves the trip name
     */
    public String getSignalGroup() {
        return SignalGroup;
    }

    public String getSigGrp1() {
        return SigGrp1;
    }

    public String getArmPH1() {
        return ArmPH1;
    }

    public String getArmPH2() {
        return ArmPH2;
    }

    public String getArmPH3() {
        return ArmPH3;
    }

    public String getArmPH4() {
        return ArmPH4;
    }

    /**
     * Retrieves the filename for the image
     */
    public int getTotalPH() {
        return TotalPH;
    }

    /**
     * Retrieves information for a trip and sets instance fields
     * with data from the result set.
     * @param id - Trip ID
     */
    public void retrieve(String id) {
        String ph = "A";
        String strTemp = "";
        int count = 0;

        SignalGroup = "";
        SigGrp1 = "";
        ArmPH1 = "";
        ArmPH2 = "";
        ArmPH3 = "";
        ArmPH4 = "";
        TotalPH = 1;

        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            String url = "jdbc:oracle:thin:@10.66.66.12:1521:TT0103";
            Connection myConn = 
                DriverManager.getConnection(url, "SCOTT", "tiger");
            PreparedStatement ps = null;
            String sql = 
                "SELECT * FROM PHASE_SIGNAL where site_id=".concat(siteID);
            ps = myConn.prepareStatement(sql);

            ResultSet myResultSet = ps.executeQuery();
            while (myResultSet.next()) {
                if (id.equals(myResultSet.getString("SITE_ID"))) {
                    if (ph.equals(myResultSet.getString("PH_NAME"))) {
                        if (TotalPH == 1) {
                            SigGrpNo[count] = myResultSet.getString("SGP_NO");
                            SigGrp1 = SigGrp1.concat(SigGrpNo[count]);
                            ArmPH1 = 
                                    ArmPH1.concat(myResultSet.getString("ARM_TYPE"));
                            ArmPH1 = 
                                    ArmPH1.concat(myResultSet.getString("ARM_ANGLE"));
                        }
                        count = count + 1;
                    } else {
                        if (TotalPH == 1) {
                            SignalGroup = java.lang.Integer.toString(count);
                        } else {
                            strTemp = java.lang.Integer.toString(count);
                            SignalGroup = SignalGroup.concat(strTemp);
                        }
                        count = 1;
                        ph = myResultSet.getString("PH_NAME");
                        TotalPH = TotalPH + 1;
                    }
                }
            }
            myConn.close();

        } catch (SQLException e) {
            e.getMessage();
        } catch (ClassNotFoundException e) {
            e.getMessage();
        }
        strTemp = count + "";
        SignalGroup = SignalGroup.concat(strTemp);
    }
}
