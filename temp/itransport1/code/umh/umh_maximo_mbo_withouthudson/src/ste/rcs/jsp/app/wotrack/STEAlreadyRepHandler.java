/*
 * STEAlreadyRepHandler.java
 *
 * Created on September 15, 2005, 3:00 AM
 */ 

package ste.rcs.jsp.app.wotrack;

import java.io.IOException;
import java.rmi.RemoteException;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.jsp.PageContext;
import psdi.jsp.beans.MboSetBean;
import psdi.jsp.common.CommonActions;
import psdi.jsp.common.ResultSetBean;
import psdi.jsp.util.SAContext;
import psdi.jsp.util.Util;
import psdi.mbo.MboSetRemote;
import psdi.util.MXException;
import psdi.jsp.common.ResultSetBean;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEAlreadyRepHandler extends psdi.jsp.app.wotrack.AlreadyRepHandler 
{
 	/*
 	 *	RCS Already Reported Handler - to manage WO duplication check
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_05 $
 	 *	@CVS $Revision: 1.2 $
 	 *	@Date Modified $Date: 2005/09/16 03:12:10 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEAlreadyRepHandler.java,v $
 	 *	@Revision History Revision 1.2  2005/09/16 03:12:10  henry
 	 *	@Revision History henry20050916:
 	 *	@Revision History STEAlreadyRepHandler.java for RCS. Base development.
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/16 03:05:26  henry
 	 *	@Revision History henry20050916:
 	 *	@Revision History STEAlreadyRepHandler.java for J-Eyes. Base development.
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 09:46:48  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 09:38:49  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    /** Creates a new instance of STEAlreadyRepHandler */
    public STEAlreadyRepHandler() {
    }
    
    public static boolean handleRequest(PageContext pagecontext)
        throws RemoteException, ServletException, IOException, MXException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        MboSetBean mbosetbean = (MboSetBean)sacontext.getValue("rec");
        psdi.app.workorder.WORemote thewo = (psdi.app.workorder.WORemote) mbosetbean.getMbo();
        
        if(Util.isParam(httpservletrequest, "continue"))
        {   
            return ste.rcs.jsp.app.wotrack.STEChangeStatusHandler.savestatusduplicate(pagecontext);
        }
        
        if (Util.isParam(httpservletrequest, "cancel"))
        {
            Util.forward(pagecontext, "main.jsp");
            return true;
        }
        
        psdi.jsp.app.wotrack.AlreadyRepHandler thehandler = new psdi.jsp.app.wotrack.AlreadyRepHandler();
        return thehandler.handleRequest(pagecontext);
    }
    
    private static boolean goback(PageContext pagecontext) throws RemoteException, ServletException, IOException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        HttpSession httpsession = httpservletrequest.getSession(false);
        String s = (String)sacontext.getValue("shPrevious");
        if(s == null)
            s = (String)httpsession.getAttribute("previousPage");
        if(Util.isParam(httpservletrequest, "continue"))
        {
            String s1 = (String)sacontext.getValue("shActions");
            if(!Util.isNull(s1))
                s = s + "?actions=" + s1;
        }
        Util.forward(pagecontext, s);
        return true;
    }
    
}