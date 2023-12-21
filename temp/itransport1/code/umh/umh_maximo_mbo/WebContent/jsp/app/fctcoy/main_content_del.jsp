
<jsp:useBean id="myuserData" class="ste.umh.app.cronjob.scheduleList" scope="page" />
<%@ page import="psdi.server.*"%>

<% String maximoDirectory,userName,password,dburl;

	MXServer mxserver = MXServer.getMXServer();
	maximoDirectory = mxserver.getConfig().getProperty("mxe.home");
	userName = mxserver.getConfig().getProperty("mxe.db.user");
	password = mxserver.getConfig().getProperty("mxe.db.password");
	dburl = mxserver.getConfig().getProperty("mxe.db.url");
       				
	myuserData.setScheduleBasicData(maximoDirectory,userName,password,dburl);

%>

<jsp:setProperty name="myuserData" property="task_uid" />


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<title>Current Cron Job View</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>

<body style="background-color: #EDEEED;">
 
 
 <h3 align="center" >Maximo Cron Job List</h3>
 <br>
<h3 align="center">
<%= myuserData.deleteResult() %>
</h3>    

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
