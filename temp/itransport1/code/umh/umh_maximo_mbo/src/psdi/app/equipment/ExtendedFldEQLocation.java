
package psdi.app.equipment;

import java.rmi.RemoteException;
import java.util.Date;
import java.util.Calendar;
import psdi.mbo.MboValue;
import psdi.mbo.MboValueAdapter;
import psdi.util.MXException;
import psdi.util.MXSession;
import psdi.mbo.*;


import psdi.mbo.*;
import java.rmi.*;
import psdi.util.MXException;
import psdi.app.workorder.*;
import psdi.server.MXServer;
import psdi.util.MXApplicationException;
import psdi.security.*;
import java.sql.*;
import java.text.*;


public class ExtendedFldEQLocation extends MboValueAdapter
            
{

    public ExtendedFldEQLocation(MboValue mbovalue)
        throws MXException, RemoteException
    {
        super(mbovalue);
    }

    public void action()
        throws MXException, RemoteException
    {
		
		String result = "";
        int i=1;
		String s5 = getMboValue("location").getString();
		String siteID = getMboValue("siteid").getString();	
       try
		{
		MXServer mxserver = MXServer.getMXServer();
        UserInfo ui = mxserver.getSystemUserInfo();
        Connection conn = mxserver.getDBManager().getConnection(ui.getConnectionKey());
        ResultSet rset = null;       
        String thequery = "select (count(eqnum)+1) as cnt from equipment where location='"+s5+"' and siteid='"+siteID+"' group by location";
        PreparedStatement sqlQuery = conn.prepareStatement(thequery);
        rset = sqlQuery.executeQuery();
        if (rset.next())			
			i = rset.getInt("cnt");
            result = Integer.toString(i);				
			getMboValue("LOC_EQ").setValue(result);
			Statement statement1 = conn.createStatement();
            statement1.executeUpdate("UPDATE locations SET loc_eq=" + result + " where location='"+s5+"' and siteid='"+siteID+"'");
            statement1.close();
		
        rset.close();
        rset = null;
		conn.close();
		}
		catch (SQLException exception)
		{
		}
    }


}