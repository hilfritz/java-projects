/*
 * STEAlreadyRepHandler.java
 * Created on September 15, 2005, 2:53 AM
 */

package ste.sgt.jsp.app.wotrack;

import java.io.IOException;
import java.rmi.RemoteException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.jsp.PageContext;

import psdi.jsp.app.wotrack.AlreadyRepHandler;
import psdi.jsp.beans.MboSetBean;
import psdi.jsp.util.SAContext;
import psdi.jsp.util.Util;
import psdi.util.MXException;

/**
 * 
 * @author Henry Ongkojoyo
 */
public class STEAlreadyRepHandler extends psdi.jsp.app.wotrack.AlreadyRepHandler {
	/*
	 * @Date 15 April 2014
	 */

	/** Creates a new instance of STEAlreadyRepHandler */
	public STEAlreadyRepHandler() {
	}

	public static boolean handleRequest(PageContext pagecontext) throws RemoteException, ServletException, IOException,
			MXException {
		HttpServletRequest httpservletrequest = (HttpServletRequest) pagecontext.getRequest();
		SAContext sacontext = SAContext.get(httpservletrequest);
		MboSetBean mbosetbean = (MboSetBean) sacontext.getValue("rec");

		if (Util.isParam(httpservletrequest, "continue")) {
			return ste.sgt.jsp.app.wotrack.STEChangeStatusHandler.savestatusduplicate(pagecontext);
		}

		if (Util.isParam(httpservletrequest, "cancel")) {
			Util.forward(pagecontext, "main.jsp");
			return true;
		}

		return AlreadyRepHandler.handleRequest(pagecontext);
	}

	private static boolean goback(PageContext pagecontext) throws RemoteException, ServletException, IOException {
		HttpServletRequest httpservletrequest = (HttpServletRequest) pagecontext.getRequest();
		SAContext sacontext = SAContext.get(httpservletrequest);
		HttpSession httpsession = httpservletrequest.getSession(false);

		String s = (String) sacontext.getValue("shPrevious");
		if (s == null) {
			s = (String) httpsession.getAttribute("previousPage");
		}

		if (Util.isParam(httpservletrequest, "continue")) {
			String s1 = (String) sacontext.getValue("shActions");
			if (!Util.isNull(s1)) {
				s = s + "?actions=" + s1;
			}
		}

		Util.forward(pagecontext, s);
		return true;
	}

}
