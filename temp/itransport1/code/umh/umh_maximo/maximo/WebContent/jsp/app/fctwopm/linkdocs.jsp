<!-- begin jsp\app\wotrack\linkdocs.jsp.   -->
<%--
*********************************************************************************************************
Name: linkdocs.jsp

Work Order Link Docs Page.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.server.*,java.sql.*,psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>



<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<html>

<head>
<title>MAXIMO - Work Order Tracking - Attached Documents</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<%@ include file="../../common/linkdocs/linkdocsheader.jsp" %>

<%--  DOCLinks bean --%>
<psdi:usembosetbean scope="sacontext" id="linkdoctree" mboname="DOCLINKS"  parentmbo="rec" relationship="DOCLINKS" classname="psdi.jsp.common.linkdocs.LinkDocsTreeBean" />

<%-- DOCTYPES bean --%>
<psdi:usembosetbean scope="sacontext" id="doctypes" mboname="DOCTYPES" classname="psdi.jsp.common.linkdocs.DocTypesBean" />


<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%
	
	MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
	String usrName = msBean.getMXSession().getUserInfo().getUserName();
	String isContractor = "Y";
	
	try{
	
	ResultSet rs;
	Statement stmt; 
	java.sql.Connection	connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
        
   
	stmt = connection.createStatement();
	
	//  Labor Check
	rs = stmt.executeQuery("select is_contractor   from labor where laborcode in (select distinct laborcode from maxusergroups where usrname = '"+usrName+"')");
	   
	if(rs.next()){
		isContractor = rs.getString("is_contractor");    
	}
	
	rs.close();
	rs = null;
   
   if(connection!=null)connection.close();
   connection=null;
 
	}    
	catch(Exception e){
		System.out.println(e.toString());
	}
  
  
%>

<% if(isContractor.equalsIgnoreCase("N"))
{
%>

      <%@ include file="tabbar.jsp" %>
    
<%
} if(isContractor.equalsIgnoreCase("Y"))
{
%>   

      <%@ include file="tabbar_contractor.jsp" %>

      
<% 
}
%>


<%@ include file="../../common/linkdocs/linkdocshelp.jsp" %>
<script language='JavaScript1.2' src='../../javascript/DrillDownCode.js'></SCRIPT>
<psdi:handlerequest classname="psdi.jsp.common.linkdocs.LinkDocsTreeHandler"/>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<%@ include file="../../common/linkdocs/linkdocsfooter.jsp" %>
<!--end jsp\app\wotrack\linkdocs.jsp  -->

