/*
 * STEActions.java
 *
 * Created on January 10, 2005, 9:40 AM
 */

package ste.tls.jsp.app.wotrack;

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

import java.util.Enumeration;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEActions extends psdi.jsp.app.wotrack.Actions 
{

     	/*
 	 *	EMAS Actions - to manage work order actions
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_11 $
 	 *	@CVS $Revision: 1.17 $
 	 *	@Date Modified $Date: 2005/12/14 08:37:38 $
 	 *	@Modify By $Author: adji $
 	 *	@Revision History $Log: STEActions.java,v $
 	 *	@Revision History Revision 1.17  2005/12/14 08:37:38  adji
 	 *	@Revision History adji20051214: updating changes
 	 *	@Revision History
 	 *	@Revision History Revision 1.16  2005/11/17 08:00:11  henry
 	 *	@Revision History henry20051117:
 	 *	@Revision History WF_FCT_01
 	 *	@Revision History additional customization to prevent user from opening WO application that
 	 *	@Revision History does not match the site id
 	 *	@Revision History
 	 *	@Revision History Revision 1.15  2005/10/08 09:38:22  henry
 	 *	@Revision History henry20051008:
 	 *	@Revision History CM7_EM_003: changed the location of the code
 	 *	@Revision History
 	 *	@Revision History Revision 1.14  2005/10/05 04:09:42  henry
 	 *	@Revision History henry20051005:
 	 *	@Revision History CM7_EM_003: added a code to call the save method everytime users click
 	 *	@Revision History the route button
 	 *	@Revision History
 	 *	@Revision History Revision 1.13  2005/07/22 09:27:11  henry
 	 *	@Revision History henry20050722:
 	 *	@Revision History FF_DL_004: disabled the backdatevalidate method for both CT and MT
 	 *	@Revision History
 	 *	@Revision History Revision 1.12  2005/06/22 09:59:06  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */    
    
    /** Creates a new instance of STEActions */
    public STEActions()
    {
    }
    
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
        
        if (currentapps.equalsIgnoreCase("TSTWO") || currentapps.equalsIgnoreCase("TSTWOCON") || currentapps.equalsIgnoreCase("TSDWO") || currentapps.equalsIgnoreCase("TSTWOPM"))
        {
            if (!currentsite.equals("TLS"))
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
        
        String currentPage = httpservletrequest.getRequestURI();
        if (currentPage.indexOf("telco.jsp") >= 0)
        {
            MXApplicationException mx = new MXApplicationException("steworkorder", "STE_nostatusfromTelco");
            Util.showMessageDialog(pagecontext, mx);
            return false;
        }
        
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
                //Util.openActionDialog(pagecontext, "changestatus.jsp?set=true&page=" + s);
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
            ste.tls.jsp.app.wotrack.STEWorkOrderBean thebean = (ste.tls.jsp.app.wotrack.STEWorkOrderBean) wfmbosetbean;
            
            //CM7_EM_003
            //thebean.save();
            //CM7_EM_003
            
            mxexception = thebean.taskExistenceValidate();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            mxexception = thebean.apprValidate();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            String currentPage = httpservletrequest.getRequestURI();
            if (currentPage.indexOf("telco.jsp") >= 0)
            {
                MXApplicationException mx = new MXApplicationException("steworkorder", "STE_noroutefromTelco");
                Util.showMessageDialog(pageContext, mx);
                return false;
            }
            
            mxexception = thebean.eotDateValidate();
            if (mxexception != null)
            {
                Util.showMessageDialog(pageContext, mxexception);
                return false;
            }
            
            if (thebean.getMbo().getString("wo9").indexOf("TSDWO") >= 0)
                mxexception = thebean.rectifyValidateDL();
            {
                if (mxexception != null)
                {
                    Util.showMessageDialog(pageContext, mxexception);
                    return false;
                }
            }
                
            if (thebean.getMbo().getString("wo9").indexOf("TSTWO") >= 0)
                mxexception = thebean.rectifyValidateTS();
            {
                if (mxexception != null)
                {
                    Util.showMessageDialog(pageContext, mxexception);
                    return false;
                }
            }
                
//            mxexception = thebean.backdateValidate();
//            if (mxexception != null)
//            {
//                Util.showMessageDialog(pageContext, mxexception);
//                return false;
//            }
            
            mxexception = thebean.manDateValidate();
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
