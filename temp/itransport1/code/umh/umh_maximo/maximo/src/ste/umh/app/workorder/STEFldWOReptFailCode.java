/*
 * STEFldWOReptFailCode.java
 *
 * Created on January 25, 2005, 8:37 AM
 */

package ste.umh.app.workorder;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.MXException;
import psdi.app.workorder.*;
import psdi.app.failure.*;

import java.io.IOException;
import java.rmi.RemoteException;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.http.*;
import javax.servlet.jsp.PageContext;
import psdi.app.workorder.*;
import psdi.jsp.beans.*;
import psdi.jsp.common.ResultSetBean;
import psdi.jsp.common.WOActions;
import psdi.jsp.util.SAContext;
import psdi.jsp.util.Util;
import psdi.mbo.MboRemote;
import psdi.mbo.MboSetRemote;
import psdi.util.MXException;
import psdi.util.MXApplicationException;

import java.rmi.RemoteException;
import java.util.Date;
import java.util.Calendar;
import psdi.mbo.MboValue;
import psdi.mbo.MboValueAdapter;
import psdi.util.MXException;
import psdi.util.MXSession;
import psdi.mbo.*;

import java.io.PrintStream;
import java.sql.*;
import java.util.Vector;
import psdi.security.UserInfo;
import psdi.util.MXApplicationException;
import java.rmi.*;
import psdi.util.MXException;
import psdi.app.workorder.*;
import psdi.server.MXServer;
import psdi.security.*;
import java.sql.*;
import java.text.*;
import  psdi.app.workorder.WOSetRemote;
import psdi.app.workorder.virtual.ShowTasksSet;
import psdi.mbo.DBShortcut;
import psdi.mbo.FauxMboSet;
import psdi.mbo.HierarchicalMboRemote;
import psdi.mbo.Mbo;
import psdi.mbo.MboAccessInterface;
import psdi.mbo.MboRemote;
import psdi.mbo.MboServerInterface;
import psdi.mbo.MboSet;
//import psdi.mbo.MboSetRemote;

import psdi.mbo.*;
import psdi.mbo.Mbo;
import java.util.*;
import psdi.app.workorder.*;
import psdi.app.po.*;
import psdi.app.labor.*;
import psdi.app.failure.*;
import psdi.app.location.*;
import psdi.app.equipment.*;
import psdi.app.system.*;
import oracle.jdbc.driver.*;
import psdi.workflow.*;
import psdi.app.servicecontract.*;
import ste.umh.app.cop.*;
import psdi.mbo.MboRemote;

import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.server.MXServer;
import psdi.util.*;
import psdi.app.failure.*;
import psdi.app.workorder.*;


