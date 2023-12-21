/*
 * STEChangeStatusHandler.java
 *
 * Created on September 16, 2005, 2:31 AM
 */

package ste.das.jsp.app.wotrack;

import java.io.IOException;
import java.rmi.RemoteException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.jsp.PageContext;
import psdi.jsp.beans.*;
import psdi.jsp.common.ResultSetBean;
import psdi.jsp.common.WOActions;
import psdi.jsp.util.*;
import psdi.mbo.MboSetRemote;
import psdi.util.MXException;
import javax.servlet.http.HttpSession;
import psdi.app.workorder.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


/**
 *
 * @author  Henry Ongkojoyo
 */
public class STEChangeStatusHandler extends psdi.jsp.app.wotrack.ChangeStatusHandler 
{
 	/*
 	 *	Das Change Status Handler - to manage change status
 	 *
 	 *	@Author				Henry Ongkojoyo
 	 *	
 	 *	@Delivery Tag $Name: RD119_MAX_03_05 $
 	 *	@CVS $Revision: 1.1 $
 	 *	@Date Modified $Date: 2005/09/16 03:44:49 $
 	 *	@Modify By $Author: henry $
 	 *	@Revision History $Log: STEChangeStatusHandler.java,v $
 	 *	@Revision History Revision 1.1  2005/09/16 03:44:49  henry
 	 *	@Revision History henry20050916:
 	 *	@Revision History STEChangeStatusHandler.java for das. Base development.
 	 *	@Revision History
 	 *	@Revision History Revision 1.3  2005/06/22 09:46:48  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 *	@Revision History Revision 1.2  2005/06/22 09:39:10  henry
 	 *	@Revision History henry20050622:
 	 *	@Revision History added cvs revision history
 	 *	@Revision History
 	 */        
    /** Creates a new instance of STEChangeStatusHandler */
    public STEChangeStatusHandler() {
    }
    
    public static boolean handleRequest(PageContext pagecontext)
        throws RemoteException, ServletException, IOException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        HttpServletResponse httpservletresponse = (HttpServletResponse)pagecontext.getResponse();
        SAContext sacontext = SAContext.get(httpservletrequest);
        javax.servlet.http.HttpSession httpsession = httpservletrequest.getSession(false);
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        MboSetBean mbosetbean = (MboSetBean)sacontext.getValue("rec");
        MboSetBean mbosetbean1 = (MboSetBean)sacontext.getValue("virtualset");
        String s = (String)pagecontext.getAttribute("sys_return_page");
        
