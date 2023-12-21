
<jsp:useBean id="myuserData" class="ste.umh.app.cronjob.scheduleList" scope="page" />



<jsp:setProperty name="myuserData" property="task_uid" />



<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<title>TLS Administration Cron Job View</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>


<link rel=stylesheet type="text/css" href="../../css/power.css">

<body style="background-color: #EDEEED;">
<h3 align="center" >Maximo Cron Job List</h3>
<%@ page import="psdi.server.*"%>

<% String maximoDirectory,userName,password,dburl;

	MXServer mxserver = MXServer.getMXServer();
	maximoDirectory = mxserver.getConfig().getProperty("mxe.home");
	userName = mxserver.getConfig().getProperty("mxe.db.user");
	password = mxserver.getConfig().getProperty("mxe.db.password");
	dburl = mxserver.getConfig().getProperty("mxe.db.url");
       				
	myuserData.setScheduleBasicData(maximoDirectory,userName,password,dburl);

%>


<%= myuserData.selectData() %> 

<%  int mycronData = myuserData.getMycron_type(); %>




<table align="center" width="800" class="MFParentTableBgColor" border="0" cellpadding="0" cellspacing="0" >
<tr>
	<td width="100%">
		<table width="100%" border="0" cellspacing="1" cellpadding="5">
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven">Class Name: </td>
			<td ><%= myuserData.getClassname() %>		
			</td>
		</tr>
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven">Class Description: </td>
			<td ><%= myuserData.getMycls_desc() %>		
			</td>
		</tr>
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven">Cron Type: </td>
			<td ><% if(mycronData == 1){%>Repetition Type<%}%>
				<% if(mycronData == 2){%>Fixed Type<%}%>
			</td>
		</tr>
		
		<% if(mycronData == 1) { %>
		
		<tr id="int_1" >
			<td width="200" align="right" class="MFTableContentRowEven">Start Date: </td>
			<td ><%= myuserData.getStart_date() %>
					
			</td>
		</tr>
		
		<tr id="int_2" >
			<td width="200" align="right" class="MFTableContentRowEven">Start Time: </td>
			<td ><%= myuserData.getStart_time() %>	
			</td>
		</tr>
		
		<tr id="int_3" >
			<td width="200" align="right" class="MFTableContentRowEven">Time Interval:<% String mytemp = myuserData.getMytime_dur(); %></td>
			<td ><%= Integer.toString(myuserData.getInterval_time()) %>&nbsp; 
			        <% if(mytemp.equals("m")){%>Minute<%}%>
					<% if(mytemp.equals("H")){%>Hour<%}%>
					<% if(mytemp.equals("D")){%>Day<%}%>
					<% if(mytemp.equals("w")){%>Week<%}%>
					<% if(mytemp.equals("M")){%>Month<%}%>
					<% if(mytemp.equals("y")){%>Year<%}%>
			</td>
		</tr>
		
		
		<tr id="fix_1" style="display:none;">
			<td width="200" align="right" class="MFTableContentRowEven">Execution Date: </td>
			<td >
			
				<input type="text" id="display_x_date" name="display_x_date" value="" readonly size="20">
				<input type="hidden" id="x_date" name="x_date" value="1970,0,1" >
				<img style="cursor:hand;" onclick="docalendar('x_date');" src="../../images/img_calendar.gif" border="0" alt="calendar"  align="bottom">
			
						
			</td>
		</tr>
		
		<tr id="fix_2" style="display:none;">
			<td width="200" align="right" class="MFTableContentRowEven">Execution Time: </td>
			<td >
				<input type="text" id="display_x_time" name="display_x_time" value="" readonly size="5">
				<input type="hidden" id="x_time" name="x_time" value="0,0" >
				<img style="cursor:hand;" onclick="dotime('x_time');" src="../../images/qf_find.gif" border="0" alt="clock"  align="bottom">
				
					
			</td>
		</tr>
		
		<%  } else {  %>
		
		
		
		
		
		
		
		<tr id="int_1" style="display:none;">
			<td width="200" align="right" class="MFTableContentRowEven">Start Date: </td>
			<td >
			<input type="text" id="display_start_date" name="display_start_date" value="" readonly size="20">
			<input type="hidden" id="start_date" name="start_date" value="1970,0,1" >
			<img style="cursor:hand;" onclick="docalendar('start_date');" src="../../images/img_calendar.gif" border="0" alt="calendar"  align="bottom">
			
					
			</td>
		</tr>
		
		<tr id="int_2" style="display:none;">
			<td width="200" align="right" class="MFTableContentRowEven">Start Time: </td>
			<td >			
				<input type="text" id="display_start_time" name="display_start_time" value="" readonly size="5">
				<input type="hidden" id="start_time" name="start_time" value="0,0" >
				<img style="cursor:hand;" onclick="dotime('start_time');" src="../../images/qf_find.gif" border="0" alt="clock"  align="bottom">
						
			</td>
		</tr>
		
		<tr id="int_3" style="display:none;">
			<td width="200" align="right" class="MFTableContentRowEven">Time Interval: </td>
			<td ><input type="text" id="interval_time" name="interval_time" size="5" value="1" onKeyPress="return Check_Nums()" >	
				<select name="mytime_dur">
					<option value="m">Minute</option>
					<option value="H">Hour</option>
					<option value="D">Day</option>
					<option value="w">Week</option>
					<option value="M">Month</option>
					<option value="y">Year</option>
				</select>	
			</td>
		</tr>
		
		
		<tr id="fix_1" >
			<td width="200" align="right" class="MFTableContentRowEven">Execution Date: </td>
			<td >
			
				<input type="text" id="display_x_date" name="display_x_date" value="<%= myuserData.getX_date() %>" readonly size="20">
				<input type="hidden" id="x_date" name="x_date" value="<%= myuserData.getX_date_input() %>" >
				<img style="cursor:hand;" onclick="docalendar('x_date');" src="../../images/img_calendar.gif" border="0" alt="calendar"  align="bottom">
			
						
			</td>
		</tr>
		
		<tr id="fix_2">
			<td width="200" align="right" class="MFTableContentRowEven">Execution Time: </td>
			<td >
				<input type="text" id="display_x_time" name="display_x_time" value="<%= myuserData.getX_time() %>" readonly size="5">
				<input type="hidden" id="x_time" name="x_time" value="<%= myuserData.getX_time_input() %>" >
				<img style="cursor:hand;" onclick="dotime('x_time');" src="../../images/qf_find.gif" border="0" alt="clock"  align="bottom">
				
					
			</td>
		</tr>
		
		
		<%      }  %>
		
		
		
		</table> 
		<table width="100%" border="0" cellspacing="1" cellpadding="5">
		<tr>
			<td class="menutitle" colspan="2">&nbsp;&nbsp;</td>
		</tr>
		</table> 
	</td>
</tr> 
</table>



  
  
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

