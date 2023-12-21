
<jsp:useBean id="mycronList" class="ste.umh.app.cronjob.scheduleList" scope="page" />

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<title>SGT Administration Cron Job List</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
<script language="javascript">

	function myview(i){
		document.getElementById("task_uid1").value = i;
		viewForm.submit();
	}
	function myedit(i){
		document.getElementById("task_uid2").value = i;
		editForm.submit();
	}	
	function mydel(i){
		document.getElementById("task_uid3").value = i;
		delForm.submit();
		
	}	
	function myrun(i){
		document.getElementById("task_uid4").value = i;
		runningForm.submit();
	}
  
	
</script>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>

<%@ page import="psdi.server.*"%>

<% String maximoDirectory,userName,password,dburl;

	MXServer mxserver = MXServer.getMXServer();
	maximoDirectory = mxserver.getConfig().getProperty("mxe.home");
	userName = mxserver.getConfig().getProperty("mxe.db.user");
	password = mxserver.getConfig().getProperty("mxe.db.password");
	dburl = mxserver.getConfig().getProperty("mxe.db.url");
       				
	mycronList.setScheduleBasicData(maximoDirectory,userName,password,dburl);

%>
<body style="background-color: #EDEEED;">
<%@ include file="ste_table.jsp" %>

    <h3 align="center" >UMH Cron Job List</h3>
    <table width="800" border="0" cellspacing="2" cellpadding="2" align="center">
	  <tr>
	    <td width="100%" align="center"><%= mycronList.getResult() %>
	</td>
	  </tr>
	</table>
    <br>
    
	<form action="main_content_add.jsp" method="post" name="createForm" target="_self">    
	<table width="800" border="0" cellspacing="2" cellpadding="2" align="center">
	  <tr>
	    <td width="100%" align="right">
		<input type="submit" value="Add new Cron Jobs">
	</td>
	  </tr>
	</table>
	</form>

	<form action="main_content_view.jsp" method="post" name="viewForm" target="_self">
		    <input type="hidden" id="task_uid1" name="task_uid" value="">
	</form>
	<form action="main_content_edit.jsp" method="post" name="editForm" target="_self">
		    <input type="hidden" id="task_uid2" name="task_uid" value="">
	</form>
	<form action="main_content_del.jsp" method="post" name="delForm" target="_self">
		    <input type="hidden" id="task_uid3" name="task_uid" value="">
	</form>
	<form action="main_content_running.jsp" method="post" name="runningForm" target="_self">
		    <input type="hidden" id="task_uid4" name="task_uid" value="">
	</form>




</body>
</html>
