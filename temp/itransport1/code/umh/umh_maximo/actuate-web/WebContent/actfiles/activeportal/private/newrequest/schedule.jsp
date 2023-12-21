<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:	
		included by newrequestpage.jsp
		
	Accessed URL parameters:
		none
-------------------------------------------------------------------------- --%>

<%@ page import="com.actuate.reportcast.utils.*, 
	org.apache.struts.util.RequestUtils, 
	org.apache.struts.action.Action,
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
<jsp:useBean id="useStartDate" class="java.lang.String" scope="request"/>
<jsp:useBean id="useEndDate" class="java.lang.String" scope="request"/>

<%
	com.actuate.reportcast.utils.AcLocale acLocale = userinfobean.getAcLocale();
	String[] recurringDayList = AcSubmitJobActionForm.recurringDayList;
	java.util.TimeZone timeZone = (java.util.TimeZone) userinfobean.getTimezone();
	java.util.Calendar cal = java.util.Calendar.getInstance(timeZone);
	int timeZoneOffset = cal.get(java.util.Calendar.DST_OFFSET) + cal.get(java.util.Calendar.ZONE_OFFSET);
%>

<table width="100%" border="0" cellspacing="0" cellpadding="5" class="propertysheet" bgcolor="#efebde">
	<TR><TD>
		<STYLE>
			.schedulePageInput { width: 240px;  }
		</STYLE>
		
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
								<html:text property="jobName" styleClass="schedulePageInput" size="35"/>
								&nbsp;*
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
								<html:radio property="scheduleType" value="immediate"
											onclick="setOnceDisabled(this.form,true); setRecurringDisabled(this.form,true)"/>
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
								<a name="calOnceDate"
									href="javascript:myVoid();"
									style="text-decoration: none"
									onClick="javascript:clickLocalizedCalendar(event, document.forms[0].onceDate)">
									<img src="<html:rewrite page="/images/calendar.gif"/>" border="0">
								</a>
								<font id="fntNewRequestProperty">
									&nbsp;(<%= StaticFuncs.htmlEncode(acLocale.getDatePattern(AcLocale.SHORT)) %>)&nbsp;
									<bean:message key="MSGT_AT"/>
								</font>						
							</TD>
						</TR>
						
						<TR>
							<TD>&nbsp;</TD>
							<TD colspan="2">
								<html:text property="onceTime" styleClass="schedulePageInput"/>
								<font id="fntNewRequestProperty">
									&nbsp;(<%= StaticFuncs.htmlEncode(acLocale.getTimePattern(AcLocale.SHORT)) %>)&nbsp;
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
								<html:select property="recurringDay" size="1">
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
									(<%= StaticFuncs.htmlEncode(acLocale.getTimePattern(AcLocale.SHORT)) %>)&nbsp;
								</font>
							</TD>
						</TR>
		
						<%-- Recurring START (specified date/time): SECTION --%>
						<TR>
							<TD>
								<html:checkbox property="useStartDateTime" onclick="toggleUseStartDate(this.form)"/>
								<html:hidden property="stringUseStartDateTime" />
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_START"/>
								</font>
							</TD>
							<TD colspan="2">
								<html:text property="startDate" styleClass="schedulePageInput"/>
								<a name="calStartDate"
									href="javascript:myVoid();"
									style="text-decoration: none"									
									onClick="javascript:clickLocalizedCalendar(event, document.forms[0].startDate)">
									<img src="<html:rewrite page="/images/calendar.gif"/>" border="0">
								</a>
								<font id="fntNewRequestProperty">
									&nbsp;(<%= StaticFuncs.htmlEncode(acLocale.getDatePattern(AcLocale.SHORT)) %>)
								</font>
							</TD>
						</TR>
		
						<%-- Recurring UNTIL (specified date/time): SECTION --%>
						<TR>
							<TD>
								<html:checkbox property="useEndDateTime" onclick="toggleUseEndDate(this.form)"/>
								<html:hidden property="stringUseEndDateTime" />
								<font id="fntNewRequestProperty">
									<bean:message key="MSGT_UNTIL"/>
								</font>
							</TD>
							<TD colspan=2>
								<html:text property="endDate" styleClass="schedulePageInput"/>
								<a name="calEndDate"
									href="javascript:myVoid();"
									style="text-decoration: none"
									onClick="javascript:clickLocalizedCalendar(event, document.forms[0].endDate)">									<img src="<html:rewrite page="/images/calendar.gif"/>" border="0">
								</a>
								<font id="fntNewRequestProperty">
									&nbsp;(<%= StaticFuncs.htmlEncode(acLocale.getDatePattern(AcLocale.SHORT)) %>)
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
				setDisabled(fm.onceDate,value);
				dt = new Date();
				dt.setTime(dt.getTime() + 600000 + dt.getTimezoneOffset() * 60000 + eval("<%=timeZoneOffset%>"));
				if(!value && fm.onceDate.value == "")
				{
					fm.onceDate.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getDatePattern(AcLocale.SHORT)) %>");
				}
				setDisabled(fm.onceTime,value);
				if(!value && fm.onceTime.value == "")
				{
					fm.onceTime.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getTimePattern(AcLocale.SHORT)) %>");
				}
			}

			function setRecurringDisabled(fm,value)
			{
				setDisabled(fm.recurringDay,value);
				setDisabled(fm.recurringTime,value);
				if(!value && fm.recurringTime.value == "")
				{
					dt = new Date();
					dt.setTime(dt.getTime() + 600000 + dt.getTimezoneOffset() * 60000 + eval("<%=timeZoneOffset%>"));
					fm.recurringTime.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getTimePattern(AcLocale.SHORT)) %>");
				}
				fm.useStartDateTime.disabled = value;
				fm.useEndDateTime.disabled = value;
				if(value)
				{
					fm.useStartDateTime.checked = false;
					fm.useEndDateTime.checked = false;
				}
								
				if(value)
				{
					setDisabled(fm.startDate,value);
					setDisabled(fm.endDate,value);
				}
			}
			
			function toggleUseStartDate(fm)
			{
				setDisabled(fm.startDate, !fm.useStartDateTime.checked);
				if(fm.useStartDateTime.checked && fm.startDate.value == "")
				{
					fm.stringUseStartDateTime.value = "true";
					dt = new Date();
					dt.setTime(dt.getTime() + dt.getTimezoneOffset() * 60000 + eval("<%=timeZoneOffset%>"));
					fm.startDate.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getDatePattern(AcLocale.SHORT)) %>");
				}
			}

			function toggleUseEndDate(fm)
			{
				setDisabled(fm.endDate, !fm.useEndDateTime.checked);
				if(fm.useEndDateTime.checked && fm.endDate.value == "")
				{
					dt = new Date();
					dt.setTime(dt.getTime() + 86400000 + dt.getTimezoneOffset() * 60000 + eval("<%=timeZoneOffset%>"));
					fm.stringUseEndDateTime.value = "true";
					fm.endDate.value = formatDate(dt, "<%= StaticFuncs.jsEncode(acLocale.getDatePattern(AcLocale.SHORT)) %>");
				}				
			}

			if (document.forms[0].scheduleType[0].checked) 
			{
				setOnceDisabled(document.forms[0], true);
				setRecurringDisabled(document.forms[0], true);
			} 
			else if (document.forms[0].scheduleType[1].checked) 
			{
				setRecurringDisabled(document.forms[0], true);
			} 
			if (document.forms[0].scheduleType[2].checked) 
			{
				setOnceDisabled(document.forms[0], true);
				toggleUseStartDate(document.forms[0]);
				toggleUseEndDate(document.forms[0]);
			}

		</SCRIPT>
	</TR></TD>
</table>

