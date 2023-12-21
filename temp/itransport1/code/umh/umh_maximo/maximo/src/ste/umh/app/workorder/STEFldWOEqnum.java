

package ste.umh.app.workorder;

import java.rmi.RemoteException;
import java.util.Date;
import psdi.app.equipment.FldEqnum;
import psdi.mbo.*;
import psdi.server.*;
import psdi.util.MXApplicationException;
import psdi.util.MXException;
import psdi.app.workorder.*;
import java.sql.*;

public class STEFldWOEqnum extends FldEqnum
{
    
    /*
 	 *	This class is called when the equipment code on a work order record is populated
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_10 $
 	 *	@CVS $Revision: 1.6 $
 	 *	@Date Modified $Date: 2005/12/09 03:36:43 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEFldWOEqnum.java,v $
 	 *	@Revision History Revision 1.6  2005/12/09 03:36:43  henry
 	 *	@Revision History adji20051209: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/12/02 10:30:43  henry
 	 *	@Revision History adji20051202: updating changes on connection properties
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/11/30 11:05:57  henry
 	 *	@Revision History adji20051130: added default data to reported failure class
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/11/29 09:21:11  henry
 	 *	@Revision History adji20051129: update related data based on location and equipment
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 10:11:59  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    public STEFldWOEqnum(MboValue mbovalue)
        throws MXException
    {
        super(mbovalue);
    }
    
    public void validate()
        throws MXException, RemoteException
    {
    	
        super.validate();
        
        /*
         *	Auto Populate the location based on the equipment id
         */
         
        
		try{
			
			String sEqnum = getMboValue("eqnum").getString();
			String sOrgID = getMboValue("orgid").getString();
			String sSiteid = getMboValue("siteid").getString();
			String srept_failurecode = getMboValue("rept_failurecode").getString();
			String wo9 = getMboValue("wo9").getString();
			Date dt;
			
			if(sEqnum!=null && sEqnum!=""){
				
				Connection connection = null;
				ResultSet rs;   
				
				connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
	            
				Statement stmt = connection.createStatement();
		        
				rs = stmt.executeQuery("select loc_typ,location from maximo.locations where location in(select location from maximo.equipment where eqnum = '"+sEqnum+"' " +
				" and siteid='"+sSiteid+"' and orgid='"+sOrgID+"') and siteid='"+sSiteid+"' and orgid='"+sOrgID+"'"); 
				
				
		    	if(rs.next()){			
	//				getMboValue("loc_typ").setValue(rs.getString("loc_typ"));
					getMboValue("LOCATION").setValue(rs.getString("location"));
					
				}
				rs.close();
				rs = null;
				
				rs = stmt.executeQuery("select eqpt_typ,FAILURECODE from maximo.equipment where eqnum='"+sEqnum+"' and siteid='"+sSiteid+"' and orgid='"+sOrgID+"'"); 
				
		    	if(rs.next()){			
					getMboValue("eqpt_typ").setValue(rs.getString("eqpt_typ"));
					getMboValue("eqnum").setValue(sEqnum);
					getMboValue("rept_failurecode").setValue(rs.getString("FAILURECODE"));
					
					
				}
				rs.close();
				rs = null;

				if(wo9.equalsIgnoreCase("TSDWO"))
				{

				rs = stmt.executeQuery("select max(REINST_DT) as dt,to_date(sysdate,'dd/mm/yyyy') as today from maximo.workorder where eqnum='"+sEqnum+"' and siteid='"+sSiteid+"' and orgid='"+sOrgID+"'"); 
				System.out.println("Testing Reinstant Date :" +sEqnum);
		    	if(rs.next()){			
					getMboValue("REINST_DT").setValue(rs.getDate("today"));
					getMboValue("LASTREPAIRDT").setValue(rs.getDate("dt"));
							}
				rs.close();
				rs = null;
				}
				//else {
				//	getMboValue("REINST_DT").setValue("dt");
				//}
								
				if(connection!=null){
					connection.close();
					connection=null;
				}
			}
			
		
		}				
		catch(SQLException e){
			System.out.println(e.toString());
		}
		
        
        
    }

//    public void action()
//        throws MXException, RemoteException
//    {
//        if(!MXServer.getBulletinBoard().isPosted("WO.ApplyingEqLoc"))
//        {
//            MXServer.getBulletinBoard().post("WO.ApplyingEqLoc");
//            try
//            {
//                WO wo = (WO)getMboValue().getMbo();
//                WOSet woset = (WOSet)wo.getThisMboSet();
//                wo.getLocForEq();
//                wo.applyEqLoc();
//            }
//            finally
//            {
//                MXServer.getBulletinBoard().remove("WO.ApplyingEqLoc");
//            }
//        }
//    }

}
