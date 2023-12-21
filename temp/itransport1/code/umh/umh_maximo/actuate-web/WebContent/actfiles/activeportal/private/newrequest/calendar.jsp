<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
	
		CAUTION: This page has one form which will affect document.forms[0]
		Requires UTF-8 encoding
			allscript.js for parseDate and 
			browsertype.js for elementLocate
	
	Supported URL parameters:
		
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="java.util.Calendar,
				 java.text.SimpleDateFormat,
				 java.text.NumberFormat,
				 org.apache.struts.util.RequestUtils, 
				 org.apache.struts.action.Action,
				 com.actuate.reportcast.utils.*"
%>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 
	scope="session"/>

<%
	com.actuate.reportcast.utils.AcLocale acLocale = userinfobean.getAcLocale();

	Calendar cNow = Calendar.getInstance(acLocale.getJavaLocale());
	final String[] monthNames = acLocale.getMonthsOfYear(AcLocale.FULL);
	final String[] dayOfWeekNames = new String[7];
	final int[] iaDOW =
	{
		Calendar.SUNDAY,
		Calendar.MONDAY,
		Calendar.TUESDAY,
		Calendar.WEDNESDAY,
		Calendar.THURSDAY,
		Calendar.FRIDAY,
		Calendar.SATURDAY
	};

	String[] sa = acLocale.getDaysOfWeek(AcLocale.SHORT);

	for (int i = 0; i < 7; i++)
	{
		dayOfWeekNames[i] = sa[iaDOW[i]];
	}
	
	NumberFormat nfNumbers = NumberFormat.getInstance(acLocale.getJavaLocale());
	nfNumbers.setMaximumFractionDigits(0);
	nfNumbers.setMinimumFractionDigits(0);
	nfNumbers.setGroupingUsed(false);
%>



<SCRIPT language="javascript" src="<html:rewrite page="/js/calendarlayer.js"/>"></SCRIPT>


<SCRIPT>
var MSG_NOCOLUMNS = "<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "query.create.content.popup.nocolumn", null)) %>";
var ERRMSG_MISSING_JOB_NAME = '<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_MISSING_JOB_NAME",  null)) %>';
var ERRMSG_INVALID_RECURRING_TIME = '<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_INVALID_RECURRING_TIME",  null)) %>';
var ERRMSG_INVALID_ONCE_TIME = '<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_INVALID_ONCE_TIME",  null)) %>';
var ERRMSG_INVALID_ONCE_DATE = '<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_INVALID_ONCE_DATE",  null)) %>';
var ERRMSG_INVALID_START_DATE = '<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_INVALID_START_DATE",  null)) %>';
var ERRMSG_INVALID_END_DATE = '<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_INVALID_END_DATE",  null)) %>';
var MSG_DISABLED_CALENDAR = "<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "MSG_DISABLED_CALENDAR",  null)) %>";
var SCH_DT_FORMAT = "<%= acLocale.getDatePattern(AcLocale.SHORT) %>";
var SCH_TM_FORMAT = "<%= acLocale.getTimePattern(AcLocale.SHORT) %>";
// UPDATE AM/PM STRINGS FOR LOCALE SENSITIVE DATE GENERATION/PARSING
var LOCALIZED_AM = "<%= StaticFuncs.jsEncode(acLocale.getDateFormatSymbols().getAmPmStrings()[0]) %>";
var LOCALIZED_PM = "<%= StaticFuncs.jsEncode(acLocale.getDateFormatSymbols().getAmPmStrings()[1]) %>";

