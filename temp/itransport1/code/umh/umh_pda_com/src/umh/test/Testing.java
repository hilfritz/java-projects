package umh.test;

import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;


import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.WordUtils;
import org.apache.regexp.RE;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.XMLReaderFactory;

import psdi.app.workorder.WORemote;
import psdi.app.workorder.WOSetRemote;
import psdi.mbo.WFMboRemote;
import psdi.server.MXServer;
import psdi.util.MXSession;
import psdi.workflow.WFActionRemote;
import psdi.workflow.WFActionSetRemote;
import psdi.workflow.WFAssignmentRemote;
import psdi.workflow.WFAssignmentSetRemote;
import psdi.workflow.WFInstanceRemote;
import psdi.workflow.WFNodeRemote;
import psdi.workflow.WFNodeSetRemote;

import org.apache.commons.codec.binary.Base64;
import umh.common.encrypt.DESEncrypt;
import umh.common.encrypt.DESEncryptorFactory;
import umh.common.util.DateUtil;
import umh.common.util.StringUtil;
import umh.common.util.UMHUtil;
import umh.constants.MessageType;
import umh.constants.WorkflowAction;
import umh.constants.WorkorderStatus;
import umh.dao.entity.PDAWoChanges;
import umh.dao.entity.WorkPriority;
import umh.dao.entity.Workorder;
import umh.dao.vo.CMWorkorderDetailVO;
import umh.dao.vo.EquipmentVO;
import umh.dao.vo.UserLoginVO;
import umh.parser.WorkflowStatus;
import umh.parser.WorkflowStatusXMLParser;
import umh.pda.message.Message;
import umh.pda.message.MessageFactory;
import umh.pda.message.impl.LoginMessage;

import net.sf.json.JSONArray;
import net.sf.json.JSONException;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import net.sf.json.JsonConfig;
import net.sf.json.util.PropertyFilter;

import java.util.zip.CRC32;

public class Testing 
{
	public static void main(String args[])
	{
		new Testing().general();
	}

	public void general()
	{
		SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		Calendar cal = new GregorianCalendar();
		cal.setTime(new Date());
		System.out.println(sd.format(cal.getTime()));

		System.out.println(Integer.toBinaryString(0x2));
		System.out.println(StringUtils.leftPad(Integer.toBinaryString(1), 6, '0'));
		
		String qqq = "a/";
		System.out.println(qqq.substring(qqq.indexOf("/")+1, qqq.length()));

		String pass = "";
		byte[] encodepass=null;
		byte[] decodepass=null;
		try {
			encodepass =  Base64.encodeBase64("maxintfusr".getBytes());
			pass = new String(encodepass);

			decodepass =  Base64.decodeBase64("aXRwdHVtaGludGY=".getBytes());
		} catch (Exception e) {
			e.printStackTrace();
		}
        System.out.println("pass = "+pass);
        System.out.println("decodepass = "+new String(decodepass));
	}

	public JSONObject filterFieldName(Object jsonObject, final List excludeFields)
	{
        JsonConfig jsonConfig = new JsonConfig(); 
        jsonConfig.setJsonPropertyFilter( new PropertyFilter() 
        { 
           public boolean apply( Object source, String name, Object value ) 
           { 
               if( excludeFields.contains( name ) ){ 
                  return true; 
               } 
               return false; 
            } 
         }); 

         return (JSONObject) JSONSerializer.toJSON( jsonObject, jsonConfig );
	}

	private Class findSuperclass(Class currentClass, String methodName)
	{
		if (!"java.lang.Object".equalsIgnoreCase(currentClass.getSuperclass().getName()))
		{
			try
			{
				Field field = currentClass.getDeclaredField(methodName);
			}
			catch(java.lang.NoSuchFieldException ne)
			{
				return findSuperclass(currentClass.getSuperclass(), methodName);
			}
		}

		return currentClass;
	}

	public void testSAXParser()
	{
		try {
			Properties props = System.getProperties();
			for(Iterator itr = props.keySet().iterator(); itr.hasNext(); )
			{
				String name = (String) itr.next();
				System.out.println(name + " - "+ props.getProperty(name));
			}

			String fileSeparator = System.getProperty("file.separator");
			String dir = System.getProperty("user.dir");
			dir = StringUtils.replace(dir, "\\", fileSeparator);
			
			System.out.println("filename = "+ dir + fileSeparator + "workflowStatus.xml" );
		    File file = new File( dir + fileSeparator + "workflowStatus.xml" );
		    InputSource src = new InputSource( new FileInputStream( file ) );

			System.out.println( "--- SAX ---" );

			WorkflowStatusXMLParser workflowStatusParser = new WorkflowStatusXMLParser();

			XMLReader rdr = XMLReaderFactory.createXMLReader( "org.apache.crimson.parser.XMLReaderImpl" );
			rdr.setContentHandler( workflowStatusParser );
			rdr.parse( src );

			WorkflowStatus workflowStatus = workflowStatusParser.getWorkflowStatus();

		    workflowStatus.print();

		}
		catch( Exception exc ) 
		{
		    System.err.println( "Exception: " + exc );
		}

	}

