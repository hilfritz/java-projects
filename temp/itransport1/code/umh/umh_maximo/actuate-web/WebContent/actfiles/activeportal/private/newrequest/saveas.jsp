<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:	
		included by submitjobpage.jsp
		
	Accessed URL parameters:
		none
-------------------------------------------------------------------------- --%>

<%@ page import="com.actuate.reportcast.utils.*, org.apache.struts.util.RequestUtils, org.apache.struts.action.Action" %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" scope="session"/>
<jsp:useBean id="saveOutput" class="java.lang.String" scope="request"/>
<jsp:useBean id="keep" class="java.lang.String" scope="request"/>
<jsp:useBean id="ifExist" class="java.lang.String" scope="request"/>
<jsp:useBean id="folderType" class="java.lang.String" scope="request"/>
<jsp:useBean id="absFolder" class="java.lang.String" scope="request"/>

<table width="100%" border="0" cellspacing="0" cellpadding="5" class="propertysheet" bgcolor="#efebde">
	<tr><td valign="top">
		<table width="100%" cellspacing="3" cellpadding="3">
			<tr>
				<td colspan="3">
					<input type="checkbox" name="saveOutput" onclick="toggleSaveOutput(this.form)">
					<html:hidden property="stringSaveOutput" />
					<font id="fntNewRequestPropertyHighlighted">
						<bean:message key="CB_SAVE_IN_SERVER"/>
					</font>
				</td>
			</tr>
			<tr><td colspan="3"><br></td></tr>
			<tr>
				<td colspan="3">
					&nbsp;
					<font id="fntNewRequestProperty">
						<bean:message key="MSGT_OUTPUT_LOCATION"/>
					</font>
				</td>
			</tr>
			<tr>
				<td colspan="3">
					&nbsp;&nbsp;

					<logic:equal name="userinfobean" property="homefolder" value=""> 
						<html:radio property="folderType" value="personal" disabled="true" />
					</logic:equal> 
					
					<logic:notEqual name="userinfobean" property="homefolder" value=""> 
						<html:radio property="folderType" value="personal" onclick="setAbsFolderDisabled(this.form,true)"/>
					</logic:notEqual> 
					
					<font id="fntNewRequestProperty">
						<bean:message key="CB_PERSONAL_FOLDER"/>
					</font>
				</td>
			</tr>
			<tr>
				<td colspan="1">
					&nbsp;&nbsp;
					<html:radio property="folderType" value="absolute" onclick="setAbsFolderDisabled(this.form,false)"/>
					<font id="fntNewRequestProperty">
						<bean:message key="CB_ABSOLUTE_FOLDER"/>
					</font>
				</td>
				<td colspan="2" nowrap >
					<html:text property="absFolder" style="BACKGROUND-COLOR:#ffffff;" size="35"/>
					<html:button property="browseFolder" onclick="openBrowser()">
						&nbsp;<bean:message key="BTN_BROWSE"/>&nbsp;
					</html:button>
				</td>
			</tr>
			<tr><td colspan="3"><br></td></tr>
			<tr>
				<td>
					&nbsp;
					<font id="fntNewRequestProperty">
						<bean:message key="MSGT_FILE_NAME"/>
					</font>
				</td>
				<td colspan="2">
					<html:text property="outputName" size="35"/>
					&nbsp;*
				</td>
			</tr>
			<tr>
				<td>
					&nbsp;
					<font id="fntNewRequestProperty">
						<bean:message key="MSGT_VERSION_NAME"/>
					</font>
				</td>
				<td colspan="2">
					<html:text property="versionName" size="35"/>
				</td>
			</tr>
			<tr><td colspan="3"><br></td></tr>
			<tr>
				<td colspan="3">
					&nbsp;
					<font id="fntNewRequestProperty">
						<bean:message key="MSGT_IF_EXISTS"/>
					</font>
				</td>
			</tr>
			<tr>
				<td colspan="3">
					&nbsp;&nbsp;
					<html:radio property="ifExists" value="create" onclick="toggleVersion(this.form, true)"/>
					<font id="fntNewRequestProperty">
						<bean:message key="CB_CREATE_NEW"/>
					</font>
				</td>
			</tr>
			<tr>
				<td colspan="2" width="40%" nowrap>
					&nbsp;&nbsp;
					<html:radio property="ifExists" value="replace" onclick="toggleVersion(this.form, false)"/>
					<font id="fntNewRequestProperty">
						<bean:message key="CB_REPLACE_LATEST"/>
					</font>
				</td>
				<td width="60%">
					<html:checkbox property="keep" value="ON" onclick="toggleNVersions(this.form)"/>
					<html:hidden property="stringKeep" />
					<font id="fntNewRequestProperty">
						<bean:message key="CB_KEEP_LATEST"/>
					</font>
					<html:text property="numVersions" size="5" maxlength="10"/>
					<font id="fntNewRequestProperty">
						<bean:message key="CB_VERSIONS"/>
					</font>
				</td>
			</tr>
			<tr><td colspan="3"><br></td></tr>
		</table>
	</td></tr>
