
package ste.umh.app.common;

import java.rmi.*;
import psdi.util.*;
import psdi.mbo.*;
import psdi.server.*;
import java.util.*;
import psdi.security.UserInfo;
import psdi.server.*;
import psdi.util.*;
import psdi.mbo.custapp.CustomMboRemote;
import psdi.mbo.custapp.CustomMboSetRemote;

import java.io.PrintStream;
import java.rmi.RemoteException;
import psdi.mbo.*;
import psdi.util.MXException;
import java.sql.*;

public class STEFldName  extends MboValueAdapter
{
    
   
	 public STEFldName(MboValue mbovalue)
        throws MXException, RemoteException
    {
        super(mbovalue);
    }  
    
    public void action()
        throws MXException, RemoteException
    {	 
                         
		try{
			MboValue mbovalue = getMboValue();
            Mbo mbo = mbovalue.getMbo();	
			           				
				String s2 = getMboValue("LIST_NAME").getString();				
				if(s2.equalsIgnoreCase("Loctype"))
                {
				String s3 = getMboValue("NAME").getString();				
				s3 = s3.toUpperCase();				
				getMboValue("name").setValue(s3);
				}             
			
		}			
	    catch(Exception e){
			System.out.println(e.toString());
		}       
       super.action(); 
    }
}
