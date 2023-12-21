/*
 * STENavbarHandler.java
 *
 * Created on March 1, 2005, 11:01 AM
 */

package ste.tls.jsp.common;

import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.rmi.RemoteException;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.http.*;
import javax.servlet.jsp.PageContext;
import psdi.app.signature.QuerySetRemote;
import psdi.jsp.beans.MboSetBean;
import psdi.jsp.util.*;
import psdi.mbo.MboAccessInterface;
import psdi.mbo.MboSetRemote;
import psdi.util.MXException;
import psdi.util.MXSession;
import psdi.jsp.common.*;
import psdi.app.workorder.*;

/**
 *
 * @author  Henry Ongkojoyo
 */

public class STENavbarHandler extends NavbarHandler 
{

     	/*
 	 *	EMAS Nav Bar Handler - to manage copy to all function
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_00 $
 	 *	@CVS $Revision: 1.4 $
 	 *	@Date Modified $Date: 2005/06/22 10:00:52 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STENavbarHandler.java,v $
 	 *	@Revision History Revision 1.4  2005/06/22 10:00:52  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STENavbarHandler */
    public STENavbarHandler() {
    }
    
    public static boolean handleRequest(PageContext pagecontext)
        throws RemoteException, IOException, ServletException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        HttpSession httpsession = httpservletrequest.getSession(false);
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        MboSetBean mbosetbean = (MboSetBean)sacontext.getValue("rec");
        MboSetRemote mbosetremote = (MboSetRemote)sacontext.getValue("msrQuery");
        BookmarkSetBean bookmarksetbean = (BookmarkSetBean)sacontext.getValue("bookmarks");
        
        if(Util.isParam(httpservletrequest, "copytoalltask"))
        {
            try{
                copyAllTask (pagecontext);
            }
            catch (MXException e){
                System.out.println("Exception is: " + e);
            }
        }
        
        NavbarHandler thehandler = new NavbarHandler();
        return thehandler.handleRequest(pagecontext);
    }
    
    private static void copyAllTask (PageContext pagecontext)
        throws RemoteException, IOException, ServletException, MXException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        HttpSession httpsession = httpservletrequest.getSession(false);
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        MboSetBean mbosetbean = (MboSetBean)sacontext.getValue("rec");
        
        WORemote woremote = (WORemote) mbosetbean.getMbo();
        WOSetRemote wosetremote = (WOSetRemote) woremote.getChildren();
        if (wosetremote.count() > 0){
            WORemote thefirst = (WORemote) wosetremote.getMbo(0);
            for (int i=1; i<wosetremote.count(); i++)
            {
                WORemote theother = (WORemote) wosetremote.getMbo(i);
                theother.setValue("rectify_status", thefirst.getString("rectify_status"), 11L);
                theother.setValue("problemcode", thefirst.getString("problemcode"), 2L);
                theother.setValue("tsk_causecode", thefirst.getString("tsk_causecode"), 2L);
                theother.setValue("tsk_remedycode", thefirst.getString("tsk_remedycode"), 2L);
                theother.setValue("rmk_ct", thefirst.getString("rmk_ct"), 11L);
            }
        }
        
        mbosetbean.save();
    }
}