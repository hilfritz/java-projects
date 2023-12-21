
<jsp:useBean id="myuserData" class="ste.umh.app.cronjob.scheduleList" scope="page" />

<%@ page import="psdi.server.*"%>
<% String maximoDirectory,userName,password,dburl;

	MXServer mxserver = MXServer.getMXServer();
	maximoDirectory = mxserver.getConfig().getProperty("mxe.home") + "/";
	userName = mxserver.getConfig().getProperty("mxe.db.user");
	password = mxserver.getConfig().getProperty("mxe.db.password");
	dburl = mxserver.getConfig().getProperty("mxe.db.url");
       				
	myuserData.setScheduleBasicData(maximoDirectory,userName,password,dburl);

%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<title>TLS Administration Cron Job View</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>

<body style="background-color: #EDEEED;">

    	
    	
<%  String runningClass = request.getParameter("task_uid"); %>
<h3 align="center">
Result of <%=runningClass %> process
</h3>    
<textarea name="resultArea" id="resultArea" style="width:100%;" rows="21"><%=myuserData.getRunningClassResult(runningClass) %></textarea>

<br>

<table width="800" border="0" cellspacing="2"  cellpadding="2" align="center" >
  <tr>
    <td  width="100%" align="right"><form action="main_contents.jsp" method="post" name="returnForm" target="_self"> 
	<input type="submit" value="Return"></form>
	</td>
  </tr>
</table>


</body>
</html>
