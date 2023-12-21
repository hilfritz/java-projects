
package psdi.app.location;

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


public class ExtendedFldLocLocation extends MboValueAdapter
            
{

    public ExtendedFldLocLocation(MboValue mbovalue)
        throws MXException, RemoteException
    {
        super(mbovalue);
    }

    public void action()
        throws MXException, RemoteException
    {
		System.out.println("Equipent cnt : 1");
		String result = "";
        int i=0;
		String s5 = getMboValue("location").getString();
		String siteID = getMboValue("siteid").getString();
		System.out.println("Equipent cnt : 5"+s5);
		// getMboValue("assignment1").setValue(getMboValue("estimator").getString());
       try
		{
		MXServer mxserver = MXServer.getMXServer();
        UserInfo ui = mxserver.getSystemUserInfo();
        Connection conn = mxserver.getDBManager().getConnection(ui.getConnectionKey());
        ResultSet rset = null;
        System.out.println("Equipent cnt : 3");
        String thequery = "select count(eqnum) as cnt from equipment where location='"+s5+"' and siteid='"+siteID+"' group by location";
        PreparedStatement sqlQuery = conn.prepareStatement(thequery);
        rset = sqlQuery.executeQuery();
        if (rset.next())
			System.out.println("Equipent cnt : 4");
			i = rset.getInt("cnt");
            result = Integer.toString(i);		
			//setValue("LOC_EQ", result); 
			getMboValue("LOC_EQ").setValue(result);

        rset.close();
        rset = null;
		}
		catch (SQLException exception)
		{
		}
    }


}