/*
 * MAXReceiveSMS.java
 *
 * Created on January 13, 2005, 10:10 AM
 */

package ste.tls.workflow;

import psdi.mbo.*;
import psdi.app.workorder.*;
import psdi.util.*;
import java.rmi.*;
import psdi.server.*;
import java.net.InetAddress;
import psdi.security.SecurityServiceRemote;
import psdi.util.MXAccessException;
import psdi.util.MXSession;
import psdi.security.*;
import java.text.*;
import java.util.*;
import java.io.*;
import psdi.app.workorder.*;
import psdi.workflow.*;
import java.sql.*;
import oracle.jdbc.driver.*;

/**
 *
 * @author  Henry Ongkojoyo
 */
public class MAXReceiveSMS {
    
    /** Creates a new instance of MAXReceiveSMS */
    public MAXReceiveSMS() {
    }
    
    public static void ReceiveSMS(String wonum, String assignid, String username, String password, String siteid)
        throws MXException, RemoteException
    {
        MXServer mxserver = MXServer.getMXServer();
        
        // connect to mxserver
        MXSession mxsession = MXSession.getSession();
        mxsession.setHost("x2");
        mxsession.setUserName(username);
        mxsession.setPassword(password);
        mxsession.setSite(siteid);
        mxsession.connect();
        
        // get WFAssignment
        WFAssignmentSetRemote wfassignmentsetremote = (WFAssignmentSetRemote)mxsession.getMboSet("WFASSIGNMENT");
        wfassignmentsetremote.setWhere("ASSIGNID='" + assignid + "'");
        WFAssignmentRemote wfassignmentremote = (WFAssignmentRemote)wfassignmentsetremote.getMbo(0);
        
        // get WFAction
        WFActionSetRemote wfactionsetremote = (WFActionSetRemote)mxsession.getMboSet("WFACTION");
        int processid = wfassignmentremote.getInt("processid");
        String processrev = wfassignmentremote.getString("processrev");
        String nodeid = wfassignmentremote.getString("nodeid");
        String sqlquery = "ProcessId = " + processid + "";
        sqlquery += " AND ProcessRev = '" + processrev + "'";
        sqlquery += " AND ActionValue = 'ACCEPT'";
        sqlquery += " AND OwnerNodeId = '" + nodeid + "'";
        wfactionsetremote.setWhere(sqlquery);
        WFActionRemote wfactionremote = (WFActionRemote)wfactionsetremote.getMbo(0);
        
        // get WFInstance
        WFInstanceRemote wfinstanceremote = (WFInstanceRemote)wfassignmentremote.getWFInstance();
        
        // get WFMboRemote
        WFMboRemote wfmbo = wfinstanceremote.getWFMbo();
        
        // complete workflow assignment
        wfmbo.completeWorkflowAssignment(wfassignmentremote.getString("assignid"), wfactionremote.getString("actionid"),
        "acknowledgement from sms");
        wfassignmentsetremote.save();
    }
}
