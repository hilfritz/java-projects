/*
 * STEActions.java
 *
 * Created on September 2, 2005, 6:26 AM
 */

package ste.tunfort.jsp.app.wotrack;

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

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEActions extends psdi.jsp.app.wotrack.Actions 
{
 	/*
 	 *	TunFort Actions - to manage work order actions
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_16 $
 	 *	@CVS $Revision: 1.7 $
 	 *	@Date Modified $Date: 2006/04/10 04:34:27 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEActions.java,v $
 	 *	@Revision History Revision 1.7  2006/04/10 04:34:27  adji
 	 *	@Revision History adji20060410: Update and modify Follow-up WO method to be able to generate folow-up WO when defect found and follo-up check boxes are ticked
 	 *	@Revision History Additional Check for non-empty schedule date,actual service date and completion date
 	 *	@Revision History
 	 *	@Revision History Revision 1.6  2005/12/14 03:59:13  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.5  2005/12/08 10:09:51  adji
 	 *	@Revision History adji20051208: bug fixing
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/11/17 08:01:28  henry
 	 *	@Revision History henry20051117:
 	 *	@Revision History WF_FCT_01
 	 *	@Revision History additional customization to prevent user from opening WO application that
 	 *	@Revision History does not match the site id
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/10/08 10:19:55  henry
 	 *	@Revision History henry20051008:
 	 *	@Revision History changed the path from tuncte to tunfort
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/09/12 03:28:31  henry
 	 *	@Revision History henry20050912:
 	 *	@Revision History changed the site id indicator from TUNFCT to FCT
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/06 08:30:15  henry
 	 *	@Revision History henry20050906:
 	 *	@Revision History STEActions.java for FCT. Base development.
 	 *	@Revision History
 	 */        
    
    public static boolean initializeapplication(PageContext pagecontext)
        throws RemoteException, IOException, ServletException
    {
        psdi.jsp.app.wotrack.Actions theaction = new psdi.jsp.app.wotrack.Actions();
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        String currentapps = Util.getApp(pagecontext);
//        System.out.println("current app2: " + currentapps);
//        System.out.println("uri2: " + httpservletrequest.getRequestURI());
//        System.out.println("current page2: " + Util.getCurrentPage(pagecontext));
        
        SAContext sacontext = SAContext.get(httpservletrequest);
        HttpSession httpsession = httpservletrequest.getSession(false);
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        
        String currentsite = resultsetbean.getMXSession().getUserInfo().getSite();
//        System.out.println("current site2: " + currentsite);
        
        if (currentapps.equalsIgnoreCase("FCTWOCM") || currentapps.equalsIgnoreCase("FCTWOCON") || currentapps.equalsIgnoreCase("FCTWOPM") )
        {
            if (!currentsite.equals("FCT"))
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
            ste.tunfort.jsp.app.wotrack.STEWorkOrderBean thebean = (ste.tunfort.jsp.app.wotrack.STEWorkOrderBean) wfmbosetbean;
            
            
            // Users have to enter failure class if defect found is selected
            mxexception = thebean.validateDefectFound();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            
            // Users have to fill in schedule date
            mxexception = thebean.validateScheduleDate();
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

}

