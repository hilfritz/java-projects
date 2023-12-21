<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:	
		included by runpage.jsp, similar to submitjobpage.jsp
	Requirement for calendar control:
		query.js, calendar.jsp(watch for form object in calendar.jsp)
		
	Accessed URL parameters:
		none
-------------------------------------------------------------------------- --%>
<%@ page import="com.actuate.reportcast.utils.*,
	com.actuate.activeportal.forms.AcSubmitJobActionForm" %>




<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

 
<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" scope="session"/>
<jsp:useBean id="scheduleType" class="java.lang.String" scope="request"/>


<%
	com.actuate.reportcast.utils.AcLocale acLocale = userinfobean.getAcLocale();
	String[] recurringDayList = AcSubmitJobActionForm.recurringDayList;

	String dateFormat = acLocale.getDatePattern(AcLocale.SHORT);
	String timeFormat = acLocale.getTimePattern(AcLocale.SHORT);

	java.util.TimeZone timeZone = (java.util.TimeZone) userinfobean.getTimezone();
	java.util.Calendar cal = java.util.Calendar.getInstance(timeZone);
	int timeZoneOffset = cal.get(java.util.Calendar.DST_OFFSET) + cal.get(java.util.Calendar.ZONE_OFFSET);
%>	

<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<SCRIPT>
// functions used specific to this page
function onSubmitValidate()
{
	var recurringTime = document.forms[0].recurringTime;
	var onceDate = document.forms[0].onceDate;
	var onceTime = document.forms[0].onceTime;
	var startDate = document.forms[0].startDate;
	var endDate = document.forms[0].endDate;
	
	// validate once date, time
	if (document.forms[0].scheduleType[1].checked)
	{
		if (isDateValid(onceDate.value, SCH_DT_FORMAT) == false)
		{
			alert(messageFormat(ERRMSG_INVALID_ONCE_DATE,
				new Array(onceDate.value, SCH_DT_FORMAT)));
			onceDate.focus();
			return false;
		}
		if (isDateValid(onceTime.value, SCH_TM_FORMAT) == false)
		{
			alert(messageFormat(ERRMSG_INVALID_ONCE_TIME,
				new Array(onceTime.value, SCH_TM_FORMAT)));
			onceTime.focus();
			return false;
		}
	}

	// validate recurring
	if (document.forms[0].scheduleType[2].checked)
	{
		if (!isDateValid(recurringTime.value, SCH_TM_FORMAT))
		{
			alert(messageFormat(ERRMSG_INVALID_RECURRING_TIME, 
				new Array(recurringTime.value, SCH_TM_FORMAT)));
			recurringTime.focus();
			return false;
		}
		if (document.forms[0].useStartDateTime.checked)
		{
			if (!isDateValid(startDate.value, SCH_DT_FORMAT))
			{
				alert(messageFormat(ERRMSG_INVALID_START_DATE, 
					new Array(startDate.value, SCH_DT_FORMAT)));
				startDate.focus();
				return false;
			}			
		}
		if (document.forms[0].useEndDateTime.checked)
		{
			if (!isDateValid(endDate.value, SCH_DT_FORMAT))
			{
				alert(messageFormat(ERRMSG_INVALID_END_DATE, 
					new Array(endDate.value, SCH_DT_FORMAT)));
				endDate.focus();
				return false;
			}			
		}
	}	
	return true;
}
</SCRIPT>

<STYLE>
	.schedulePageInput { width: 240px;  }
</STYLE>


