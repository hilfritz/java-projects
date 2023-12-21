/*
 * STEActions.java
 *
 * Created on September 8, 2005, 3:14 AM
 */

package ste.jeyes.jsp.app.wotrack;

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

import java.io.IOException;
import java.io.PrintStream;
import java.net.URLEncoder;
import java.rmi.RemoteException;
import java.util.*;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.http.*;
import javax.servlet.jsp.PageContext;
import psdi.app.doclink.DoclinkServiceRemote;
import psdi.app.report.ReportServiceRemote;
import psdi.app.signature.SignatureServiceRemote;
import psdi.jsp.beans.MboSetBean;
import psdi.jsp.beans.WFMboSetBean;
import psdi.jsp.common.linkdocs.DocTypesBean;
import psdi.jsp.common.linkdocs.MaxAppsBean;
import psdi.jsp.util.*;
import psdi.mbo.*;
import psdi.mbo.MboSet;
import psdi.security.UserInfo;
import psdi.util.*;
import psdi.security.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEActions extends psdi.jsp.app.wotrack.Actions 
{
 	/*
 	 *	J-Eyes Actions - to manage work order actions
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_18 $
 	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2006/04/18 21:18:17 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEActions.java,v $
 	 *	@Revision History Revision 1.5  2006/04/18 21:18:17  adji
 	 *	@Revision History adji20060418: added additional check for defect found and reported failure class
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/12/14 03:53:17  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/11/17 07:59:36  henry
 	 *	@Revision History henry20051117:
 	 *	@Revision History WF_FCT_01
 	 *	@Revision History additional customization to prevent user from opening WO application that
 	 *	@Revision History does not match the site id
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/10/08 10:07:49  henry
 	 *	@Revision History henry20051008:
 	 *	@Revision History changed the path name from tuncte to jeyes
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/09 07:17:36  henry
 	 *	@Revision History henry20050909:
 	 *	@Revision History STEActions.java for J-Eyes. Base development.
 	 *	@Revision History
 	 */        
    
    public static boolean initializeapplication(PageContext pagecontext)
        throws RemoteException, IOException, ServletException
    {
        psdi.jsp.app.wotrack.Actions theaction = new psdi.jsp.app.wotrack.Actions();
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        String currentapps = Util.getApp(pagecontext);
        
        SAContext sacontext = SAContext.get(httpservletrequest);
        HttpSession httpsession = httpservletrequest.getSession(false);
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        
        String currentsite = resultsetbean.getMXSession().getUserInfo().getSite();
        
        if (currentapps.equalsIgnoreCase("JEYEWOCM") || currentapps.equalsIgnoreCase("JEYWOCON") || currentapps.equalsIgnoreCase("JEYEWOPM") )
        {
            if (!currentsite.equals("JEYES"))
            {
                Util.showMessageDialog(pagecontext, "steworkorder", "STE_novalidsite");
                Util.sendRedirect(pagecontext, "/maximo/jsp/common/startcenters/startcenter.jsp");
                return true;
            }
        }
        return theaction.initializeapplication(pagecontext);
    }
    
    public static boolean status(PageContext pagecontext)
        throws RemoteException, IOException, ServletException, MXException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        HttpSession httpsession = httpservletrequest.getSession(false);
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        WFMboSetBean wfmbosetbean = (WFMboSetBean)sacontext.getValue("rec");
        String s = (String)httpsession.getAttribute("currentPage");
        try
        {
            if(resultsetbean.isSearchPage(s))
            {
                if(!Util.isSubsetSelected(resultsetbean))
                {
                    Util.showMessageDialog(pagecontext, "jspmessages", "table_noselectedrows");
                    return false;
                }
                Util.setReturnPage(httpsession, s);
                Util.forward(pagecontext, "changestatus.jsp?set=true&page=" + s);
            } else
            {
                if(wfmbosetbean.toBeSaved())
                    wfmbosetbean.save();
                
                Util.setReturnPage(httpsession, s);
                Util.forward(pagecontext, "changestatus.jsp");
            }
        }
        catch(MXException mxexception)
        {
            Util.showMessageDialog(pagecontext, mxexception);
            return false;
        }
        return true;
    }

	
    public static boolean route(javax.servlet.jsp.PageContext pageContext)
                     throws java.rmi.RemoteException,
                            java.io.IOException,
                            javax.servlet.ServletException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pageContext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        HttpSession httpsession = httpservletrequest.getSession(false);
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        WFMboSetBean wfmbosetbean = (WFMboSetBean)sacontext.getValue("rec");
        psdi.jsp.common.WOActions thewoactions = new psdi.jsp.common.WOActions();
        
        if (httpservletrequest.getParameter("actions_src") != null)
            return thewoactions.route(pageContext);
        
        try
        {
            MXException mxexception = null;
            ste.jeyes.jsp.app.wotrack.STEWorkOrderBean thebean = (ste.jeyes.jsp.app.wotrack.STEWorkOrderBean) wfmbosetbean;
            
            
            // Users have to enter failure class if defect found is selected
            mxexception = thebean.validateDefectFound();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            
            // Users have to create at least one task WO
            mxexception = thebean.taskExistenceValidate();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            // Users have to enter at least location id
            mxexception = thebean.mustLocValidate();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            // Users have to enter a reported failure class
            mxexception = thebean.mustReptFailureValidate();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            // Contractor's Response Date Validation
            mxexception = thebean.manDateValidate();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            // CM WO has to be approved before it can be routed
            mxexception = thebean.apprValidate();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            // PM Date Validation
            mxexception = thebean.actCompPMDTValidate();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            //CM7_EM_003
            thebean.save();
            //CM7_EM_003
            
        }
        catch (MXException m)
        {
            return false;
        }
        
        return thewoactions.route(pageContext);
    }