function clickLocalizedCalendar(event,control)
{
	if (control.disabled)
		return false;
	return getCalendarFor(event,control,SCH_DT_FORMAT,
		<%
			for (int i=0;i<12;i++) 
			{ 
		%>
			"<%= StaticFuncs.jsEncode(acLocale.getMonthsOfYear(AcLocale.FULL)[i]) %>",
		<%
			}
		%>
	"");
}

	if (document.layers) 
	{
		document.writeln("<layer id=\"PopUpCalendar\" name=\"PopUpCalendar\" pagex=\"0\" pagey=\"0\" width=\"200\" height=\"200\" z-index=\"100\" visibility=\"hide\" bgcolor=\"#FFFFFF\" onMouseOver=\"if(ppcTI){clearTimeout(ppcTI);ppcTI=false;}\" onMouseOut=\"checkMousePos(event)\">");
		document.writeln("<layer id=\"navSelector\" name=\"navSelector\" left=\"0\" top=\"0\" width=\"181\" height=\"27\" z-index=\"9\" visibility=\"inherit\">");
	}
	else
	{
		document.writeln("<div id=\"PopUpCalendar\" name=\"PopUpCalendar\" style=\"position:absolute; left:0px; top:0px; z-index:7; width:200px; height:34px; overflow: visible; visibility: hidden; background-color: #FFFFFF; border: 1px none #000000\" onMouseOver=\"if (ppcTI) { clearTimeout(ppcTI); ppcTI=false; }\" onMouseOut=\"checkMousePos(event)\">");
		document.writeln("<div id=\"navSelector\" name=\"navSelector\" style=\"position:absolute; left:0px; top:0px; z-index:9; width:181px; height:27px; overflow: visible; visibility:inherit\">");
	}


</SCRIPT>

<TABLE border="1" cellspacing="0" cellpadding="2" width="240" bordercolor="#000000" vspace="0" hspace="0">
	<form name="ppcNavBar">
		<tr>
			<td align="center" bgcolor="#CCCCCC" >
				<a href='javascript:moveMonth("Back")' onMouseOver='window.status="Previous Month"; return true;'>
					<img src="<html:rewrite page="/images/ltarrow.gif"/>" border="0" align="middle">
				</a>

				<font id="fntCalendarMonth">
					<select name="sMonth" onBlur="blockHide=false;" onFocus="blockHide=true;" 
						onChange="setCalendar(sYear.options[sYear.selectedIndex].value, this.options[this.selectedIndex].value);" 
						style="font-family: 'Arial Unicode MS', sans-serif; font-size: 9pt; ">
					<% for (int i = 0; i < 12; i++) { %>
						<option value="<%= i %>"><%= monthNames[i] %></option>
					<% } %>
					</select>
				</font>

				
				<font id="fntCalendarYear">
					<select name="sYear" onBlur="blockHide=false;" onFocus="blockHide=true;" 
						onChange="setCalendar(this.options[this.selectedIndex].value, sMonth.options[sMonth.selectedIndex].value)" 
						style="font-family: 'Arial Unicode MS', sans-serif; font-size: 9pt">
						<%
							int iYear = cNow.get(Calendar.YEAR);
							for (int i = iYear - 100; i < iYear + 100; i++)
							{
								%><option value="<%= i %>"><%= nfNumbers.format(i) %></option><% 
							} 
						%>
					</select>
				</font>

				<a href='javascript:moveMonth("Forward")' onMouseOver='window.status="Next Month"; return true;'>
					<img src="<html:rewrite page="/images/rtarrow.gif"/>" border="0" align="middle">
				</a>
			</td>
		</tr>
	</form>
</TABLE>


<script language="javascript">
	if (document.layers)
	{
		document.writeln("</layer>");
		document.writeln("<layer id=\"monthDays\" name=\"monthDays\" left=\"0\" top=\"30\" width=\"200\" height=\"17\" z-index=\"8\" bgcolor=\"#FFFFFF\" visibility=\"inherit\"> </layer></layer>");
	}
	else 
	{
		document.writeln("</div>");
		document.writeln("<div id=\"monthDays\" name=\"monthDays\" style=\"position:absolute; left:0px; top:30px; z-index:8; width:200px; height:17px; overflow: visible; visibility:inherit; background-color: #FFFFFF; border: 1px none #000000\"> </div></div>");
	}

	<%	for (int i = 0; i < 7; i++) { %>
		CALENDAR_WEEKDAYS[<%= i %>] = "<%= dayOfWeekNames[i] %>";
	<%	} %>
</script>

<noscript>
	<p><font color="#FF0000"><b>JavaScript is not activated</b></font></p>
</noscript>
