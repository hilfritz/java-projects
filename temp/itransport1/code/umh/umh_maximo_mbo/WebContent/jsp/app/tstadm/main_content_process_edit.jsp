

<jsp:useBean id="myuserData" class="ste.umh.app.cronjob.scheduleList" scope="page">

</jsp:useBean>
<%@ page import="psdi.server.*"%>

<% String maximoDirectory,userName,password,dburl;

	MXServer mxserver = MXServer.getMXServer();
	maximoDirectory = mxserver.getConfig().getProperty("mxe.home");
	userName = mxserver.getConfig().getProperty("mxe.db.user");
	password = mxserver.getConfig().getProperty("mxe.db.password");
	dburl = mxserver.getConfig().getProperty("mxe.db.url");
       				
	myuserData.setScheduleBasicData(maximoDirectory,userName,password,dburl);

%>


<jsp:setProperty name="myuserData" property="*" /> 


<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<title>TLS Administration Cron Job Addition Page</title>
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
</head>

<body style="background-color: #EDEEED;">

<link rel=stylesheet type="text/css" href="../../css/power.css">


<h3 align="center">
<font color="red" ><%= myuserData.updateEntry() %></font></h3>

<%  String mycronData = request.getParameter("mycron_type"); %>


 <h3 align="center" >Maximo Cron Job List</h3>

<table align="center" width="800" class="MFParentTableBgColor" border="0" cellpadding="0" cellspacing="0" >
<tr>
	<td width="100%">
		<table width="100%" border="0" cellspacing="1" cellpadding="5">
		<tr>
			<td width="200" align="right" class="MFTableContentRowEven">Class Name: </td>
			<td  class="MFTableContentRowOdd"  ><%= myuserData.getClassname() %>		
			</td>
		</tr>
		<tr>
			<td  align="right" class="MFTableContentRowEven">Class Description: </td>
			<td  class="MFTableContentRowOdd"><%= myuserData.getMycls_desc() %>		
			</td>
		</tr>
		<tr>
			<td  align="right" class="MFTableContentRowEven">Cron Type: </td>
			<td  class="MFTableContentRowOdd"><%= myuserData.getMycronType() %>
			</td>
		</tr>
		
		<tr id="int_1" <% if(mycronData.equals("2")){ %> style="display:none;" <% } %> >
			<td  align="right" class="MFTableContentRowEven">Start Date: </td>
			<td  class="MFTableContentRowOdd"><%= myuserData.getStart_date() %>	
			</td>
		</tr>
		
		<tr id="int_2" <% if(mycronData.equals("2")){ %> style="display:none;" <% } %> >
			<td  align="right" class="MFTableContentRowEven">Start Time: </td>
			<td  class="MFTableContentRowOdd"><%= myuserData.getStart_time() %>	
				
			</td>
		</tr>
		
		<tr id="int_3" <% if(mycronData.equals("2")){ %> style="display:none;" <% } %> >
			<td  align="right" class="MFTableContentRowEven">Time Interval: </td>
			<td  class="MFTableContentRowOdd"><%= myuserData.getInterval_time() %> <%= myuserData.getMytimeDur() %>
			</td>
		</tr>
		
		
		
		<tr id="fix_1" <% if(mycronData.equals("1")){ %> style="display:none;" <% } %> >
			<td  align="right" class="MFTableContentRowEven">Execution Date: </td>
			<td  class="MFTableContentRowOdd"><%= myuserData.getX_date() %>
					
			</td>
		</tr>
		
		<tr id="fix_2" <% if(mycronData.equals("1")){ %> style="display:none;" <% } %> >
			<td  align="right" class="MFTableContentRowEven">Execution Time: </td>
			<td  class="MFTableContentRowOdd"><%= myuserData.getX_time() %>	
					
			</td>
		</tr>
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
</BODY>
</HTML>