<TABLE width="100%" height="450" cellspacing="0" cellpadding="0" valign="top"
	class="propertysheet2" >

	<TR valign="top">
	<TD>
	<TABLE border=0 cellspacing="10" cellpadding=0 width="100%" height="100%">

	<!-- Choose the fields to include to your query -->

	<TR>
		<TD><B><bean:message key="query.run.schedule.label.instruction"/></B></TD>
	</TR>
		<TR><TD>
		
		<table width="100%" height="100%" cellspacing="0" cellpadding="0">
			<TR>
				<TD valign="top">
					<table width="100%" border=0 cellspacing="1" cellpadding="1">
		
						<%-- Job Name: FIELD --%>
						<TR>
							<TD width="30%">
								&nbsp;
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_JOB_NAME"/>
								</font>
							</TD>
							<TD colspan="3" width="70%">
								<html:text property="jobName" style="width: 100%" size="35"/>
							</TD>
						</TR>
		
						<%-- Vertical spacing --%>
						<TR><TD colspan="4"><br></TD></TR>
		
						<%-- Schedule Details: FIELD --%>
						<TR>
							<TD rowspan="10" valign="top">
								&nbsp;
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_SCHEDULE_DETAILS"/>
								</font>
							</TD>
		
							<%-- Right now (Immediately): SECTION --%>
							<TD width="15%" nowrap>
								<%
									boolean scheduleRightNowDisabled = false;
								%>
								<logic:present name="createQueryBean" property="jobId">
									<% scheduleRightNowDisabled = true; %>
								</logic:present>
								<html:radio property="scheduleType" value="immediate"
											disabled="<%= scheduleRightNowDisabled %>"
											onclick="setOnceDisabled(this.form,true); setRecurringDisabled(this.form,true)" />
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_IMMEDIATELY"/>
								</font>
							</TD>
							<TD colspan="2" width="65%">
								&nbsp;
							</TD>
						</TR>
		
						<%-- Vertical spacing --%>
						<TR><TD colspan="3">&nbsp;</TD></TR>
		
						<%-- Once SECTION --%>
						<TR>
							<TD nowrap>
								<html:radio property="scheduleType" value="once"
											onclick="setOnceDisabled(this.form,false); setRecurringDisabled(this.form,true)"/>
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_ONCE"/>
								</font>
							</TD>
							<TD colspan="2" nowrap>
								<html:text property="onceDate" styleClass="schedulePageInput"/>
								<a name="calOnceDate" href="javascript: myVoid();"
									style="text-decoration: none"
									onClick='javascript:clickLocalizedCalendar(event,
										document.forms[0].onceDate);'>
									<img src="<html:rewrite page="/images/calendar.gif"/>" border="0">
								</a>
								<font id="fntNewRequestProperty">
									&nbsp;(<%= dateFormat %>)&nbsp;
									<bean:message key="MSGT_AT"/>
								</font>						
							</TD>
						</TR>
						
						<TR>
							<TD>&nbsp;</TD>
							<TD colspan="2">
								<html:text property="onceTime" styleClass="schedulePageInput"/>
								<font id="fntNewRequestProperty">
									&nbsp;(<%= timeFormat %>)&nbsp;
								</font>
							</TD>
						</TR>
		
						<%-- Vertical spacing --%>
						<TR><TD colspan="3">&nbsp;</TD></TR>
		
						<%-- Recurring (at specified dates/times): SECTION --%>
						<TR>
							<TD nowrap>
								<html:radio property="scheduleType" value="recurring"
											onclick="setOnceDisabled(this.form,true); setRecurringDisabled(this.form,false)"/>
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_RECURRING"/>
								</font>
							</TD>
							<TD colspan="2">
								<html:select property="recurringDay" size="1"
									styleClass="schedulePageInput">
									<%
										for(int i = 0; i < recurringDayList.length; i++)
										{
									%>
										<html:option value="<%=recurringDayList[i]%>">
											<bean:message key="<%=recurringDayList[i]%>"/>
										</html:option>
									<%
										}
									%>
								</html:select>
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_AT"/>
								</font>
							</TD>
						</TR>
						<TR>
							<TD>&nbsp;</TD>
							<TD colspan="2">
								<html:text property="recurringTime" styleClass="schedulePageInput"/>
								<font id="fntNewRequestProperty">
									(<%= timeFormat %>)&nbsp;
								</font>
							</TD>
						</TR>
		
						<%-- Recurring START (specified date/time): SECTION --%>
						<TR>
							<TD>
								<html:checkbox property="useStartDateTime" onclick="toggleUseStartDate(this.form)"/>
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_START"/>
								</font>
							</TD>
							<TD colspan="2">
								<html:text property="startDate" styleClass="schedulePageInput"/>
								<a name="calOnceDate" href="javascript: myVoid();"
									style="text-decoration: none"
									onClick='javascript:clickLocalizedCalendar(event,
										document.forms[0].startDate);'>
									<img src="<html:rewrite page="/images/calendar.gif"/>" border="0">
								</a>
								<font id="fntNewRequestProperty">
									&nbsp;(<%= dateFormat %>)
								</font>
							</TD>
						</TR>
		
						<%-- Recurring UNTIL (specified date/time): SECTION --%>
						<TR>
							<TD>
								<html:checkbox property="useEndDateTime" onclick="toggleUseEndDate(this.form)"/>
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_UNTIL"/>
								</font>
							</TD>
							<TD colspan=2>
								<html:text property="endDate" styleClass="schedulePageInput"/>
								<a name="calOnceDate" href="javascript: myVoid();"
									style="text-decoration: none"
									onClick='javascript:clickLocalizedCalendar(event,
										document.forms[0].endDate);'>
									<img src="<html:rewrite page="/images/calendar.gif"/>" border="0">
								</a>
								<font id="fntNewRequestProperty">
									&nbsp;(<%= dateFormat %>)
								</font>
							</TD>
						</TR>
		
						<%-- Vertical spacing --%>
						<TR><TD colspan="3"><br></TD></TR>
		
					</table>
				</TD>
			</TR>
		</table>

		<SCRIPT>
			function setOnceDisabled(fm,value)
			{
				setControlDisabled(fm.onceDate,value);
				setControlDisabled(fm.onceTime,value);
				if (!value) {
					dt = new Date();
					dt.setTime(dt.getTime() + 600000 + dt.getTimezoneOffset() * 60000 + eval("<%=timeZoneOffset%>"));
					if (fm.onceDate.value == "")
						fm.onceDate.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getDatePattern(AcLocale.SHORT)) %>");
					if (fm.onceTime.value == "")
						fm.onceTime.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getTimePattern(AcLocale.SHORT)) %>");				
				}
			}

			function setRecurringDisabled(fm,value)
			{
				setControlDisabled(fm.recurringDay,value);
				setControlDisabled(fm.recurringTime,value);
				fm.useStartDateTime.disabled = value;
				fm.useEndDateTime.disabled = value;
				fm.useStartDateTime.checked = false;
				fm.useEndDateTime.checked = false;
				
				if(value)
				{
					setControlDisabled(fm.startDate,value);
					setControlDisabled(fm.endDate,value);
				}
				else
				{
					dt = new Date();
					dt.setTime(dt.getTime() + 600000 + dt.getTimezoneOffset() * 60000 + eval("<%=timeZoneOffset%>"));
					if (fm.recurringTime.value == "")
						fm.recurringTime.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getTimePattern(AcLocale.SHORT)) %>");
				}
			}
			
			function toggleUseStartDate(fm)
			{
				setControlDisabled(fm.startDate, !fm.useStartDateTime.checked);
				if (fm.useStartDateTime.checked && "" == fm.startDate.value)
				{
					dt = new Date();
					dt.setTime(dt.getTime() + dt.getTimezoneOffset() * 60000 + eval("<%=timeZoneOffset%>"));
					fm.startDate.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getDatePattern(AcLocale.SHORT)) %>");
				}
			}

			function toggleUseEndDate(fm)
			{
				setControlDisabled(fm.endDate, !fm.useEndDateTime.checked);
				if (fm.useEndDateTime.checked && "" == fm.endDate.value)
				{
					dt = new Date();
					dt.setTime(dt.getTime() + 86400000 + dt.getTimezoneOffset() * 60000 + eval("<%=timeZoneOffset%>"));

					fm.endDate.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getDatePattern(AcLocale.SHORT)) %>");
				}
			}

			if (document.forms[0].scheduleType[0].checked) {
				setOnceDisabled(document.forms[0], true);
				setRecurringDisabled(document.forms[0], true);
			} else if (document.forms[0].scheduleType[1].checked) {
				setRecurringDisabled(document.forms[0], true);
			} else if (document.forms[0].scheduleType[2].checked) {
				setOnceDisabled(document.forms[0], true);
				toggleUseStartDate(document.forms[0]);
				toggleUseEndDate(document.forms[0]);
			}
			
		</SCRIPT>
	</TR></TD>

	<TR height=100% valign="bottom"><TD>
		<jsp:include page="buttons.jsp" flush="true"/>
	</TD></TR>

	</TABLE>
	</TD>
	</TR>

</TABLE>

<%-- HELP LINK JAVASCRIPT ------------------------------------------------ --%>
<SCRIPT language="javascript">
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Query_schedule", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
</SCRIPT>
<%-- HELP LINK JAVASCRIPT ------------------------------------------------ --%>
