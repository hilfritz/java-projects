<!-- begin jsp\app\wotrack\crystal.jsp-->
<%-- 
*********************************************************************************************************
Name: crystal.jsp

This page executes Crystal reports.
The page executes the specified sqt file against the current where clause as the logged in user. This page 
must be in the same directory as the page which calls to it.

Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>




<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import="psdi.jsp.common.*, psdi.jsp.util.*,psdi.util.*, psdi.jsp.beans.*, psdi.security.*, java.util.*, java.io.* " %>


<%

	SAContext sac = SAContext.get(request);
	ResultSetBean rsb = (ResultSetBean)sac.getValue("set");
	MXSession MXsession = (MXSession)session.getValue("MXSession");
	MboSetBean msb = (MboSetBean)sac.getValue("rec");
	UserInfo u = MXsession.getUserInfo();
	
	//get name of MXServer
	String serverName = MXsession.getServer();
	
	//get type of where clause to use
	String whereType = request.getParameter("WhereType");
	
	//get SQR file name 
	String reportName = request.getParameter("ReportName");
	String where = "";
	String param1 = request.getParameter("Param1");
	String param2 = request.getParameter("Param2");
	String param3 = "";
	String param4 = "";
	
	String schema = u.getSchemaOwner() + ".";
	
	if(request.getParameter("param1") != null)
		param1 = request.getParameter("param1");
		
	if(request.getParameter("param2") != null)
		param2 = request.getParameter("param2");
		
	if(request.getParameter("param3") != null)
		param3 = request.getParameter("param3");
		
	if(request.getParameter("param4") != null)
		param4 = request.getParameter("param4");
	
	if(whereType.equals("current"))
		where = msb.getUserAndQbeWhere();
	else if(whereType.equals("selected"))
	{
		if(rsb != null) 
		{
			where = rsb.getUserAndQbeWhere();
			if(where.equals(""))
				where = "siteid = '" + u.getSite() + "'";
			else 
				where += ("and siteid = '" + u.getSite() + "'");	
		}
			
		else
			where = "1=1";
	}
	else
	{
		where = "1=1";
	}

	
	
	
	
	response.setContentType("application/x-sqrexe");
	//File name should be auto generated according to the report name and date.
	response.setHeader("Content-Disposition","inline; filename=" + reportName + ".crw;"); 

	//The Strings that need to be passed to the client

	//User properties class to do the encoding, then we don't need to worry about escaping
	//chars like "="
	java.util.Properties p=new Properties();
	p.setProperty("REPORTNAME", reportName + ".rpt");
	p.setProperty("WHERECLAUSE", where);
	p.setProperty("SCHEMANAME", schema);
	p.setProperty("PARAM1", param1);
	p.setProperty("PARAM2", param2);
	p.setProperty("PARAM3", param3);
	p.setProperty("PARAM4", param4);
	p.setProperty("SERVERNAME", serverName);

	
	//User ByteArrayOutputStream in order to get the content length
	java.io.java.io.ByteArrayOutputStream baos=new ByteArrayOutputStream();
	p.store(baos, "\n[Crystal]");
	//p.store(baos, "crw file");

	ServletOutputStream os=response.getOutputStream();
	response.setContentLength(baos.size() + 59);
	baos.writeTo(os);
	baos.close();
	os.flush();
	os.close();
%>
<!-- end jsp\app\wotrack\crystal.jsp-->
