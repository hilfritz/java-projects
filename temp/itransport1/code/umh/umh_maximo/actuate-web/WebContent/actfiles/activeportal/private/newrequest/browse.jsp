<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	Description:
		included by browse.jsp
-------------------------------------------------------------------------- --%>

<%@ page contentType="text/html; charset=utf-8" %>
<%@ page import="com.actuate.reportcast.utils.*,
				 org.apache.struts.util.RequestUtils,
				 org.apache.struts.action.Action" %>
<%@ page import="java.util.StringTokenizer" %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" scope="session"/>
<jsp:useBean id="AcBrowseFileActionForm" class="com.actuate.activeportal.forms.AcBrowseFileActionForm" scope="request"/>
<jsp:useBean id="listOfFolders" class="java.util.Vector" scope="request"/>

<bean:size id="folderCount" name="listOfFolders"/>

<html>
<head>
	<title>
		<bean:message key="TTL_FOLDER_BROWSER" />
	</title>
	<link rel="stylesheet" type="text/css" href="css/allstyles.css">
	<script language="JavaScript" src="js/encoder.js"></script>
	<script language="javascript" src="js/allscripts.js"></script>

	<script>
		function clearFilter()
		{
			if (!window.opener.closed)
			{
				if(document.layers)
				{
					document.forms[0].elements[0].value = '';
				}
				else
				{
					document.forms[0].filter.value = '';
				}
				
				document.forms[0].submit();
			}
			else
			{
				window.close();
			}
		}

		function updateFolderName()
		{
			if (!window.opener.closed)
			{
				var fName;
				if(document.layers)
				{
					fName = document.forms[0].elements[3].value;
				}
				else
				{
					fName = document.forms[0].workingFolder.value;
				}
				
				if( fName == "")
				{
					alert("You have not selected a folder. Please select a folder or click on 'Cancel' if you do not want to choose a folder now.");
				}
				else
				{
					parent.opener.updateSelect(fName);
					window.close();
				}
			}
			else
			{
				window.close();
			}
		}
	</script>

</head>

<body topmargin="0" rightmargin="0" bottommargin="0" leftmargin="0" marginwidth="0" marginheight="0" scroll="no" >
	
			<html:form action="/browsefile" name="AcBrowseFileActionForm" type="com.actuate.activeportal.forms.AcBrowseFileActionForm" scope="request">
			<table border="1" width="100%" hight="20%" cellspacing="0" cellpadding="8" bgcolor="#efebde" class="filterBrowseRC">
				<TR>
					<TD bgcolor=white>
						<DIV id="breadCrumb">
							<font id="fntBannerText">
								<logic:iterate id="breadcrumb" indexId="index" type="com.actuate.activeportal.beans.LinkBean"
									name="breadcrumbs">				
									<logic:greaterThan name="index" value="0">&gt</logic:greaterThan>
									
									<%= breadcrumb %>
								</logic:iterate>
							</font>
						</DIV>
					</TD>
				</TR>
				<tr>
					<td nowrap>
						<table border="0" cellspacing="0" cellpadding="0" >
							<tr>
								<td id="smallInset">
									<font id="fntFilterElements">
										<bean:message key="LBL_FILTER"/>
									</font>
								</td>
								<td style="padding-left: 2pt;">
									<html:text size="17" property="filter"/>
								</td>
		
								<td style="padding-left: 10pt;">
									<html:submit property="fntFilterElements" styleClass="fntFilterElements">
										<bean:message key="BTN_APPLY"/>
									</html:submit>
								</td>
								<td  style="padding-left: 4pt;">
									<html:button property="fntFilterElements" styleClass="fntFilterElements" onclick="javascript:clearFilter()">
										<bean:message key="BTN_CLEAR"/>
									</html:button>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
	
			<html:hidden property="selectedItem"/>

			<table border="0" width="100%" height="70%"cellspacing="0" cellpadding="3">
				<logic:greaterThan name="folderCount" value="0">
					<tr valign="top">
						<td>
							<%	int nColumns = 3;
								int colWidth = 100 / nColumns;
							 %>
							<table width=100% border=0>
								<logic:iterate id="folder" type="com.actuate.schemas.File" indexId="index" collection="<%= listOfFolders %>">
									<% if (0 == (index.intValue()%nColumns)) out.println("<tr>"); %>
										<td width="<%=colWidth%>%">
											&nbsp;
											<img src="images/foldericon.gif" width="15" height="13">
											<a href="browsefile.do?selectedItem=<%= StaticFuncs.encode(folder.getName())%>&workingFolder=<%= StaticFuncs.encode(AcBrowseFileActionForm.getWorkingFolder())%>" class="lnkFolder">
												<bean:write name="folder" property="name"/>
											</a>
										</td>
									<% if ((nColumns - 1) == (index.intValue() % nColumns)) out.println("</tr>"); %>
								</logic:iterate>
							</table>
						</td>
					</tr>
					<% if (0 == (folderCount.intValue()%3)) out.println("<tr><td colspan=5>&nbsp;</td></tr>"); %>
				</logic:greaterThan>

				<logic:lessEqual name="folderCount" value="0">
					<tr>
						<td valign=top>
							<table border="0" width="100%" cellspacing="7" cellpadding="7" >
								<font id="fntStatus">
									&nbsp;&nbsp;
									<bean:message key="LBL_NO_SUBFOLDERS" arg0="<%=AcBrowseFileActionForm.getWorkingFolder() %>"/>
								</font>
							</table>
						</td>
					</tr>
				</logic:lessEqual>
			</table>

	
			<table border="1" width="100%" height="10%" cellspacing="0" cellpadding="8" class="filterBrowseRC" bgcolor="#efebde">
				<tr>
					<td nowrap>
						<table border="0" cellspacing="0" cellpadding="0">
							<tr>
								<td id="smallInset" nowrap>
									<font id="fntFilterElements">
										<bean:message key="LBL_SELECTED_ITEM" />
									</font>
								</td>
								<td style="padding-left: 2pt;">
									<html:text readonly="true" property="workingFolder" size="35"/>
								</td>
								
								<td style="padding-left: 10pt;">
									<html:button property="fntFilterElements" styleClass="fntFilterElements" onclick="updateFolderName()">
										<bean:message key="BTN_OK"/>
									</html:button>
								</td>
								<td style="padding-left: 4pt;" >
									<html:button property="fntFilterElements" styleClass="fntFilterElements" onclick="window.close()">
										<bean:message key="BTN_CANCEL"/>
									</html:button>
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</html:form>
	</body>
</html>

