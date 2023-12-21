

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
<title>TLS Administration Cron Job Edit Page</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<script language="javascript">

	function checkMyType(){
	var i = document.getElementById("mycron_type").value;
		if(	 i == 1){
			document.getElementById("fix_1").style.display = "none";
			document.getElementById("fix_2").style.display = "none";
			document.getElementById("int_1").style.display = "";
			document.getElementById("int_2").style.display = "";
			document.getElementById("int_3").style.display = "";
		}
		else{
		
			document.getElementById("fix_1").style.display = "";
			document.getElementById("fix_2").style.display = "";
			document.getElementById("int_1").style.display = "none";
			document.getElementById("int_2").style.display = "none";
			document.getElementById("int_3").style.display = "none";
		}
	
	}
	
	
	
			var Current_Date = new Date();
			var Current_Month = Current_Date.getMonth();
			var Current_Year = Current_Date.getYear();
			var Today = Current_Date.getDate();
			var Month_Label = new Array('January', 'February', 'March', 'April', 'May', 'June', 'July', 'August', 'September', 'October', 'November', 'December');
			var day_calendar = "";
			var day_time = "";

			function docalendar(i){
			day_calendar = i;
			NewWindow('mycalendar.jsp?day='+Today+'&month='+Current_Month+'&year='+Current_Year,'calendar_page','320','210','no');
			
			return false; 
			
			}
			
			function dotime(i){
			day_time = i;
			
			if(i==1){			
			NewWindow("myclock.jsp",'calendar_page','320','135','no');
			}
			else{
			NewWindow("myclock.jsp",'calendar_page','320','135','no');			
			}
			
			return false; 
			
			}
			
			var win = null;
			function NewWindow(mainPage,newPage,w,h,scroll){

			LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
			TopPosition = (screen.height) ? (screen.height-h)/2 : 0;

			settings = 
			'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',';

			win = window.open(mainPage,newPage,settings);

			if (newPage.opener == null) newPage.opener = self;

			}

			function updateDataCalendar(day,year,month){
			
				if (day < 10)
				document.getElementById("display_"+day_calendar).value = "0" + day + " " + Month_Label[month] + " " + year;
				else
				document.getElementById("display_"+day_calendar).value = day + " " + Month_Label[month] + " " + year;
				
				
				document.getElementById(day_calendar).value = year + "," + month + "," + day;
			

			}
			
			function updateDataTime(hour,minute){			
				
				document.getElementById("display_"+day_time).value = hour + ":" + minute;
				document.getElementById(day_time).value = hour + "," + minute;
			
			}
			
			function validateMyForm(){
			
			
			var msg = "Please Fill in the following fields: \n";
			var flag = 0;
			var i = document.getElementById("classname").value;
			if(i.length < 2){
				msg += "Class Name\n";
				flag = 1;
			}
			
			
				i = document.getElementById("mycron_type").value;
				if(	i == 1){
				
						i = document.getElementById("start_date").value;
						if(	i == "1970,0,1"){
							msg += "Start Date\n";flag = 1;
						}
						
						i = document.getElementById("start_time").value;
						if(	i == "0,0"){
							msg += "Start Time\n";flag = 1;
						}
						
				
				}
				else{
				
				
				
						i = document.getElementById("x_date").value;
						if(	i == "1970,0,1"){
							msg += "Execution Date\n";flag = 1;
						}
						
						i = document.getElementById("x_time").value;
						if(	i == "0,0"){
							msg += "Execution Time\n";flag = 1;
						}
				
				
				
				}
		
			if(flag == 1)
				alert(msg);
			else
				submissionForm.submit();
				
				
			
			
			}
			
		function Check_Nums() {
		
			if ((event.keyCode < 48) || (event.keyCode > 57)) {
				return false;
			}
			var i = document.getElementById("mycron_type").value;
			
			if(i <=0){
				alert("The interval value can not be set to less than 1");
			}
			
		}

	
</script>
</head>

<body style="background-color: #EDEEED;">

