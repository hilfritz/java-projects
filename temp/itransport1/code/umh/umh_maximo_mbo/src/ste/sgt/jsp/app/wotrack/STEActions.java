/*
 * STEActions.java
 * Created on September 2, 2005, 6:26 AM
 */

package ste.sgt.jsp.app.wotrack;

import java.io.IOException;
import java.rmi.RemoteException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.jsp.PageContext;

import psdi.jsp.beans.WFMboSetBean;
import psdi.jsp.common.ResultSetBean;
import psdi.jsp.common.WOActions;
import psdi.jsp.util.SAContext;
import psdi.jsp.util.Util;
import psdi.util.MXException;

/**
 * 
 * @author Henry Ongkojoyo
 */
public class STEActions extends psdi.jsp.app.wotrack.Actions {
	/*
	 * @Date 15 April 2014
	 */

	public static boolean initializeapplication(PageContext pagecontext) throws RemoteException, IOException,
			ServletException {
		psdi.jsp.app.wotrack.Actions theaction = new psdi.jsp.app.wotrack.Actions();
		HttpServletRequest httpservletrequest = (HttpServletRequest) pagecontext.getRequest();
		String currentapps = Util.getApp(pagecontext);

		SAContext sacontext = SAContext.get(httpservletrequest);
		ResultSetBean resultsetbean = (ResultSetBean) sacontext.getValue("set");

		String currentsite = resultsetbean.getMXSession().getUserInfo().getSite();
		// System.out.println("current site2: " + currentsite);

		if (currentapps.equalsIgnoreCase("SGTWOCM") || currentapps.equalsIgnoreCase("SGTWOCON")
				|| currentapps.equalsIgnoreCase("SGTWOPM")) {
			if (!currentsite.equals("SGT")) {
				Util.showMessageDialog(pagecontext, "steworkorder", "STE_novalidsite");
				Util.sendRedirect(pagecontext, "/maximo/jsp/common/startcenters/startcenter.jsp");
				return true;
			}
		}
		return WOActions.initializeapplication(pagecontext);
	}

	public static boolean status(PageContext pagecontext) throws RemoteException, IOException, ServletException,
			MXException {
		HttpServletRequest httpservletrequest = (HttpServletRequest) pagecontext.getRequest();
		SAContext sacontext = SAContext.get(httpservletrequest);
		HttpSession httpsession = httpservletrequest.getSession(false);
		ResultSetBean resultsetbean = (ResultSetBean) sacontext.getValue("set");
		WFMboSetBean wfmbosetbean = (WFMboSetBean) sacontext.getValue("rec");
		String s = (String) httpsession.getAttribute("currentPage");

		try {
			if (resultsetbean.isSearchPage(s)) {
				if (!Util.isSubsetSelected(resultsetbean)) {
					Util.showMessageDialog(pagecontext, "jspmessages", "table_noselectedrows");
					return false;
				}
				Util.setReturnPage(httpsession, s);
				Util.forward(pagecontext, "changestatus.jsp?set=true&page=" + s);
			} else {
				if (wfmbosetbean.toBeSaved())
					wfmbosetbean.save();

				Util.setReturnPage(httpsession, s);
				Util.forward(pagecontext, "changestatus.jsp");
			}
		} catch (MXException mxexception) {
			Util.showMessageDialog(pagecontext, mxexception);
			return false;
		}
		return true;
	}

	public static boolean route(javax.servlet.jsp.PageContext pageContext) throws java.rmi.RemoteException,
			java.io.IOException, javax.servlet.ServletException {
		HttpServletRequest httpservletrequest = (HttpServletRequest) pageContext.getRequest();
		SAContext sacontext = SAContext.get(httpservletrequest);
		WFMboSetBean wfmbosetbean = (WFMboSetBean) sacontext.getValue("rec");

		if (httpservletrequest.getParameter("actions_src") != null)
			return WOActions.route(pageContext);

		try {
			MXException mxexception = null;
			ste.sgt.jsp.app.wotrack.STEWorkOrderBean thebean = (ste.sgt.jsp.app.wotrack.STEWorkOrderBean) wfmbosetbean;

			// Users have to enter failure class if defect found is selected
			mxexception = thebean.validateDefectFound();
			if (mxexception != null) {
				Util.showMessageDialog(pageContext, mxexception);
				return false;
			}

			// Users have to fill in schedule date
			mxexception = thebean.validateScheduleDate();
			if (mxexception != null) {
				Util.showMessageDialog(pageContext, mxexception);
				return false;
			}

			// Users have to create at least one task WO
			mxexception = thebean.taskExistenceValidate();
			if (mxexception != null) {
				Util.showMessageDialog(pageContext, mxexception);
				return false;
			}

			// Users have to enter at least location id
			mxexception = thebean.mustLocValidate();
			if (mxexception != null) {
				Util.showMessageDialog(pageContext, mxexception);
				return false;
			}

			// Users have to enter a reported failure class
			mxexception = thebean.mustReptFailureValidate();
			if (mxexception != null) {
				Util.showMessageDialog(pageContext, mxexception);
				return false;
			}

			// Contractor's Response Date Validation
			mxexception = thebean.manDateValidate();
			if (mxexception != null) {
				Util.showMessageDialog(pageContext, mxexception);
				return false;
			}

			// CM WO has to be approved before it can be routed
			mxexception = thebean.apprValidate();
			if (mxexception != null) {
				Util.showMessageDialog(pageContext, mxexception);
				return false;
			}

			// PM Date Validation
			mxexception = thebean.actCompPMDTValidate();
			if (mxexception != null) {
				Util.showMessageDialog(pageContext, mxexception);
				return false;
			}

			// CM7_EM_003
			thebean.save();
			// CM7_EM_003

		} catch (MXException m) {
			return false;
		}

		return WOActions.route(pageContext);
	}

}