        if(!Util.isNull(s))
        {
            if(Util.isParam(httpservletrequest, "set"))
            {
                if(Util.needToAuthenticateForSave(pagecontext, resultsetbean))
                    return true;
            } else
            if(Util.needToAuthenticateForSave(pagecontext, mbosetbean))
                return true;
            resultsetbean.setReturnPage(s);
            String s1 = "false";
            if(mbosetbean.isNewRow())
                WOActions.save(pagecontext);
            try
            {
                if(mbosetbean.getCurrentRow() == -1)
                    mbosetbean.setCurrentRow(0);
                mbosetbean1.setCurrentRow(0);
                if(!Util.isParam(httpservletrequest, "set"))
                    mbosetbean1.setValue("SINGLEWO", "1");
                MboSetRemote mbosetremote = mbosetbean1.getList("status");
                if(mbosetremote.isEmpty())
                {
                    Util.showMessageDialog(pagecontext, "jspmessages", "closestatus");
                    Util.closeActionDialog(pagecontext, httpservletresponse.encodeRedirectURL(resultsetbean.getReturnPage()));
                    return true;
                }
            }
            catch(MXException mxexception1)
            {
                Util.showMessageDialog(pagecontext, mxexception1);
            }
            if(Util.isParam(httpservletrequest, "set"))
                s1 = "true";
            sacontext.putValue("csSet", s1);
            return false;
        }
        if(!Util.isNull((String)sacontext.getValue("return")))
        {
            resultsetbean.setReturnPage((String)sacontext.getValue("return"));
            sacontext.removeValue("return");
            return false;
        }
        if(!Util.isNull((String)sacontext.getValue("stop")))
        {
            sacontext.removeValue("stop");
            return false;
        }
        if(Util.isParam(httpservletrequest, "savestatus"))
            if(Util.needToAuthenticateForAction(pagecontext, mbosetbean1, "savestatus")){
                return false;
            }
            else{
                // check for duplicate workorders
                if (mbosetbean1.getString("status").equalsIgnoreCase("APPR"))
                {
                    try{
                        if (checkforduplicate(pagecontext))
                            return true;
                    }
                    catch (MXException e){
                        System.out.println(e);
                    }
                }
                return savestatus(pagecontext);
            }
        if(Util.isParam(httpservletrequest, "cancelstatus"))
        {
            try
            {
                mbosetbean.reset();
            }
            catch(MXException mxexception)
            {
                Util.showMessageDialog(pagecontext, mxexception);
            }
            Util.closeActionDialog(pagecontext, resultsetbean.getReturnPage());
            return true;
        }
        if(Util.isParam(httpservletrequest, "csconfirmok"))
        {
            Util.closeActionDialog(pagecontext, resultsetbean.getReturnPage());
            return true;
        } else
        {
            return false;
        }
    }
    
    private static boolean checkforduplicate (PageContext pagecontext) throws MXException, RemoteException,
    IOException, ServletException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        HttpServletResponse httpservletresponse = (HttpServletResponse)pagecontext.getResponse();
        SAContext sacontext = SAContext.get(httpservletrequest);
        javax.servlet.http.HttpSession httpsession = httpservletrequest.getSession(false);
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        MboSetBean mbosetbean = (MboSetBean)sacontext.getValue("rec");
        
        MboSetBean mbosetbean1 = (MboSetBean)sacontext.getValue("virtualset");
        String s = (String)pagecontext.getAttribute("sys_return_page");
        ste.das.app.workorder.STEWORemote woremote = (ste.das.app.workorder.STEWORemote)mbosetbean.getMbo();
        psdi.app.workorder.WOSetRemote wosetremote = woremote.getSimilarWorkOrders2();
        
        if(wosetremote == null || wosetremote.isEmpty())
            return false;
        
        sacontext.putValue("woset", wosetremote);
        if(Util.isNull(s))
            s = (String)httpsession.getAttribute("currentPage");
        String s1 = httpservletrequest.getParameter("actions");
        s1 = Util.isNull(s1) ? "" : "?actions=" + s1;
        Util.setReturnPage(pagecontext, s);
        Util.forward(pagecontext, "alreadyreported.jsp" + s1);
        return true;
    }

    private static boolean savestatus(PageContext pagecontext)
        throws RemoteException, ServletException, IOException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        javax.servlet.http.HttpSession httpsession = httpservletrequest.getSession(false);
        HttpServletResponse httpservletresponse = (HttpServletResponse)pagecontext.getResponse();
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        MboSetBean mbosetbean = (MboSetBean)sacontext.getValue("rec");
        MboSetBean mbosetbean1 = (MboSetBean)sacontext.getValue("virtualset");
        MboSetBean thesetbean = (MboSetBean)sacontext.getValue("rec");
        try
        {
            Object obj = null;
            if(isSet(pagecontext))
            {
                psdi.mbo.MboRemote mboremote = resultsetbean.getMbo(0);
                mbosetbean1.save(mboremote);
                MXException amxexception[] = mbosetbean1.getMboSet().getWarnings();
                String s1 = startOfMessage;
                if(amxexception != null)
                {
                    stripWarnings(amxexception, "access", "samestatus");
                    s1 = createStatusText(amxexception, httpservletrequest);
                    sacontext.putValue("csMessage", s1);
                }
                if(amxexception == null || s1.equals(startOfMessage))
                {
                    Util.showNavBarMessage(pagecontext, "jspmessages", "allStatusChange");
                    resultsetbean.reset();
                    Util.closeActionDialog(pagecontext, httpservletresponse.encodeRedirectURL(resultsetbean.getReturnPage()));
                    return true;
                } else
                {
                    sacontext.putValue("stop", "true");
                    pagecontext.forward("changestatusconfirm.jsp");
                    resultsetbean.reset();
                    return true;
                }
            }
            
            mbosetbean1.save();
            String s = startOfMessage;
            MXException amxexception1[] = mbosetbean1.getMboSet().getWarnings();
            
            if(amxexception1 != null)
            {
                s = createStatusText(amxexception1, httpservletrequest);
                sacontext.putValue("csMessage", s);
            }
            if(amxexception1 == null || s.equals(startOfMessage))
            {
                String url = httpservletresponse.encodeRedirectURL(resultsetbean.getReturnPage());
                //Util.closeActionDialog(pagecontext, httpservletresponse.encodeRedirectURL(resultsetbean.getReturnPage()));
                //Util.showNavBarMessage(pagecontext, "jspmessages", "statusChanged");
                //ste.umh.jsp.util.STEUtil.showNavBarSpecialMessage(pagecontext, "jspmessages", "statusChanged", thesetbean, url);
                //Util.forward(pagecontext, resultsetbean.getReturnPage());
                Util.sendRedirect(pagecontext, resultsetbean.getReturnPage());
                mbosetbean.reset();
                return true;
            } else
            {
                sacontext.putValue("stop", "true");
                pagecontext.forward("changestatusconfirm.jsp");
                mbosetbean.reset();
                return true;
            }
        }
        catch(MXException mxexception)
        {
            Util.showMessageDialog(pagecontext, mxexception);
        }
        return false;
    }

    private static void stripWarnings(MXException amxexception[], String s, String s1)
    {
        for(int i = 0; i < amxexception.length; i++)
        {
            MXException mxexception = amxexception[i];
            if(mxexception.getErrorGroup().equalsIgnoreCase(s) && mxexception.getErrorKey().equalsIgnoreCase(s1))
                amxexception[i] = null;
            else
            if(mxexception.detail != null && (mxexception.detail instanceof MXException))
            {
                MXException mxexception1 = (MXException)mxexception.detail;
                if(mxexception1.getErrorGroup().equalsIgnoreCase(s) && mxexception1.getErrorKey().equalsIgnoreCase(s1))
                    amxexception[i] = null;
            }
        }

    }

    private static String createStatusText(MXException amxexception[], HttpServletRequest httpservletrequest)
    {
        String s = startOfMessage;
        for(int i = 0; i < amxexception.length; i++)
        {
            MXException mxexception = amxexception[i];
            if(mxexception != null)
            {
                String s1 = Resource.getMessage(httpservletrequest, mxexception);
                boolean flag = mxexception.getErrorKey().toUpperCase().endsWith("STATUSCHANGESUCCESS");
                if(!flag)
                    s = s + "\n" + s1;
            }
        }

        return s;
    }

    public static boolean isSet(PageContext pagecontext)
        throws RemoteException, ServletException, IOException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        String s = (String)sacontext.getValue("csSet");
        return s != null && s.equals("true");
    }
    
    public static boolean savestatusduplicate(PageContext pagecontext)
        throws RemoteException, ServletException, IOException
    {
        HttpServletRequest httpservletrequest = (HttpServletRequest)pagecontext.getRequest();
        SAContext sacontext = SAContext.get(httpservletrequest);
        javax.servlet.http.HttpSession httpsession = httpservletrequest.getSession(false);
        HttpServletResponse httpservletresponse = (HttpServletResponse)pagecontext.getResponse();
        ResultSetBean resultsetbean = (ResultSetBean)sacontext.getValue("set");
        MboSetBean mbosetbean = (MboSetBean)sacontext.getValue("rec");
        MboSetBean mbosetbean1 = (MboSetBean)sacontext.getValue("virtualset");
        MboSetBean thesetbean = (MboSetBean)sacontext.getValue("rec");
        try
        {
            Object obj = null;
            if(isSet(pagecontext))
            {
                psdi.mbo.MboRemote mboremote = resultsetbean.getMbo(0);
                mbosetbean1.save(mboremote);
                MXException amxexception[] = mbosetbean1.getMboSet().getWarnings();
                String s1 = startOfMessage;
                if(amxexception != null)
                {
                    stripWarnings(amxexception, "access", "samestatus");
                    s1 = createStatusText(amxexception, httpservletrequest);
                    sacontext.putValue("csMessage", s1);
                }
                if(amxexception == null || s1.equals(startOfMessage))
                {
                    Util.showNavBarMessage(pagecontext, "jspmessages", "allStatusChange");
                    resultsetbean.reset();
                    Util.closeActionDialog(pagecontext, httpservletresponse.encodeRedirectURL(resultsetbean.getReturnPage()));
                    return true;
                } else
                {
                    sacontext.putValue("stop", "true");
                    pagecontext.forward("changestatusconfirm.jsp");
                    resultsetbean.reset();
                    return true;
                }
            }
            
            mbosetbean1.save();
            String s = startOfMessage;
            MXException amxexception1[] = mbosetbean1.getMboSet().getWarnings();
            
            if(amxexception1 != null)
            {
                s = createStatusText(amxexception1, httpservletrequest);
                sacontext.putValue("csMessage", s);
            }
            if(amxexception1 == null || s.equals(startOfMessage))
            {
                String url = httpservletresponse.encodeRedirectURL(resultsetbean.getReturnPage());
                //Util.closeActionDialog(pagecontext, httpservletresponse.encodeRedirectURL(resultsetbean.getReturnPage()));
                //Util.showNavBarMessage(pagecontext, "jspmessages", "statusChanged");
                //ste.umh.jsp.util.STEUtil.showNavBarSpecialMessage(pagecontext, "jspmessages", "statusChanged", thesetbean, url);
                //Util.forward(pagecontext, resultsetbean.getReturnPage());
                Util.sendRedirect(pagecontext, resultsetbean.getReturnPage());
                mbosetbean.reset();
                return true;
            } else
            {
                sacontext.putValue("stop", "true");
                pagecontext.forward("changestatusconfirm.jsp");
                mbosetbean.reset();
                return true;
            }
        }
        catch(MXException mxexception)
        {
            Util.showMessageDialog(pagecontext, mxexception);
        }
        return false;
    }

    static String startOfMessage = "\n";

}  