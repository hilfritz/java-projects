<%@ page import="it.sauronsoftware.cron4j.TaskExecutor, itpt.stm.rpt.tasks.*, itpt.stm.utils.StringUtil"%>
<%
// Retrieves the current timestamp
long now = System.currentTimeMillis();
// Retrieves the executors.
TaskExecutor[] executors = (TaskExecutor[]) application.getAttribute("executors");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Report Execution Status</title>
<%@ include file="../webaddress.jsp"%>
<script language="javascript">
var jRefreshInterval = null;
function timedRefresh() {
	jRefreshInterval = setTimeout("window.location.reload();", 5000);
}
function cancelRefresh() {
	if (jRefreshInterval != null) {
		window.clearInterval(jRefreshInterval);
		window.onload='';
	}
}
window.onload=new Function("timedRefresh();");
</script>
</head>

<body>
<center><h3>Message</h3>
<table border="1" cellspacing="2" cellpadding="3" bordercolor="#990000">
    <tr>
      <th bgcolor="#000000"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Task</font></b></th>
      <th bgcolor="#000000"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Status</font></b></th>
      <th bgcolor="#000000"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Message</font></b></th>
    </tr>
<%  boolean isRunning = false;

    if (executors != null && executors.length > 0) { 

    for (int i = 0; i < executors.length; i++) {

    boolean canBePaused = executors[i].canBePaused();
    boolean canBeStopped = executors[i].canBeStopped();
    boolean isPaused = canBePaused && executors[i].isPaused();
    boolean isStopped = canBeStopped && executors[i].isStopped();
    boolean isAlive = executors[i].isAlive();
    String status;
    if (isPaused) {
    	status = "PAUSED";
    } else if (isStopped) {
    	status = "STOPPED";
    } else if (isAlive && executors[i].getCompleteness()<=0) {
    	status = "RUNNING";
		isRunning = true;
    } else if (executors[i].getStartTime() < 0) {
    	status = "STARTING";
    } else if (executors[i].getCompleteness()<=0) {
		status = "ERROR";
	} else {
    	status = "COMPLETED";
    }

	String id = executors[i].getGuid();
    String type = (request.getParameter("type") != null) ? request.getParameter("type") : "";
	type = StringUtil.replace(type.substring(0, type.lastIndexOf("_")),"_","");
	if (executors[i].getTask() instanceof itpt.stm.rpt.tasks.EMASReportTask) 
	{
		EMASReportTask task = (EMASReportTask) executors[i].getTask();
        /*if ("STOPPED".equals(status))
		{
			executors[i].stop();
			continue;
		}*/
		if ("ERROR".equals(status))
		{
			executors[i].stop();
		}

		//out.println(task.getStoredProcIndex());
		if (task != null && !type.equalsIgnoreCase(task.getStoredProcIndex()))
		{
			continue;
		}
	}
	else if (executors[i].getTask() instanceof itpt.stm.rpt.tasks.EAReportTask) 
	{
		EAReportTask task = (EAReportTask) executors[i].getTask();
        /*if ("STOPPED".equals(status))
		{
			executors[i].stop();
			continue;
		}*/
		if ("ERROR".equals(status))
		{
			executors[i].stop();
		}

		//out.println(task.getStoredProcIndex());
		if (task != null && !type.equalsIgnoreCase(task.getStoredProcIndex()))
		{
			continue;
		}
	}
	else if (executors[i].getTask() instanceof itpt.stm.rpt.tasks.GLIDEReportTask) 
	{
		GLIDEReportTask task = (GLIDEReportTask) executors[i].getTask();
        /*if ("STOPPED".equals(status))
		{
			executors[i].stop();
			continue;
		}*/
		if ("ERROR".equals(status))
		{
			executors[i].stop();
		}

		//out.println(task.getStoredProcIndex());
		if (task != null && !type.equalsIgnoreCase(task.getStoredProcIndex()))
		{
			continue;
		}
	}
    %>
  	<tr>
  	  <td><%= executors[i].getTask().toString() %></td>
  	  <td><%= status %>
	  <% if (status == "COMPLETED") { %>
	     <script language="javascript">
		    cancelRefresh();
		 </script>
	  <% } %>

	  </td>
  	  <td>
  	    <% if (executors[i].supportsStatusTracking()) { %>
  	      <%= executors[i].getStatusMessage() %>
  	    <% } else { %>
  	      N/A
  	    <% } %>
  	  </td>
  	</tr>
  <% } %>

<% } else { %>

<tr>
  	  <td>No task is running...</td>
	  <td>COMPLETED</td>
	  <td><% 
	         String msg = (String)application.getAttribute("statusMessage");
	          out.println((msg != null) ? msg : ""); 
		%></td>
</tr>

<% } %>
</table>

<% if (!isRunning) { %>
   <script language="javascript">window.onload='';</script>
<% } %>

<p><a href='<%=STATweb%><%= request.getParameter("return") %>?type=<%= request.getParameter("type") %>&title=<%= request.getParameter("title") %>' onClick="cancelRefresh();">Continue to the report page</a></p>
</center>
<p/>

</body>
</html>