/*
 * STEActions.java
 *
 * Created on September 7, 2005, 4:06 AM
 */

package ste.das.jsp.app.wotrack;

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

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEActions extends psdi.jsp.app.wotrack.Actions 
{
 	/*
 	 *	Das Actions - to manage work order actions
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_18 $
 	 *	@CVS $Revision: 1.5 $
 	 *	@Date Modified $Date: 2006/04/18 21:17:41 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEActions.java,v $
 	 *	@Revision History Revision 1.5  2006/04/18 21:17:41  adji
 	 *	@Revision History adji20060418: added additional check for defect found and reported failure class
 	 *	@Revision History
 	 *	@Revision History Revision 1.4  2005/12/14 03:56:24  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/11/17 08:00:28  henry
 	 *	@Revision History henry20051117:
 	 *	@Revision History WF_FCT_01
 	 *	@Revision History additional customization to prevent user from opening WO application that
 	 *	@Revision History does not match the site id
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/10/08 10:14:33  henry
 	 *	@Revision History henry20051008:
 	 *	@Revision History changed the path from tuncte to das
 	 *	@Revision History
 	 *	@Revision History Revision 1.1  2005/09/09 07:14:13  henry
 	 *	@Revision History henry20050909:
 	 *	@Revision History STEActions.java for Das. Base development.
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
        System.out.println("DAS STEActions");
        if (currentapps.equalsIgnoreCase("DASWOCM") || currentapps.equalsIgnoreCase("DASWOCON") || currentapps.equalsIgnoreCase("DASWOPM") )
        {
            if (!currentsite.equals("DAS"))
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
            ste.das.jsp.app.wotrack.STEWorkOrderBean thebean = (ste.das.jsp.app.wotrack.STEWorkOrderBean) wfmbosetbean;
            
            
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

}