	public void testMXServer()
	{
		try
		{
			MXServer mxserver = MXServer.getMXServer();

			MXSession mxsession = MXSession.getSession();
			System.out.println("session = "+ mxsession);
			
			//USR_INT/maxintfusr
            mxsession.setHost("192.168.30.10/MXServer");
	        mxsession.setUserName("USR_INT");
	        mxsession.setPassword("maxintfusr");
	        mxsession.setSite("PGS");
	        mxsession.connect();

		    Date date1 = mxsession.getMXServerRemote().getDate();
		    System.out.println("date1 = "+date1);

		    //EM/11/10000001 -->ACK
		    //EM/11/10000013 --> ACK
		    //EM/11/10000022 -->APPR
		    //EA/11/10000118 --> APPR
		    //EM/11/10001048
		    //EM/11/10001296
	        WOSetRemote wosetremote = (WOSetRemote)mxsession.getMboSet("WORKORDER");
            wosetremote.setWhere("wonum='PGS/11/10000138' or parent='PGS/11/10000138'");
            wosetremote.setOrderBy("PARENT ASC");
            WORemote woremote;
            for(int i = 0; (woremote = (WORemote)wosetremote.getMbo(i)) != null; i++)          
            {
            	String wfid = woremote.getString("WFID");
            	String wonum = woremote.getString("WONUM");
            	String siteid = woremote.getString("SITEID");
            	String status = woremote.getString("STATUS");
            	String userid = "USR_INT";
            	String newStatus = "JOBDONE";

            	//tl_atse, tl_ehew -> contractor
            	//em_cse1

            	wfid = StringUtils.replace(wfid, ",", "");

            	//update status
            	if (WorkorderStatus.APPR.equalsIgnoreCase(status))
            	{
            		woremote.setValue("MAN_ACK_TM", new Date());
            	}
            	else if (WorkorderStatus.ACK.equalsIgnoreCase(status) || WorkorderStatus.EOT.equalsIgnoreCase(status))
            	{
	            	woremote.setValue("MAN_JOBDONE_TM", new Date(), 11L);
	            	woremote.setValue("ENV_COND", "OTHERS", 11L);
	            	woremote.setValue("FAILURECODE", "PG_CMS", 11L);
	            	woremote.setValue("PROBLEMCODE", "CONN", 11L);
	            	woremote.setValue("TSK_CAUSECODE", "LINE_F", 11L);
	            	woremote.setValue("TSK_REMEDYCODE", "CHK_CP", 11L);
	            	woremote.setValue("VER_DT", new Date(), 11L);
	            	woremote.setValue("MT_VERIFY_NAME", "PGCON");
            	}
            	//woremote.setValue("STATUS", "JOBDONE", 11L);

            	//error occured upon routing the workflow if the status has been changed
            	//psdi.util.MXApplicationException: workflow#StatusChangeFailed
            	//woremote.setValue("STATUS", "ACK", 11L);

            	wosetremote.save();

            	if (StringUtils.isEmpty(wfid))
            		continue;

            	String sql = "WFID = "+wfid+" AND RECORDKEY = '"+wonum+"' AND ASSIGNSTATUS='ACTIVE' AND SITEID = '"+siteid+"' AND ASSIGNCODE='"+userid+"'";
            	System.out.println("status => "+status);
            	System.out.println("sql => "+ sql);

            	WFAssignmentSetRemote wfAssignmentSetRemote = (WFAssignmentSetRemote) mxsession.getMboSet("WFASSIGNMENT");
            	wfAssignmentSetRemote.setWhere(sql);
            	WFAssignmentRemote wfAssignmentRemote = (WFAssignmentRemote) wfAssignmentSetRemote.getMbo(0);
            	if (wfAssignmentRemote != null)
            	{
                	WFInstanceRemote wfinstanceremote = wfAssignmentRemote.getWFInstance();

            		String assignID = wfAssignmentRemote.getString("ASSIGNID");
            		assignID = StringUtil.replace(assignID, ",", "");
            		System.out.println("assignID => "+ assignID);

                    int processID = wfAssignmentRemote.getInt("PROCESSID");
                    String processrev = wfAssignmentRemote.getString("PROCESSREV");
                    String nodeid = wfAssignmentRemote.getString("NODEID");

                    String sql1 = "ProcessId = " + processID + "";
                    sql1 = sql1 + " AND ProcessRev = '" + processrev + "'";
                    sql1 = sql1 + " AND ActionValue = 'ACCEPT'";
                    sql1 = sql1 + " AND OwnerNodeId = '" + nodeid + "'";
                    System.out.println("Sql1 => "+ sql1);

                    WFActionSetRemote wfactionsetremote = (WFActionSetRemote)mxsession.getMboSet("WFACTION");
                    wfactionsetremote.setWhere(sql1);

                    WFActionRemote wfactionremote = (WFActionRemote)wfactionsetremote.getMbo(0);
                    if (wfactionremote != null)
                    {
                    	 String actionID = wfactionremote.getString("ACTIONID");
                    	 String memberNodeID = wfactionremote.getString("MEMBERNODEID");
                    	 String OwnerNodeId = wfactionremote.getString("OWNERNODEID");

                    	 System.out.println("actionID => "+ actionID);
                    	 System.out.println("memberNodeID => "+ memberNodeID);
                    	 System.out.println("OwnerNodeId => "+ OwnerNodeId);

                    	 WFMboRemote wfmboremote = wfinstanceremote.getWFMbo();

                    	 String sql2 = "NodeId = " + OwnerNodeId + " AND ProcessId = " + processID + "";
                    	 System.out.println("sql2 => "+ sql2);

                    	 WFNodeSetRemote wfnodesetremote = (WFNodeSetRemote)mxsession.getMboSet("WFNODE");
                    	 wfnodesetremote.setWhere(sql2);

                    	 WFNodeRemote wfnoderemote = (WFNodeRemote)wfnodesetremote.getMbo(0);
                         String title = (wfnoderemote != null) ? wfnoderemote.getString("TITLE") : "";
                         System.out.println("title => "+ title);

                         if ("CHGSTAT".equalsIgnoreCase(title))
                         {
                    		 //wfmboremote.addWorkflowNotification(null, userid, "test "+ wonum, "test "+ wonum);

                        	 wfmboremote.completeWorkflowAssignment(wfAssignmentRemote.getString("ASSIGNID"), wfactionremote.getString("ACTIONID"), "");
                        	 
	                    	 String sql3 = "ProcessId = " + processID + " AND OwnerNodeId = " + memberNodeID + "";
	                    	 System.out.println("sql3 => "+ sql3);

	                    	 WFActionSetRemote wfactionsetremote2 = (WFActionSetRemote)mxsession.getMboSet("WFACTION");
	                         wfactionsetremote2.setWhere(sql3);
	                         WFActionRemote wfactionremote2;
	                         for(int j = 0; (wfactionremote2 = (WFActionRemote)wfactionsetremote2.getMbo(j)) != null; j++)          
				             {
	                        	 String action = wfactionremote2.getString("ACTION");
	                        	 if (WorkorderStatus.JOBDONE.equalsIgnoreCase(newStatus) && 
	                        		 WorkflowAction.WF_JOBDONE.equalsIgnoreCase(action))
	                        	 {
	                        		 actionID = wfactionremote2.getString("ACTIONID");
	    	                         System.out.println("selection actionID => "+ actionID);

	                        		 //wfmboremote.applyWorkflowAction(wfactionremote2.getString("ACTIONID"));
	                        		 wfactionremote = wfactionremote2;
	                        	 }
				             }

	                         wfmboremote.completeWorkflowAssignment(wfAssignmentRemote.getString("ASSIGNID"), wfactionremote.getString("ACTIONID"), "");
                         }
                         else
                         {
                        	 wfmboremote.completeWorkflowAssignment(wfAssignmentRemote.getString("ASSIGNID"), wfactionremote.getString("ACTIONID"), "");
                         }
                    }
                    wfAssignmentSetRemote.save();
            	}

	            System.out.println("Saving..");
	            //wosetremote.save();
            }

            //wosetremote.save();

            mxsession.disconnect();

	        System.out.println(mxsession.isConnected());
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void dummy()
	{
		try
		{
			//Properties properties = new Properties();
			//properties.load(new FileInputStream("C:/temp/MXServer.properties"));

			MXServer mxserver = MXServer.getMXServer();
			//Properties properties1 =  MXServer.getMXServer().getConfig();
			//mxserver.configure(properties1);

			//mxserver.start(properties);

			//ServiceCoordinator serviceCoordinator = new ServiceCoordinator(mxserver);
			//serviceCoordinator.configure(mxserver, properties);

			//System.out.println("databaseName = "+mxserver.getDatabaseProductName());
			//Properties prop = mxserver.getSystemProperties();
			//System.out.println("mxeName = "+ prop.getProperty("mxe.name"));
			//System.out.println(InetAddress.getLocalHost().getHostName());

			MXSession mxsession = MXSession.getSession();
			System.out.println("session = "+ mxsession);

			//MXServerRemote mxserverRemote = (MXServerRemote)Naming.lookup("rmi://sapl-d030:1099/MXServer");
			//System.out.println("mxserverRemote = "+ mxserverRemote);
			 
            mxsession.setHost("192.168.30.10/MXServer");
	        mxsession.setUserName("TL_ATSN");
	        mxsession.setPassword("password");
	        mxsession.setSite("TLS");
	        mxsession.connect();

		    Date date1 = mxsession.getMXServerRemote().getDate();
		    System.out.println("date1 = "+date1);

//		    SignatureServiceRemote signatureserviceremote = (SignatureServiceRemote)mxsession.lookup("SIGNATURE");
//	        if(signatureserviceremote.hasPasswordExpired("umh_steria", mxsession.getUserInfo()))
//	        {
//	        	 System.out.println("Password is Expired ");
//	        }

	        WOSetRemote wosetremote = (WOSetRemote)mxsession.getMboSet("WORKORDER");
            wosetremote.setWhere("wonum='TL/11/10000003'");// or parent='UMH/10/10000021'");
            //WORemote woremote = (WORemote)wosetremote.getMbo(1);
            WORemote woremote;
            for(int i = 0; (woremote = (WORemote)wosetremote.getMbo(i)) != null; i++)          
            {
            	String wfid = woremote.getString("WFID");
            	String wonum = woremote.getString("WONUM");
            	String siteid = woremote.getString("SITEID");
            	String status = woremote.getString("STATUS");
            	String userid = "TL_ATSN";

            	//tl_atse, tl_ehew -> contractor

            	wfid = StringUtil.replace(wfid, ",", "");

            	//update status
            	woremote.setValue("STATUS", "ACK", 11L);
            	wosetremote.save();

            	if (StringUtils.isEmpty(wfid))
            		continue;

            	String sql = "WFID = "+wfid+" AND RECORDKEY = '"+wonum+"' AND SITEID = '"+siteid+"' AND ASSIGNCODE='"+userid+"'";
            	System.out.println("status => "+status);
            	System.out.println("sql => "+ sql);

            	WFAssignmentSetRemote wfAssignmentSetRemote = (WFAssignmentSetRemote) mxsession.getMboSet("WFASSIGNMENT");
            	wfAssignmentSetRemote.setWhere(sql);
            	WFAssignmentRemote wfAssignmentRemote = (WFAssignmentRemote) wfAssignmentSetRemote.getMbo(0);
            	if (wfAssignmentRemote != null)
            	{
            		//WorkFlowServiceRemote wfService = (WorkFlowServiceRemote)mxsession.lookup("WORKFLOW");
            		//WFInstanceSetRemote wfInstanceSet=(WFInstanceSetRemote) mxsession.getMboSet("ACTIVEWORKFLOW");
            		//wfInstanceSet.completeWorkflowAssignment(wfAssignmentRemote, "Accept SR", "true");
            		
            		//wfAssignmentRemote.setValue("ASSIGNCODE", "");
            		//WFActionSetRemote wfactionsetremote = (WFActionSetRemote)mxsession.getMboSet("WFACTION");
            		//WFActionRemote wfactionremote = (WFActionRemote)wfactionsetremote.getMbo(0);
            		//wfactionsetremote.setValue("ACTIONTYPE", "CHANGESTATUS");
            		//wfactionsetremote.setValue("ACTION", "UMH ACK");

                	WFInstanceRemote wfinstanceremote = wfAssignmentRemote.getWFInstance();
                	//wfinstanceremote.completeWorkflowAssignment(wfAssignmentRemote, wfactionremote, "");

            		String assignID = wfAssignmentRemote.getString("ASSIGNID");
            		assignID = StringUtil.replace(assignID, ",", "");
            		System.out.println("assignID => "+ assignID);

                    int processID = wfAssignmentRemote.getInt("processid");
                    String processrev = wfAssignmentRemote.getString("processrev");
                    String nodeid = wfAssignmentRemote.getString("nodeid");
                    
                    /*wfAssignmentSetRemote.addAtEnd();
                    wfAssignmentSetRemote.setValue("APP", "EARTWCON", 11L);
                    wfAssignmentSetRemote.setValue("ASSIGNCODE", userid, 11L);
                    wfAssignmentSetRemote.setValue("ESCTYPE", "", 11L);
                    wfAssignmentSetRemote.setValue("ESCCODE", "", 11L);
                    wfAssignmentSetRemote.setValue("ESCACTION", "", 11L);
                    wfAssignmentSetRemote.setValue("PROCESSNAME", "EARTCMCON", 11L);
                    wfAssignmentSetRemote.setValue("STARTDATE", new Date(), 11L);
                    wfAssignmentSetRemote.setValue("DUEDATE", new Date(), 11L);
                    wfAssignmentSetRemote.setValue("EMAILNOTIFICATION", "N", 11L);
                    //wfAssignmentSetRemote.setValue("ASSIGNSTATUS", "COMPLETE", 11L);
                    wfAssignmentSetRemote.setValue("PROCESSID", processID, 11L);
                    wfAssignmentSetRemote.setValue("RECORDKEY", wonum, 11L);
                    wfAssignmentSetRemote.setValue("WFID", wfid, 11L);
                    wfAssignmentSetRemote.activateAssignments();*/

                    //woremote.applyWorkflowAction("UMH JOBDON");
                	//woremote.adHocWorkflowAssignment(wfAssignmentSetRemote.getAssignment(), "");

                    String sql1 = "ProcessId = " + processID + "";
                    sql1 = sql1 + " AND ProcessRev = '" + processrev + "'";
                    sql1 = sql1 + " AND ActionValue = 'ACCEPT'";
                    sql1 = sql1 + " AND OwnerNodeId = '" + nodeid + "'";
                    System.out.println("Sql1 => "+ sql1);
                     
                    WFActionSetRemote wfactionsetremote = (WFActionSetRemote)mxsession.getMboSet("WFACTION");
                    wfactionsetremote.setWhere(sql1);

                    WFActionRemote wfactionremote = (WFActionRemote)wfactionsetremote.getMbo(0);
                    if (wfactionremote != null)
                    {
                    	 String actionID = wfactionremote.getString("actionid");

                    	 WFMboRemote wfmboremote = wfinstanceremote.getWFMbo();
                    	 wfmboremote.completeWorkflowAssignment(assignID, actionID, "");
                    }
                    wfAssignmentSetRemote.save();
            	}
            	//woremote.setFieldFlag("WO1", 7L, true);

            	/*WFTransactionSetRemote wfTransactionSetRemote = (WFTransactionSetRemote) woremote.getWorkflowHistory(true);
            	wfTransactionSetRemote.addAtEnd();
            	wfTransactionSetRemote.setValue("NODEID", "8", 11L); //fixed see WFNODE table
            	wfTransactionSetRemote.setValue("PROCESSID", "1487504280", 11L); //fixed see WFNODE table
            	wfTransactionSetRemote.setValue("WFID", wfid, 11L);
            	wfTransactionSetRemote.setValue("ASSIGNID", 0, 11L);

            	WFActionSetRemote wfactionsetremote = (WFActionSetRemote)mxsession.getMboSet("WFACTION");
            	wfactionsetremote.setWhere("PROCESSID = 1487504280 AND OWNERNODEID = 8");
            	if (wfactionsetremote != null)
            	{
            		WFActionRemote wfActionRemote = (WFActionRemote) wfactionsetremote.getMbo(0);
            		if (wfActionRemote != null)
            		{
            			String action = !StringUtils.isEmpty(woremote.getString("ACTION")) ? woremote.getString("ACTION") : "";
            			int actionId = !StringUtils.isEmpty(woremote.getString("ACTIONID")) ? Integer.parseInt(woremote.getString("ACTIONID")) : 0;

	            		//get from WFACTION table
	            		wfTransactionSetRemote.setValue("TRANSTYP", action, 11L);
	            		wfTransactionSetRemote.setValue("TRANSDATE", new Date(), 11L);
	                	wfTransactionSetRemote.setValue("ACTIONID", actionId, 11L);
            		}
            	}
            	
            	wfTransactionSetRemote.setValue("LABORCODE", "[user login]", 11L);
            	wfTransactionSetRemote.setValue("MAINTBNAME", "WORKORDER", 11L); //fixed
            	wfTransactionSetRemote.setValue("RECORDKEY", "EA/10/10000255", 11L); //wonum
            	
            	//Retrieve from WFNODE table
            	WFNodeSetRemote wfnodesetremote = (WFNodeSetRemote)mxsession.getMboSet("WFNODE");
            	wfnodesetremote.setWhere("PROCESSID = 1487504280 AND OWNERNODEID = 8");
            	if (wfnodesetremote != null)
            	{
            		WFNodeRemote wfNodeRemote = (WFNodeRemote) wfnodesetremote.getMbo(0);
            		if (wfNodeRemote != null)
            		{
            			String nodeType = wfNodeRemote.getString("NODETYPE");
            			int processRev = !StringUtils.isEmpty(wfNodeRemote.getString("PROCESSREV")) ? Integer.parseInt(wfNodeRemote.getString("PROCESSREV")) : 0;

            			wfTransactionSetRemote.setValue("NODETYPE", nodeType, 11L);
                    	wfTransactionSetRemote.setValue("PROCESSREV", processRev, 11L);
            		}
            	}*/

	            //Set Status
	            //woremote.setFieldFlag("DESCRIPTION", MboConstants.READONLY, false);
	            //woremote.setFlag(MboConstants.READONLY, false);
	            //woremote.setValue("DESCRIPTION", "no connection with the equipment 1");

	            System.out.println("Saving..");
	            //wosetremote.save();
            }

            wosetremote.save();

            mxsession.disconnect();

	        System.out.println(mxsession.isConnected());
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public void javaObjectTest()
	{
		try
		{	
			String pattern = "ITSC verification staff name:([:space:]*[:alnum:]*), ITSC verification Date/Time:([:space:]*[:alnum:]*), Other remarks:([:space:]*[:alnum:]*)";
			RE re = new RE(pattern);
			boolean matched = re.match("ITSC verification staff name: 123, ITSC verification Date/Time: , Other remarks: ");
			System.out.println("matched = "+matched);
			System.out.println("staff name = "+re.getParen(1));
			System.out.println("date time = "+re.getParen(2));
			
			List excludeFields = new ArrayList();
			excludeFields.add("weatherCondSunny");
			excludeFields.add("weatherCondDrizz");
			excludeFields.add("weatherCondRain");
			excludeFields.add("weatherCondHrain");
			excludeFields.add("weatherCondLight");
			excludeFields.add("weatherCondThund");
			
			CMWorkorderDetailVO cmWorkorderDetailVO = new CMWorkorderDetailVO();
			JSONObject jsonObj = filterFieldName(cmWorkorderDetailVO, excludeFields);
			System.out.println(jsonObj);

			Object instance = Class.forName("umh.dao.vo.WorkorderVO").newInstance();

			Method[] method = instance.getClass().getMethods();
			for(int i = 0; i < method.length; i++)
			{
				Class[] params = method[i].getParameterTypes();
				System.out.println(method[i].getName() + " - " +method[i].getDeclaringClass().getName() + " - "+((params!=null && params.length > 0)?params[0].getName():""));
				//System.out.println("java.util.Date".equalsIgnoreCase(method[i].getReturnType().getName()));
			}

			Field[] fields = instance.getClass().getDeclaredFields();
			System.out.println(fields.length);
			for (int i = 0; i < fields.length; i++)
			{
				//System.out.println(fields[i].getName());
			}
			
			System.out.println(findSuperclass(instance.getClass(), "wonum").getDeclaredField("wonum"));

			System.out.println(instance.getClass().getSuperclass().getSuperclass().getSuperclass().getName());
			Field privateStringField = instance.getClass().getSuperclass().getSuperclass().getDeclaredField("sessionId");
			System.out.println(privateStringField);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public void jsonLoginMessageTest()
	{
		LoginMessage failureMessage = new LoginMessage(MessageType.LOGINFAIL, null, null);
    	failureMessage.add("errMessage", "Login failed");
    	System.out.println(failureMessage.toJSONString());
	}

	public void reflectionTest()
	{
		try
		{
			int sqlType = 91;
			 String nullConversion;
			   switch(sqlType) {
			      case Types.VARCHAR:
			         nullConversion = "TO_CHAR(NULL)";
			         break;
			      case Types.CHAR:
			         nullConversion = "TO_CHAR(NULL)";
			         break;
			      case Types.DATE:
			         nullConversion = "TO_DATE(NULL)";
			        // break;
			      case Types.TIMESTAMP:
			         nullConversion = "TO_DATE(NULL)";
			        // break;
			      case Types.TIME:
			         nullConversion = "TO_DATE(NULL)";
			         //break;
			      default:
			         nullConversion = "TO_NUMBER(NULL)";
			         break;
			   }
			   System.out.println(nullConversion);

			Field[] fields = WorkPriority.class.getDeclaredFields();
			for (int i = 0; i < fields.length; i++)
			{
				if (!fields[i].getType().isPrimitive() && !"umh.dao.entity.WorkPriorityPK".equalsIgnoreCase(fields[i].getType().getName()))
				{
					System.out.println(fields[i].getName() + " - "+ fields[i].getType());
				}
			}

			EquipmentVO vo = new EquipmentVO();
			JSONArray arr = new JSONArray();
			arr.add(vo);
			
			//System.out.println(arr.toString());

			Workorder wo = new Workorder();
	
			Method[] method = PDAWoChanges.class.getMethods();
			for(int i = 0; i < method.length; i++)
			{
				if(method[i].getName().startsWith("set") && !method[i].getName().equalsIgnoreCase("setClass")) 
				{
					Class[] params = method[i].getParameterTypes();
					System.out.println(WordUtils.uncapitalize(method[i].getName().substring(3))+" - "+((params!=null && params.length > 0)?params[0].getName():""));
					//Field privateStringField = PDAWoChanges.class.getDeclaredField(WordUtils.uncapitalize(method[i].getName().substring(3)));
					//System.out.println(privateStringField.getName()+" - "+method[i].getName()+"");
				}
			}
			
			/*Object instance = Class.forName(UserLoginVO.class.getName()).newInstance();
			Method[] method = instance.getClass().getMethods();
			for(int i = 0; i < method.length; i++)
			{
				if(method[i].getName().startsWith("set") && !method[i].getName().equalsIgnoreCase("setClass")) 
				{
					Field privateStringField = instance.getClass().getDeclaredField(WordUtils.uncapitalize(method[i].getName().substring(3)));
					System.out.println(privateStringField.getName());
					method[i].invoke(instance, new Object[] { "yyy" });
				}
			}
			
			System.out.println(((UserLoginVO)instance).getUsername());
			System.out.println(((UserLoginVO)instance).getPassword());*/
			System.out.println("come....");
			fields = EquipmentVO.class.getSuperclass().getDeclaredFields();
			System.out.println("fields = "+fields.length);
			for (int i = 0; i < fields.length; i++)
			{
				System.out.println(fields[i].getName() + " - "+fields[i].getType().isPrimitive());
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public void timeout()
	{
		try
		{
			long current = System.currentTimeMillis();
			System.out.println(current);
	
			SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss a");
			long date = dateFormat.parse("10/25/2010 5:15:10 PM").getTime();
			System.out.println(date);
			
			System.out.println(date < (current - 30));
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	public void decryptDES()
	{
		DESEncryptorFactory descEncryptorFactory = DESEncryptorFactory.getInstance();
		DESEncrypt desEncrypt = descEncryptorFactory.create(DESEncryptorFactory.PKCS);
		
		String result = desEncrypt.decrypt("Ae3krNbuq0V071eG3bu7xw==", "Zerocool");
		System.out.println(result);
	}

	public void encryptDES()
	{
		DESEncryptorFactory descEncryptorFactory = DESEncryptorFactory.getInstance();
		DESEncrypt desEncrypt = descEncryptorFactory.create(DESEncryptorFactory.PKCS);
		
		String result = desEncrypt.encrypt("steria", "Zerocool");
		System.out.println(result);
	}

	public void jsonObjectCreation()
	{
		try
		{
			Field[] fields = WorkPriority.class.getDeclaredFields();
			for (int i = 0; i < fields.length; i++)
			{
				System.out.println("fields name = "+ fields[i].getName() + " - " + fields[i].getType().getName());
			}
			Object instance = Class.forName("umh.dao.vo.PDAWoChangesVO").newInstance();

			Method[] method = instance.getClass().getMethods();
			for(int i = 0; i < method.length; i++)
			{
				Class[] params = method[i].getParameterTypes();
				System.out.println("i = "+i+" - "+ method[i].getName() + " - " +method[i].getDeclaringClass().getName() + " - "+((params!=null && params.length > 0)?params[0].getName():""));
				//System.out.println("java.util.Date".equalsIgnoreCase(method[i].getReturnType().getName()));
			}
			method[34].invoke(instance, new Object[] {  } );
			//String[] arr = new String[] { "a", "b"} ;
			
			String strArray = "{\"LS\":[{\"V1\":\"1-CPU1-BAT-LO\"},{\"V1\":\"1-CPU2-BAT-LO\"}]}";
			JSONObject jsonObj1 =  JSONObject.fromObject( strArray );
			JSONArray jsonArray1 = jsonObj1.getJSONArray("LS");
			for(Iterator itr = jsonArray1.iterator(); itr.hasNext(); )
			{
				Object obj = (Object) itr.next();
				System.out.println("YYY = "+obj);
			}

			JSONArray arr = new JSONArray();
			arr.add("a");
			arr.add("b");
			JSONObject jsonObjectArr = new JSONObject();
			jsonObjectArr.put("list", arr);
			System.out.println("XXX = "+JSONArray.fromObject(arr));
			for(Iterator itr = arr.iterator(); itr.hasNext(); )
			{
				Object obj = (Object) itr.next();
				System.out.println("YYY = "+obj);
			}

			String json = "{\"array\":[\"1\",\"2\"]}";  
			JSONObject jsonObject2 = JSONObject.fromObject( json );  
			arr = jsonObject2.getJSONArray( "array" );
			System.out.println("XXX = "+arr.getString(0));

			Map content = new HashMap();
			content.put("username", "xxx");
			content.put("password", "yyy");

			CMWorkorderDetailVO cmWorkorderDetailVO = new CMWorkorderDetailVO();
			cmWorkorderDetailVO.setSessionId("aaa");

			//Map map = new HashMap();
			//map.put("header", new Integer(101));
			//map.put("content", content.toString());

			JSONObject jsonObject = JSONObject.fromObject( cmWorkorderDetailVO ); 
			System.out.println(new Integer("101")+jsonObject.toString());
//			for (int i = 0; i < jsonObject.toString().getBytes().length; i++)
//			{
//				System.out.print(jsonObject.toString().getBytes()[i] + " ");
//			}
			//System.out.println(jsonObject.toString().getBytes());

			JSONArray list1 = new JSONArray();

			Workorder wo = new Workorder();
			wo.setWonum("TLR111111");
			//wo.setFaultDetectDt(Calendar.getInstance().getTime());
			list1.add(wo);
			
			wo = new Workorder();
			wo.setWonum("TLR222222");
			//wo.setFaultDetectDt(Calendar.getInstance().getTime());
			list1.add(wo);
			
			Message searchWOMessage = MessageFactory.createMessage(MessageType.GENERIC, null, null);
			searchWOMessage.add("sessionId", null);
			searchWOMessage.add("list", list1);
			
			System.out.println("List = "+ searchWOMessage.toJSONString());
		}
		catch(JSONException je)
		{
			
		} catch (NumberFormatException e) {
			e.printStackTrace();
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		} catch (InstantiationException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} 
	}
	
	public void jsonObjectRetrieval()
	{
		Map map = new HashMap();
    	map.put("V0", "59d2ea80e02911df834d0015c5791e9b");
    	map.put("V2", "");
    	map.put("V1", "0");
    	String message = "121"+((char)0x1f)+JSONObject.fromObject(map);
		String checksum = UMHUtil.generateChecksum("110{\"V0\":\"2700df20f86811df9cc90019d16528ed\",\"V1\":\"CM\",\"V2\":\"\",\"V3\":\"\",\"V4\":\"0002E5A5914014E0\"}");
		System.out.println(checksum + "=>"+message);
		
		CRC32 crc = new java.util.zip.CRC32();
		crc.update(("121"+((char)0x1f)+"{\"V0\":\"59d2ea80e02911df834d0015c5791e9b\",\"V2\":\"\",\"V1\":\"0\"}").getBytes());
		System.out.println(crc.getValue());
		
		try
		{
			System.out.println(DateUtil.toString(Calendar.getInstance().getTime(), DateUtil.DATETIME_FORMAT));
		}
		catch(Exception e)
		{
			
		}
		String str = "{\"login\":[{\"username\":\"xxx\"},{\"password\":\"yyy\"}]}";
		JSONObject jsonObject = JSONObject.fromObject( str );  
		Object bean = JSONObject.toBean( jsonObject );  

		JSONArray jsonArray = (JSONArray) jsonObject.get( "login" );
		Iterator itr = jsonArray.iterator();

		JSONObject jsonObjectUser = (JSONObject) itr.next();
		JSONObject jsonObjectPass = (JSONObject) itr.next();
		System.out.println( jsonObject.get( "login" ));
		System.out.println( jsonObjectUser.get("username"));
		System.out.println( jsonObjectPass.get( "password" ));
		//JSONAssert.assertEquals( jsonObject.get( "name" ), "name" );

		Object x = JSONObject.toBean(jsonObjectUser, UserLoginVO.class);
		System.out.println(((UserLoginVO)x).getUsername());
		x = JSONObject.toBean(jsonObjectPass, UserLoginVO.class);
		System.out.println(((UserLoginVO)x).getPassword());
		
		System.out.println("========================================="+((char)0x1f));
		//str = "{\"content\":{\"password\":\"yyy\",\"username\":\"xxx\"},\"header\":101}";
		str = "1111"+((char)0x1f)+"101"+((char)0x1f)+"{\"password\":\"yyy\",\"username\":\"xxx\"}";
		RE r = new RE("([:digit:]*)[:cntrl:]([:digit:]*)[:cntrl:]([:punct:]*[:alnum:]*[:space:]*[:upper:]*)");  
		boolean matched = r.match(str);
		System.out.println("matched = "+matched);
		System.out.println("checksum = "+r.getParen(1));
		System.out.println("header = "+r.getParen(2));
		System.out.println("str = "+str.substring(r.getParen(1).length()+1));

		//jsonObject = JSONObject.fromObject( str.substring(4) );
		//System.out.println( jsonObject.get("header") );
		//System.out.println( jsonObject.get("content") );
		//System.out.println( jsonObject.containsKey("header") );
		
		JSONObject jsonObject1 = JSONObject.fromObject(str.substring(r.getParen(1).length()+r.getParen(2).length()+2));
		for(Iterator itr1 = jsonObject1.keys() ; itr1.hasNext(); )
		{
			System.out.println( jsonObject1.get(itr1.next()) );
		}
		
		
	}
}