<link rel=stylesheet type="text/css" href="../../css/power.css">
<h3 align="center" >Maximo Cron Job List</h3>


<%= myuserData.selectData() %> 

<%  int mycronData = myuserData.getMycron_type(); %>


<form action="main_content_process_edit.jsp" method="post" name="submissionForm" target="_self">

<input type="hidden"  id="task_uid" name="task_uid"  value="<%= Integer.toString(myuserData.getTask_uid()) %>">

<table align="center" width="800" class="MFParentTableBgColor" border="0" cellpadding="0" cellspacing="0" >
<tr>
	<td width="100%">
		<table width="100%" border="0" cellspacing="1" cellpadding="5">
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven">Class Name: </td>
			<td >
			<input type="text"  id="classname" name="classname" size="50" value="<%= myuserData.getClassname() %>	">		
			</td>
		</tr>
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven">Class Description: </td>
			<td >
			<input type="text" id="mycls_desc" name="mycls_desc" size="50" value="<%= myuserData.getMycls_desc() %>">		
			</td>
		</tr>
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven">Cron Type: </td>
			<td >
				<select name="mycron_type" onChange="checkMyType();">
					<option value="1" <% if(mycronData == 1){%>selected<%}%> >Repetition Type</option>
					<option value="2" <% if(mycronData == 2){%>selected<%}%> >Fixed Type</option>
				</select>	
			</td>
		</tr>
		
		<% if(mycronData == 1) { %>
		
		<tr id="int_1" >
			<td width="200" align="right" class="MFTableContentRowEven">Start Date: </td>
			<td >
			<input type="text" id="display_start_date" name="display_start_date" value="<%= myuserData.getStart_date() %>" readonly size="20">
			<input type="hidden" id="start_date" name="start_date" value="<%= myuserData.getStart_date_input() %>" >
			<img style="cursor:hand;" onclick="docalendar('start_date');" src="../../images/img_calendar.gif" border="0" alt="calendar"  align="bottom">
			
					
			</td>
		</tr>
		
		<tr id="int_2" >
			<td width="200" align="right" class="MFTableContentRowEven">Start Time: </td>
			<td >			
				<input type="text" id="display_start_time" name="display_start_time" value="<%= myuserData.getStart_time() %>" readonly size="5">
				<input type="hidden" id="start_time" name="start_time" value="<%= myuserData.getStart_time_input() %>" >
				<img style="cursor:hand;" onclick="dotime('start_time');" src="../../images/qf_find.gif" border="0" alt="clock"  align="bottom">
						
			</td>
		</tr>
		
		<tr id="int_3" >
			<td width="200" align="right" class="MFTableContentRowEven">Time Interval:<% String mytemp = myuserData.getMytime_dur(); %></td>
			<td ><input type="text" id="interval_time" name="interval_time" size="5" value="<%= Integer.toString(myuserData.getInterval_time()) %>" onKeyPress="return Check_Nums()" >	
				<select name="mytime_dur">
					<option value="s" <% if(mytemp.equals("s")){%>selected<%}%> >Second</option>
					<option value="m" <% if(mytemp.equals("m")){%>selected<%}%>>Minute</option>
					<option value="H" <% if(mytemp.equals("H")){%>selected<%}%>>Hour</option>
					<option value="D" <% if(mytemp.equals("D")){%>selected<%}%>>Day</option>
					<option value="w" <% if(mytemp.equals("w")){%>selected<%}%>>Week</option>
					<option value="M" <% if(mytemp.equals("M")){%>selected<%}%>>Month</option>
					<option value="y" <% if(mytemp.equals("y")){%>selected<%}%> >Year</option>
				</select>	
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
    <td width="100%" align="right"> 
	<input type="button" value="Submit Changes" onclick="validateMyForm();" ></form>
	</td>
    <td  width="100%" align="right"><form action="main_contents.jsp" method="post" name="returnForm" target="_self"> 
	<input type="submit" value="Return"></form>
	</td>
  </tr>
</table>
</BODY>
</HTML>