/*public static boolean checkduplicate(PageContext pagecontext)
        throws RemoteException, IOException, ServletException, MXException
    {
		

		HttpServletResponse httpservletresponse = (HttpServletResponse)pagecontext.getResponse();
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        HttpSession httpsession = pagecontext.getSession();
        MXSession mxsession = (MXSession)httpsession.getAttribute("MXSession");
        UserInfo userinfo = mxsession.getUserInfo();
        String s = userinfo.getUserName();		

         WFMboSetBean wfmbosetbean = (WFMboSetBean)sacontext.getValue("rec");
			System.out.println("wfmbosetbean = "+wfmbosetbean);		
         WORemote woremote = (WORemote)wfmbosetbean.getMbo();
			System.out.println("woremote = "+woremote);		

		//MboSetBean mbosetbean = (MboSetBean)sacontext.getValue("WPLabor");		
        //String status = mbosetbean.getMbo().getString("status");
		
		//System.out.println("mbosetbean = "+mbosetbean);		
				
				try{		
		//MboSetBean mbosetbean1 = (MboSetBean)sacontext.getValue("virtualset");
        //String s1 = (String)pagecontext.getAttribute("sys_return_page");

		ste.jeyes.app.workorder.STEWORemote steworemote = (ste.jeyes.app.workorder.STEWORemote)woremote;
		//ste.jeyes.app.workorder.STEWORemote woremote = (ste.jeyes.app.workorder.STEWORemote)mbosetbean.getMbo();
		System.out.println("Entering CheckDuplicate .. 5 = "+ steworemote);
        psdi.app.workorder.WOSetRemote wosetremote = steworemote.getSimilarWorkOrders3();
		System.out.println("Entering CheckDuplicate .. 6 = "+wosetremote);
		 if(wosetremote == null || wosetremote.isEmpty())
			 System.out.println("Entering CheckDuplicate .. 7");
            return false;

			
			
		if (status != null && status.trim().equals("WAPPR"))
            return false;

		System.out.println("Status = "+status);

        MboSetRemote mbosetremote = null;
		if (mbosetbean != null)
		{
			mbosetremote = mbosetbean.getMboSet();
		}

		//System.out.println("MBOSetRemote = "+mbosetremote);		
        
		
       }

		catch(Exception e)
		{
			System.out.println(e);
		}
		Util.sendRedirect(pagecontext, "main.jsp");
        return true;

	}    */
	
}