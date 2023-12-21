<!-- begin jsp\app\workman\datelookup.jsp.   -->
<%--
*********************************************************************************************************
Name:	datelookup.jsp

This is part of a slightly modified version of the standard calendar-popup date lookup.  
The intent is to produce an easy way to select a work date in the Assignment Manager app. 
When the user selects the "Select Work Date" action a regular calendar-popup date lookup 
comes up; when they click on a date, it's not only selected but becomes the new work date; 
the calendarview bean (which supplies the column headers) and the labor list table are 
updated to reflect the new date.

Copyright 2003 MRO Software
*********************************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.*,  psdi.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<jsp:useBean scope="session" id="calendar" class="psdi.jsp.beans.CalendarBean">

<!--- Set locale  --->
<%
MXSession s = (MXSession)session.getValue("MXSession");
calendar.setUserLocaleAndTimeZone(s.getLocale(),s.getTimeZone());
%>
</jsp:useBean>

<psdi:handlerequest classname="psdi.jsp.app.workman.WorkDateLookup"/>


<html>

<head>
	<title>MAXIMO - Select Work Date</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body  class="bgcalendar">

<psdi:dialogtitle title="Select Work Date" height="380" width="198"/>
<%@ include file="../../common/system/menubarpopup.jsp" %>


	<!-- Start of Month and year Search function-->
<Script Language="JavaScript">

function validateyear(year)
{
	var num = year.value

	if (num.length != 4 )
	{
		<%
		String Msg = Resource.getMessage(request,"jspmessages","fourdigityear");
		out.println("alert(\"" + Msg + "\");");
		%>
		return false;
	}
	return true;
}

</Script>


<form name="mainForm" method="post">
<table>
<tr>
	<td width="8">&nbsp;</td>
	<td align="left">
		<%
		int curmonth = calendar.getMonth(0);
		%>
		<SELECT name="month" border=1>
		<% for (int m=0;m<12;m++)
		{
		if (curmonth == m)
		{%>
		<option value="<%=m%>" SELECTED><%=calendar.getMonthText(m)%></option>
		<%} else {%>
		<option value="<%=m%>"><%=calendar.getMonthText(m)%></option>
		<%}
		}
		%>
	</SELECT>
	</td>
	<td align="left"><input type="text" name="year" size="5" value="<%=calendar.getYear(0)%>"  onBlur="if (!validateyear(this)) this.focus();"  class="toolbarbutton">
		<img id="incyear" alt="Next Year" style="position:absolute;left:152;top:3"  onClick="if (validateyear(year)){ year.focus(); year.value ++; }" border="0" src="../../images/img_yearplus.gif" class="toolbarbutton" onmouseover="this.style.cursor='hand'">
		<img id="decyear" alt="Previous Year" style="position:absolute;left:152;top:13" onClick="if (validateyear(year)){ year.focus(); year.value --; }" border="0" src="../../images/img_yearminus.gif" class="toolbarbutton" onmouseover="this.style.cursor='hand'">
		<input id="year"  alt="Go" style="position:absolute;left:170;top:8"  type="image" src="../../images/icon_find.gif" name="updatecal"  class="toolbarbutton">
	</td>
</tr>
</table>
</form>

	<!-- End of Month and year Search function-->


<form name="calendar" method="post">


<table border="0" cellspacing="0" cellpadding="2" align="center">
	<tr>
		<td>
			<table width="100%" cellspacing="0" cellpadding="0" border="0">
				<tr>
					<td width=80% class="texttitle1" align="left">
						<%= calendar.getMonthDisplay(0)%>
					</td>
					<td width=20% align="right">
						<a href="datelookup.jsp?increment=-1"><img src="../../images/btn_up.gif" alt="Previous Month" width="15" height="15" border="0"></a>
					</td>
				</tr>
				<tr>
					<td colspan=2>

						<table border="0" cellspacing="0" cellpadding="0" class="bggridline1">
							<tr>
								<td>
									<table border="0" cellspacing="1" cellpadding="2" width="160">
										<tr border=1 align="center">
											<td class='textday'><%= calendar.getDayofWeek(1)%></td>
											<td class='textday'><%=calendar.getDayofWeek(2)%></td>
											<td class='textday'><%=calendar.getDayofWeek(3)%></td>
											<td class='textday'><%=calendar.getDayofWeek(4)%></td>
											<td class='textday'><%=calendar.getDayofWeek(5)%></td>
											<td class='textday'><%=calendar.getDayofWeek(6)%></td>
											<td class='textday'><%=calendar.getDayofWeek(7)%></td>
										</tr>
							<%
									for (int y=0;y<6;y++)
									{

										out.print("<tr>");
										for (int x=0;x<7;x++)
										{
											out.print("<td class='textdate'>");
											out.print(calendar.getHTMLForCell(0, x, y));
											out.print("</td>");
										}
										out.println("</tr>");
									}
							%>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>

	<tr>
		<td>
			<table class="nogridB" width="100%" cellspacing="0" cellpadding="0" border="0">
				<tr>
					<td colspan=2 class="texttitle1" align="left">
						&nbsp;
					</td>
				</tr>
				<tr>
					<td width=80% class="texttitle1" align="left">
						<%= calendar.getMonthDisplay(1)%>
					</td>
					<td width=20% align="right">
						<a href="datelookup.jsp?increment=1"><img src="../../images/btn_down.gif" alt="Next Month" width="15" height="15" border="0"></a>
					</td>
				</tr>
				<tr>
					<td colspan=2>

						<table border="0" cellspacing="0" cellpadding="0" class="bggridline1">
							<tr>
								<td>
									<table border="0" cellspacing="1" cellpadding="2" width="160">
										<tr border=1 align="center">
											<td class='textday'><%= calendar.getDayofWeek(1)%></td>
											<td class='textday'><%=calendar.getDayofWeek(2)%></td>
											<td class='textday'><%=calendar.getDayofWeek(3)%></td>
											<td class='textday'><%=calendar.getDayofWeek(4)%></td>
											<td class='textday'><%=calendar.getDayofWeek(5)%></td>
											<td class='textday'><%=calendar.getDayofWeek(6)%></td>
											<td class='textday'><%=calendar.getDayofWeek(7)%></td>
										</tr>
							<%
									for (int y=0;y<6;y++)
									{

										out.print("<tr>");
										for (int x=0;x<7;x++)
										{
											out.print("<td class='textdate'>");
											out.print(calendar.getHTMLForCell(1, x, y));
											out.print("</td>");
										}
										out.println("</tr>");
									}
							%>
									</table>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>

</table>

<input id='cancel_button_hidden' type='image' src=''  border='0' name='cancel' style='visibility:hidden;height:0'>

</form>


</body>
</html>


<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\workman\datelookup.jsp.   -->
