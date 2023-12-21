/*
 * STEWO.java
 *
 * Created on December 8, 2004, 3:11 PM
 */

package ste.umh.app.workorder;

import psdi.mbo.*;
import java.rmi.*;
import java.util.*;
import java.util.Date;
import psdi.util.MXException;
import psdi.app.workorder.*;
import psdi.app.po.*;
import psdi.app.labor.*;
import psdi.server.MXServer;
import psdi.util.MXApplicationException;
import psdi.security.*;
import java.sql.*;
import java.text.*;

//import psdi.jsp.common.*;
/**
 *
 * @author  henry
 */
public class STEWO extends WO implements STEWORemote 
{
     	/*
 	 *	Generic Work Order Class
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/06/22 10:12:00 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEWO.java,v $
 	 *	@Revision History Revision 1.2  2005/06/22 10:12:00  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEWO */
    public STEWO(MboSet ms) throws MXException, RemoteException
    {
        super(ms);
    }
        
    public void modify() throws MXException, RemoteException{
        super.modify();
    }
    
    protected void setFieldEditibilityFlags() throws MXException, RemoteException{
        super.setFieldEditibilityFlags();
        /*
        if(isNew())
        {
            setFieldFlag("Location", 7L, true);
            setFieldFlag("Agency", 7L, true);
        }
        else if (getString("Location").trim().equals(""))
        {
            setFieldFlag("Location", 7L, true);
        }
        else if (getString("Agency").trim().equals(""))
        {
            setFieldFlag("Agency", 7L, true);
        }
        else if (!getString("Location").trim().equals(""))
        {
            setFieldFlag("Location", 7L, true);
        }
        else if (!getString("Agency").trim().equals(""))
        {
            setFieldFlag("Agency", 7L, true);
        }
         */        
    }
    
    public void save() throws MXException, RemoteException
    {
        WORemote woremote = (WORemote) super.getWOforWonum(getString("wonum"));
        //MAXSendWO.SendWO(woremote);
        super.save();
    }
        
    public WOSetRemote getSimilarWorkOrders() throws MXException, RemoteException{
        if(!toBeAdded())
            return null;
        if(isNull("Location"))
            throw new MXApplicationException("workorder", "STE_MustLocation");
        if(isNull("ProblemCode"))
            return null;
        boolean flag = getMboServer().getMaxVar().getBoolean("SHOWDUPATLOC", getUserInfo());
        boolean flag1 = getMboServer().getMaxVar().getBoolean("SHOWDUPWITHEQ", getUserInfo());
        if(!flag && !flag1)
            return null;
        boolean flag2 = flag && !isNull("location");
        boolean flag3 = flag1 && !isNull("eqnum");
        if(!flag2 && !flag3)
            return null;
        String as[] = {
            "CLOSE", "CAN", "COMP"
        };
        String s = getTranslator().toExternalList("WOSTATUS", as);
        String s1 = "status not in (" + s + ") and failurecode = :failurecode ";
        String s2;
        if(flag2 && flag3)
            s2 = "and (eqnum = :eqnum or location = :location) ";
        else
        if(flag2)
            s2 = "and location = :location";
        else
            s2 = "and eqnum = :eqnum";
        String s3 = s1 + s2 + " and wonum !=:wonum";
        WO wo = this;
        
        s3 = s3 + " and WORKTYPE = 'CM' ";
        String querydate = " and ReportDate > (to_date ('" + calculateDate_String() + "', 'yyyy/mm/dd HH24:MI:SS'))";
        s3 = s3 + querydate;
        
        return (WOSetRemote)wo.getMboSet("$similarWOs", "WORKORDER", s3);
    }
    
    private String calculateDate_String() throws MXException, RemoteException{
        int duration = 0;
        int dayhours = 1;
        try{
            duration = getIntfromMaxVars("DUPLI_DURATION");
            dayhours = getIntfromMaxVars("DUPLI_DAYHOURS");
        }
        catch (SQLException e){
            System.out.println(e);
        }
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        Date thedate = getDate("ReportDate");
        Calendar thecalendar = new GregorianCalendar();
        thecalendar.setTime(thedate);
        thecalendar.add(thecalendar.DATE, -(duration/dayhours));
        String querydate = sdf.format(thecalendar.getTime());
        
        System.out.println(querydate);
        
        return querydate;
    }
    
    private int getIntfromMaxVars(String varname) throws MXException, RemoteException, SQLException{
        int result = 0;
        MXServer mxserver = MXServer.getMXServer();
        UserInfo ui = mxserver.getSystemUserInfo();
        Connection conn = mxserver.getDBManager().getConnection(ui.getConnectionKey());
        ResultSet rset = null;
        
        String thequery = "SELECT * FROM MAXVARS WHERE VARNAME = '" + varname + "'";
        PreparedStatement sqlQuery = conn.prepareStatement(thequery);
        rset = sqlQuery.executeQuery();
        if (rset.next())
            result = Integer.parseInt(rset.getString("VARVALUE"));
        rset.close();
        rset = null;
        
        return result;
    }
    
}