import psdi.util.MXException;
import psdi.util.MXSession;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEFldWOReptFailCode extends MAXTableDomain 
{

     	/*
 	 *	This class is called when the reported failure class on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/06/22 10:11:59 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldWOReptFailCode.java,v $
 	 *	@Revision History Revision 1.4  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEFldWOReptFailCode */
    public STEFldWOReptFailCode(MboValue mbovalue)
    {
        super(mbovalue);
        setRelationship("FAILURELIST", "failurecode=:rept_failurecode");
        setListCriteria("parent is null");
        setErrorMessage("steworkorder", "STE_novalidreptfailurecode");
    }

	

	public void action()
        throws MXException, RemoteException
    {
        //FailureReportSet failurereportset = (FailureReportSet)getMboValue().getMbo().getMboSet("FAILUREREPORT");
        //failurereportset.reflectFailureClass();
        MboValue mbovalue = getMboValue("rept_problemcode");
        mbovalue.setValueNull(11L);
        mbovalue.setFlag(7L, getMboValue().isNull());
        
		
		
        MboValue wo5value = getMboValue("wo5");
        wo5value.setValue(getCodefromFailureClass( getMboValue().getString().trim(), getMboValue("woeq2").getString() ));
		
		String result = "";
        int i=1;	
		
		
		String siteID = getMboValue("siteid").getString();
		String wotype = getMboValue("worktype").getString();
		String s5 = getMboValue("location").getString();
		//System.out.println("FAIL Parent Location : "+s5);
		String s6 = getMboValue("intersec_num").getString();
		System.out.println("FAIL Parent Insert Num : "+s6);
		String s7 = getMboValue("rept_failurecode").getString();
		//System.out.println("FAIL Parent Fail : "+s7);
		String s9 = getMboValue("chkduplicate").getString();
		//System.out.println(" Check Duplicate : "+s9);
		String woNum = getMboValue("wonum").getString();
		//System.out.println("FAIL Wonum : "+woNum);	
		String wo9 = getMboValue("wo9").getString();
		
		
		String sa5="";		
		
				
		try
		{
			if(siteID.equals("TLS") && wotype.equals("CM") && s7 != null && wo9.equalsIgnoreCase("TSTWO"))
			{
       					 
		   		 WO wo = (WO)getMboValue().getMbo();				 
				 String thecode = "";
				 String woonum="";
				 String pare="";
				 WOSetRemote wosetremote = (WOSetRemote) wo.getMboSet("WO_PARENT");
				 				
				MXServer mxserver = MXServer.getMXServer();
		        UserInfo ui = mxserver.getSystemUserInfo();
		        Connection conn = mxserver.getDBManager().getConnection(ui.getConnectionKey());
		        ResultSet rset = null;       
		       
				/*String thequery = "select count(a.location) as cnt,rtrim (xmlagg (xmlelement (e, a.wonum || ',')).extract ('//text()'), ',') wonum  "+
										"from workorder a where a.siteid='TLS' and a.location='"+s5+"' and a.intersec_num='"+s6+"'  and a.status not in ('CLOSE', 'CAN', 'COMP') "+
										" and a.rept_failurecode='"+s7+"' and a.worktype='CM' "; */
		
				String thequery = "select *  from ( "+
									"select p.wonum as wonum,count(a.location) as cnt,NVL(a.rept_failurecode,' ') as failcode,a.reportdate as dt,a.rept_problemcode as remedycode "+
										"from workorder a, workorder p where a.parent = p.wonum and a.siteid='TLS' and a.location='"+s5+"' and a.intersec_num='"+s6+"'  "+
											"and a.status not in ('CLOSE', 'CAN', 'COMP') and a.rept_failurecode='"+s7+"' and a.worktype='CM' "+
												"group by p.wonum,a.rept_failurecode,a.reportdate,a.rept_problemcode  order by p.wonum desc ) where rownum=1 "; 
		
		        PreparedStatement sqlQuery = conn.prepareStatement(thequery);
		        rset = sqlQuery.executeQuery();

				if (rset.next()) 
				{			
					i = rset.getInt("cnt");
						if(i > 0)							
						{
							woonum = rset.getString("wonum");
							String failcode = rset.getString("failcode");
							String remedycode = rset.getString("remedycode");
							//Date dt = rset.getDate("dt");
							//System.out.println("Remedy code 1" +remedycode);
							if(remedycode == null || remedycode.equals("") || remedycode.equals("null"))
							{
								remedycode="";
								//System.out.println("Remedy code 2" +remedycode);
							}
							else
								{
								remedycode=remedycode;
								//System.out.println("Remedy code 3" +remedycode);
							}
		
							SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
							Date thedate = rset.getTimestamp("dt");
							//Calendar thecalendar = new GregorianCalendar();
							//thecalendar.setTime(thedate);
							String querydate = sdf.format(thedate);				
		
		
							//System.out.println("Duplicate date"+querydate);
							getMboValue("duplicatemsg").setValue(""+woonum+";"+remedycode+";"+querydate+"");
							//getMboValue("duplicatemsg").setValue("Duplicate Wo(S) Already Exist 1234567891012345");
							String s8 = getMboValue("duplicatemsg").getString();
		                   	//throw new MXApplicationException("", "Duplicate Wo(S) Already Exists :"+ woonum+"");					
								
						 }
				}
		        else
		        {
					System.out.println("clearing message");
		        	getMboValue("duplicatemsg").setValue("");	
		        }		
		
		        rset.close();
		        rset = null;
				conn.close();
			}
			else {
				System.out.println("clearing message");
				getMboValue("duplicatemsg").setValue("");					
			}
		
	    }
		catch (SQLException exception)
			{
			}
    }
    
    protected String getCodefromFailureClass(String failurecode, String theparent) throws MXException, RemoteException
    {
        WO wo = (WO)getMboValue().getMbo();
        String thecode = "";
		
        FailureListSetRemote failurelistsetremote = (FailureListSetRemote) wo.getMboSet("WO_FailureList");
        if (theparent != "")
            failurelistsetremote.setWhere("failurecode='" + failurecode + "' and parent = '" + theparent + "'  ");
        else
            failurelistsetremote.setWhere("failurecode='" + failurecode + "'");
        failurelistsetremote.reset();
        FailureListRemote failurelistremote = (FailureListRemote) failurelistsetremote.getMbo(0);
        thecode = String.valueOf(failurelistremote.getInt("failurelist"));
		return thecode;
    }
}