</table>

<script>
	var winBrowser = null;
	var isNS4 = (navigator.appName == "Netscape" && parseInt(navigator.appVersion) == 4);
	
	function openBrowser()
	{
		if(document.AcSubmitJobActionForm.absFolder.disabled)
		{
			return;
		}

		var wrkFld = document.AcSubmitJobActionForm.absFolder.value;
		winBrowser = openWindow (winBrowser, '<%=request.getContextPath()%>' + '/browsefile.do?workingFolder=' + encode(wrkFld), 700, 500);
	}

	function openWindow(winVar, url, width, height, name)
	{
		var tmpName = "";
		if (name) tmpName = name;
		if (winVar != null && !winVar.closed)
		{
			winVar.focus();
			return winVar;
		}

		if (navigator.appName != "Netscape")
			winVar = window.open(url, tmpName, 'width='+width+' height='+height+' toolbar=no location=no status=no menubar=no resizable=yes');
		else
			winVar = window.open(url, tmpName, 'width='+width+',height='+height+',toolbar=no,location=no,status=no,menubar=no,resizable=no');
		winVar.focus();
		return winVar;
	}

	function updateSelect(value)
	{
		document.AcSubmitJobActionForm.absFolder.value = value;
	}

	function setAbsFolderDisabled(fm, value)
	{
		fm.absFolder.disabled = value;
		if (value)
		{
			fm.absFolder.value = "";
		}
		else
		{
			fm.absFolder.value = "<bean:write name="absFolder" />";
		}
	}

	function toggleSaveOutput(fm)
	{
		if(!fm.saveOutput.checked)
		{
			fm.stringSaveOutput.value = "false";
		}
		else
		{
			fm.stringSaveOutput.value = "true";
		}
	}

	function toggleVersion(fm, value)
	{
		if(!value)
		{
			fm.keep.disabled = !value;
			if (!isNS4)
			{
				setDisabled(fm.numVersions,!value);
			}
		}
		else
		{
			fm.keep.disabled = !value;
			if (!isNS4)
			{
				setDisabled(fm.numVersions, !fm.keep.checked);
			}
		}
	}
	
	function toggleNVersions(fm)
	{
		if (!isNS4)
		{
			setDisabled(fm.numVersions,!fm.keep.checked);
		}
		
		if(!fm.keep.checked)
		{
			fm.numVersions.value = "";
			fm.stringKeep.value = "false";
		}
		else
		{
			fm.stringKeep.value = "true";
		}
	}
	
	<logic:equal name="saveOutput" value="true">
		document.forms[0].saveOutput.checked = true;
	</logic:equal>
	<logic:equal name="saveOutput" value="false">
		document.forms[0].saveOutput.checked = false;
	</logic:equal>
	document.forms[0].keep.checked = true;
	document.forms[0].stringKeep.value = "true";
	<logic:equal name="keep" value="false">
		if (!isNS4)
		{
			setDisabled(document.forms[0].numVersions, true);
		}
		document.forms[0].keep.checked = false;
		document.forms[0].stringKeep.value = "false";
	</logic:equal>
	<logic:equal name="folderType" value="personal">
		setAbsFolderDisabled(document.forms[0], true, "");
	</logic:equal>
	<logic:equal name="ifExist" value="replace">
		toggleVersion(document.forms[0], false);
	</logic:equal>

	ERRMSG_EMPTY_OUTPUT_DOC = "<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_EMPTY_OUTPUT_DOC",  null)) %>";
	ERRMSG_KEEP_NUMBER_INVALID = "<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_KEEP_NUMBER_INVALID",  null)) %>";
	ERRMSG_INVALID_OUTPUT_FOLDER = "<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_INVALID_OUTPUT_FOLDER",  null)) %>";
	ERRMSG_INVALID_START_CHAR = "<%= StaticFuncs.jsEncode(RequestUtils.message(pageContext, Action.MESSAGES_KEY, Action.LOCALE_KEY, "ERRMSG_INVALID_START_CHAR",  null)) %>";

</script>
