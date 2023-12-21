<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	Description:	
		List available:
		- folders
		- documents 
		- executables. 
		- and actuate query 
		the login user can access.
		
	Accessed URL parameters:
		none
-------------------------------------------------------------------------- --%>
<%@ page contentType="text/html; charset=utf-8" %>

<%@ page import="java.util.*,
	java.text.SimpleDateFormat,
	com.actuate.reportcast.dstruct.FileType,
	com.actuate.reportcast.dstruct.JsprcBrowserSettings,
	com.actuate.reportcast.utils.*" %>

<%@ page import="ReadPropFile" %>
<%@ page import="javax.servlet.*" %>
<%-- TAG LIBRARIES ------------------------------------------------------- --%>

<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 
	scope="session"/>
<jsp:useBean id="AcBrowserSettings" class="com.actuate.reportcast.dstruct.JsprcBrowserSettings"
	scope="session"/>

<jsp:useBean id="listOfDocuments" class="java.util.Vector" scope="request"/>
<jsp:useBean id="listOfExecutables" class="java.util.Vector" scope="request"/>
<jsp:useBean id="listOfFolders" class="java.util.Vector" scope="request"/>
<jsp:useBean id="listOfQuery" class="java.util.Vector" scope="request"/>
<jsp:useBean id="listOfDataSrc" class="java.util.Vector" scope="request"/>

<jsp:useBean id="previousName" class="java.lang.String" scope="page"/>

<bean:size id="folderCount" name="listOfFolders"/>
<bean:size id="documentCount" name="listOfDocuments"/>
<bean:size id="executableCount" name="listOfExecutables"/>
<bean:size id="queryCount" name="listOfQuery"/>
<bean:size id="dataSrcCount" name="listOfDataSrc"/>

<%	
	ReadPropFile propObj = new ReadPropFile();
	
	String[][] sections = new String[1000][2];
	String[][] folders = new String[1000][2];
	String[][] reports = new String[1000][2];
	
	String emptyString = "";	// BUG NEEDED FOR WEBSPHERE
	String openNewWindow = String.valueOf( AcBrowserSettings.openNewBrowserForViewing());
	String popUpWindowName = StaticFuncs.jsEncode( "AcWizardWindowForJSP"+String.valueOf(Math.abs(request.getSession().getId().hashCode())));
	int printedCount = 0;
	String strCookie = "";
	
	sections = propObj.getSections(getClass().getResourceAsStream("/propfiles/sections.properties"));
	folders = propObj.getSections(getClass().getResourceAsStream("/propfiles/folders.properties"));
	reports = propObj.getSections(getClass().getResourceAsStream("/propfiles/reports.properties"));
	
	String startupMsg = request.getParameter("startupmessage");
	if (startupMsg != null && startupMsg.length() > 0)
	{
		startupMsg = StaticFuncs.jsEncode(startupMsg);
	}
%>

<%-- --------------------------------------------------------------------------
	HTML
-------------------------------------------------------------------------- --%>
<style type="text/css">
<!--
	td.indent{text-indent:0.5in; font-family: arial; font-size: 11pt}
	td.module{font-family: arial; font-size: 12pt; font-weight: bold; color:#336699}
	td.tdback {background-image: URL(/actuate/default/images/hpnavbg_maximologo.gif);background-repeat:no-repeat} 
	A:link {color:"#336699";}
	A:visited {color:"#336699";}
	A:hover {color:red;}
	.channellink:link {color:"#336699";}
	.channellink:visited {color:"#336699";}
	.channellink:hover {color:red;}
	.pagetitlelink:link {color:white;}
	.pagetitlelink:visited {color:white;}
	.pagetitlelink:hover {color:red;}
	.searchresultlink:link {color:"#003399";}
	.searchresultlink:visited {color:"#6699CC";}
	.searchresultlink:hover {color:red;}
	.toclink:link {color:"#000000"; font-size:10pt; font-family:"Arial";}
	.toclink:hover {color:"#FF0000"; font-size:10pt; font-family:"Arial";}
	
// -->
</style>
<SCRIPT>

function gotoFolder(parentFolder,folderName)
{
	document.forms[0].folder.value = parentFolder+folderName;
	document.forms[0].submit();
}

// openViewer
// 		format = 'PDF','DHTML'
//			'ExcelDisplay' for ROI
//			'ExcelDataDump',
//				'analysis'
function openViewer(fileName, newWindow, format)
{
	//	WinName is not necessary
	var winName = 'ViewFrame' + '<%= StaticFuncs.encode(userinfobean.getUserid(),'_') %>';
	var winURL = "<%= request.getContextPath() %>";

	if ('analysis' == format)
		winURL += "/servlet/DownloadSearchResult?name=" + encode(fileName) + "&format="+format;
	else if ('ExcelDataDump' == format)
		winURL += "/servlet/GetReportData?name=" + encode(fileName) + "&format="+format;
	else if ('PDF' == format)
		winURL += "/servlet/GetReportData?name=" + encode(fileName) + "&format="+format;
	else
		winURL += "/viewer/viewframeset.jsp?name=" + encode(fileName) + "&format="+format;

	if (newWindow)
		window.open(winURL, winName);
	else
		window.location.href = winURL;
}

var informationObjectCount = <bean:write name="dataSrcCount"/>;
var queryCount = <bean:write name="queryCount"/>;

</SCRIPT>

<!---------------------------------------------------------------------------->
<!-- THE ONE AND ONLY HTML FORM ---------------------------------------------->
<!---------------------------------------------------------------------------->



<%
	String folderPath = userinfobean.getCurrentfolder();

	com.actuate.reportcast.utils.AcLocale acLocale = 
		userinfobean.getAcLocale();
	TimeZone timeZone = userinfobean.getTimezone();	
	FileTypeManager ftm = FileTypeManager.instance();	
	SimpleDateFormat simpleDateFormat = // for fa_IR locale i18n doesn't work
		(SimpleDateFormat) acLocale.getDateTimeInstance(AcLocale.SHORT, AcLocale.SHORT);
	simpleDateFormat.setDateFormatSymbols(acLocale.getDateFormatSymbols());
%>

<%!
	GregorianCalendar adjustTimezone(Calendar calendar,TimeZone timeZone)
	{
		calendar.setTimeZone(timeZone);
		return new GregorianCalendar(
			calendar.get(Calendar.YEAR),
			calendar.get(Calendar.MONTH),
			calendar.get(Calendar.DAY_OF_MONTH),
			calendar.get(Calendar.HOUR_OF_DAY),
			calendar.get(Calendar.MINUTE),
			calendar.get(Calendar.SECOND));
	}
%>


<!---------------------------------------------------------------------------->
<!-- THE ONE AND ONLY HTML FORM ---------------------------------------------->
<!---------------------------------------------------------------------------->

<html:form action="/getfolderitems" scope="request" method="get">
	
	<input type="hidden" name="folder" value="<%= folderPath %>">
	

<!---------------------------------------------------------------------------->
<!-- FILTER SECTION: THIS TABLE REPRESENTS THE FILTER COMPONENTS ------------->
<!---------------------------------------------------------------------------->
<logic:equal name="generalFilterActionForm" property="filterEnabled" value="true" >
	<table bgcolor="#efebde" width="100%" cellspacing="0" cellpadding="8" class="filter">
		<tr>
			<td>
				<table border="0" cellspacing="0" cellpadding="3">
					<tr>
						<td id="smallInset">
							<font id="fntFilterElements">
								<bean:message key="FLT_FILTER"/>
							</font>
						</td>

						<td>
							<%-- TEXTFIELD: THE TEXTFIELD CONTAINING THE FILTER STRING --%>
							<html:text property="filter" onkeypress="clickOnEnter(event,this.form.applyFilterButton)"/>
						</td>


						<td nowrap>
							<%-- CHECKBOX: LATEST VERSION --%>
							<html:checkbox property="onlyLatest" accesskey="l" value="true"/>
							<font id="fntFilterElements">
								<bean:message key="FLT_LATEST_ONLY"/>
							</font>
						</td>

						<td nowrap>
							<%-- CHECKBOX: ENABLE FOLDERS TO BE LISTED --%>
							<html:checkbox property="showFolders" accesskey="o" value="true"/>
							<font id="fntFilterElements">
								<bean:message key="FLT_SHOW_FOLDERS"/>								
							</font>
						</td>

						<td rowspan="2">
							<%-- BUTTON: APPLY SUBMITS THE MAIN FORM --%>
							<input type="hidden" name="applyFilter"/>
							<html:submit property="applyFilterButton" styleClass="fntFilterElements" 
								onclick="this.form.applyFilter.value = true">
								<bean:message key="BTN_APPLY"/>
							</html:submit>
						</td>
						<td rowspan="2">
							<%-- BUTTON: CLEAR RESETS UI ELEMENT STATES --%>
							<input type="hidden" name="resetFilter"/>
							<html:submit property="" styleClass="fntFilterElements"
								onclick="this.form.resetFilter.value = true">
								<bean:message key="BTN_RESET"/>
							</html:submit>							
						</td>

					</tr>

					<tr>
						<td>&nbsp;</td>
						<td>&nbsp;</td>

						<td nowrap>
							<%-- CHECKBOX: ENABLE DOCUMENTS TO BE LISTED --%>
							<html:checkbox property="showDocuments" accesskey="c" value="true"/>
							<font id="fntFilterElements">
								<bean:message key="FLT_SHOW_DOCUMENTS"/>
							</font>
						</td>

						<td nowrap>
							<%-- CHECKBOX: ENABLE EXECUTABLES TO BE LISTED --%>
							<html:checkbox property="showExecutables" accesskey="x" value="true"/>
							<font id="fntFilterElements">
								<bean:message key="FLT_SHOW_EXECUTABLES"/>
							</font>
						</td>

					</tr>
				</table>
			</td>
		</tr>
	</table>
</logic:equal>

</html:form>

<!---------------------------------------------------------------------------->
<!-- EMPTY FOLDER MESSAGE ---------------------------------------------------->
<!---------------------------------------------------------------------------->

<%
  if (0==folderCount.intValue()+documentCount.intValue()+
  			executableCount.intValue()+queryCount.intValue()+dataSrcCount.intValue() ) 
  { 
%>
    <FONT id="fntFileDetail">
     <%
	     String FileFolderFiltering = userinfobean.getFileFolderFiltering();
     
    	 if( FileFolderFiltering.equalsIgnoreCase("true") )
	     {
    	    String filter = userinfobean.getFilter().trim();
        	if ( filter.equals("") || filter.equals("*") )
	        {
	 %>
	       		<bean:message key="MSG_EMPTY_FOLDER"/>
	    	<%
		    }
		    else
	    	{
		    %>
	       		<bean:message key="MSG_EMPTY_FOLDER_MATCHING_CRITERIA"/>
		    <%
		    }
	     }
    	 else
	     {
     %>
       		<bean:message key="MSG_EMPTY_FOLDER"/>
     <%      	
    	 }
	 %>
	</FONT>  
<%
  }   
 %> 




<!---------------------------------------------------------------------------->
<!-- FOLDERS --> 
<!---------------------------------------------------------------------------->
<TABLE WIDTH=100% border=0 cellspacing=0 cellpadding=2>
<%
int lenStrPath = 0;
int splitMarkPath = 0;
String folderPathTemp = "";
lenStrPath = folderPath.length();
folderPathTemp = folderPath.substring(1, lenStrPath);
splitMarkPath = folderPathTemp.indexOf("/");
splitMarkPath++;
String folderPathTest = "";
folderPathTest = folderPath.substring(0, splitMarkPath) + "/";

if ( folderPathTest.compareTo(folderPath) == 0 ) {
	String[] folderList = new String[1000];
	for (int index=0;index<listOfFolders.size();index++) {
			com.actuate.schemas.File folder = null;
				folder =
				(com.actuate.schemas.File)listOfFolders.elementAt(index);
		folderList[index] = folder.getName();
	}
	
	String sectionLabel = "";
	int jSection = 0;
	
	while (sections[jSection][0] != null) {
	 	String foundFlag = "false";
		int iSection = 0;
		int sectionNum = 0;
		while (sections[iSection][0] != null && foundFlag == "false") {
			int jPlusOne = jSection+1;
			sectionNum = Integer.parseInt(sections[iSection][0]);
			if (sectionNum == jPlusOne) {
				sectionLabel = sections[iSection][1];
				foundFlag = "true";
			}
			iSection++;
	
		}
	%>
		<TR>
			<TD class="module">
				<%= sectionLabel %>
			</TD>
		</TR>
	
		<TR><td colspan="8" width="800" class="indent">
		<% 
					String folderLabel = "";
				 	String foundFolderFlag = "false";
					int iFolder = 0;
					int foundFolderCnt = 0;
					String[][] folderListArray = new String[1000][3];
					while (folders[iFolder][0] != null) {
						String strFolderName = "";
						String PropValue = "";
						String folderLabelName = "";
						String folderSection = "";
						String folderOrder = "";
						int lenStr = 0;
						int splitMark = 0;
						PropValue = folders[iFolder][1];
						lenStr = PropValue.length();
						splitMark = PropValue.indexOf(",");
						if (splitMark > -1) {
							folderLabelName = PropValue.substring(0, splitMark);
				 			folderSection = PropValue.substring(++splitMark, lenStr);
							lenStr = folderSection.length();
							splitMark = folderSection.indexOf(",");
							if (splitMark > -1) {
				 				folderOrder = folderSection.substring(++splitMark, lenStr);
								folderSection = folderSection.substring(0, splitMark-1);
							}
						} else {
							folderLabelName = PropValue;
						}
						strFolderName = folders[iFolder][0];
						int folderNum = 0;
						if (folderSection != "") {
							folderNum = Integer.parseInt(folderSection);
						}
						int folderCnt = 0;
						String folderFound = "false";
						int folderOrderNum = Integer.parseInt(folderOrder);
						while (folderList[folderCnt] != null && folderFound == "false") {
							if (folderNum == sectionNum) {
								folderLabel = folderLabelName;
								folderListArray[folderOrderNum][0] = StaticFuncs.jsEncode(folderPath);
								folderListArray[folderOrderNum][1] = StaticFuncs.jsEncode(folders[iFolder][0]);
								folderListArray[folderOrderNum][2] = folderLabel;
								folderFound = "true";
								foundFolderCnt++;
							}
							folderCnt++;
						}
					 iFolder++;
				    }
					for (int folderLoop = 1; folderLoop < foundFolderCnt+1; folderLoop++) {
					 			%>
								<A	href="javascript:gotoFolder('<%= folderListArray[folderLoop][0] %>','<%= folderListArray[folderLoop][1] %>')"
									class="lnkFolder"><%= folderListArray[folderLoop][2] %></A>&nbsp;&nbsp;
								<%
					 
					 }
				
		%>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<hr align="left" size="1" width="800" noshade color="#84A3C1">
		</TD></TR>
		<%
		jSection++;
	}
}
%>
<!---------------------------------------------------------------------------->
<!--  Information Objects You Can Query --> 
<!---------------------------------------------------------------------------->

<logic:greaterThan name="dataSrcCount" value="0">

	<TR>
		<TD width="100%" colspan="5" id="colorBG"
				onmouseover="window.status=informationObjectCount + ' <bean:message key="query.list.label.infoobject"/>'">
			<font id="fntFileBar">&nbsp;&nbsp;<bean:message key="query.list.label.infoobject"/></font>
		</TD>
	</TR>

	<% pageContext.setAttribute("previousName", "", PageContext.PAGE_SCOPE); %>

	<!-- Iterate through the list of information object ---------------------->

	<logic:iterate id="document" type="com.actuate.schemas.File"
		indexId="index" collection="<%= listOfDataSrc %>">
		<%
			String filename = document.getName();
			String latestEncyclopediaName = StaticFuncs.encode(folderPath + document.getName());	
		  	String smallIconURL = ftm.getFileTypeSmallIconURL(acLocale,userinfobean.getServerurl(),
				userinfobean.getVolume(), document.getFileType(), userinfobean.getAuthid());
		  	String fileDetailPage = "/getfiledetails.do?name="+ latestEncyclopediaName;

		  	String createHref="openPopupWindow('"+request.getContextPath()+"/query/create.do?dataSourceName="+
		  		latestEncyclopediaName+"','" + popUpWindowName + "',700,540,'status=yes, scrollbars=yes, resizable=yes' );";
		  	boolean skipThisOne = false;
		  	if (index.intValue()+1 < listOfDataSrc.size()) { // not the last one
		  		com.actuate.schemas.File nextDocument = 
		  			(com.actuate.schemas.File)listOfDataSrc.elementAt(index.intValue()+1);
		  		String nextFilename = nextDocument.getName();
		  		// skip if the next file name is the same
		  		skipThisOne = nextFilename.equalsIgnoreCase(filename);
		  	}
		  	request.setAttribute("skipThisOne",new Boolean(skipThisOne));
		%>

		<logic:notEqual name="skipThisOne" value="true">
			<%
				if (printedCount > 0) {
			%>
				<TR><TD colspan="5"><IMG src="<html:rewrite page="/images/horzline.gif"/>" width="100%" height="1" border="0"></TD></TR>
			<%
				}
				printedCount++;
			%>
			<TR>
				<TD class="fileName">
					<!-- only display the name if it's different from the previous line -->
						<img src="<html:rewrite page="<%=smallIconURL%>"/>" border="0"
							align="down"
							alt="<bean:message key="query.list.label.queries"/>" title="<bean:message key="query.list.label.queries"/>">
						<html:link href="javascript: ;" styleClass="lnkFilename"
							onclick="<%= createHref %>">
							<%= StaticFuncs.stripFileExtension(document.getName()) %>
						</html:link>
				</TD>
				<TD class="versionName" colspan="3" valign="bottom">
					<bean:write name="document" property="description"/>
				</TD>
				<TD class="detail">
				  	&nbsp;
				</TD>
			</TR>
		</logic:notEqual>
	</logic:iterate>

	<SCRIPT>
		informationObjectCount = <%= printedCount %>;
	</SCRIPT>

	<TR><TD colspan=5>&nbsp;</TD></TR>

</logic:greaterThan>

<!---------------------------------------------------------------------------->
<!--  Queries --> 
<!---------------------------------------------------------------------------->

<logic:greaterThan name="queryCount" value="0">

	<TR>
		<TD width="100%" colspan="5" id="colorBG"
				onmouseover="window.status=queryCount + ' <bean:message key="query.list.label.queries"/>'">
			<font id="fntFileBar">&nbsp;&nbsp;<bean:message key="query.list.label.queries"/></font>
		</TD>
	</TR>

	<% 
		pageContext.setAttribute("previousName", "", PageContext.PAGE_SCOPE);
		printedCount = 0;
	%>

	<!-- Iterate through the list of information object ---------------------->

	<logic:iterate id="document" type="com.actuate.schemas.File"
		indexId="index" collection="<%= listOfQuery %>">		
		<%
			String filename = document.getName();
			String latestEncyclopediaName = StaticFuncs.encode(folderPath + document.getName());
		  	String smallIconURL = ftm.getFileTypeSmallIconURL(acLocale,userinfobean.getServerurl(),
				userinfobean.getVolume(), document.getFileType(), userinfobean.getAuthid());
		  	String fileDetailPage = "/getfiledetails.do?name="+ latestEncyclopediaName;

		  	String runHref="openPopupWindow('"+request.getContextPath()+"/query/execute.do?dataSourceName="+
		  		latestEncyclopediaName+"','" + popUpWindowName + "',700,540,'status=yes, scrollbars=yes, resizable=yes' );";
			String scheduleHref="openPopupWindow('"+request.getContextPath()+"/query/submit.do?dataSourceName="+
				latestEncyclopediaName+"','" + popUpWindowName + "',700,540,'status=yes, scrollbars=yes, resizable=yes' );";
			String editHref="openPopupWindow('"+request.getContextPath()+"/query/create.do?dataSourceName="+
				latestEncyclopediaName+"','" + popUpWindowName + "',700,540,'status=yes, scrollbars=yes, resizable=yes' );";

		  	boolean skipThisOne = false;
		  	if (index.intValue()+1 < listOfQuery.size()) { // not the last one
		  		com.actuate.schemas.File nextDocument = 
		  			(com.actuate.schemas.File)listOfQuery.elementAt(index.intValue()+1);
		  		String nextFilename = nextDocument.getName();
		  		// skip if the next file name is the same
		  		skipThisOne = nextFilename.equalsIgnoreCase(filename);
		  	}
		  	request.setAttribute("skipThisOne",new Boolean(skipThisOne));

		%>

		<logic:notEqual name="skipThisOne" value="true">
			<%
				if (printedCount > 0) {
			%>
				<TR><TD colspan="5"><IMG src="<html:rewrite page="/images/horzline.gif"/>" width="100%" height="1" border="0"></TD></TR>
			<%
				}
				printedCount++;
			%>
			<TR>
				<TD class="fileName">
					<!-- only display the name if it's different from the previous line -->
						<img src="<html:rewrite page="<%=smallIconURL%>"/>" border="0"
							align="down"
							alt="<bean:message key="query.list.label.queries"/>" title="<bean:message key="query.list.label.queries"/>">
						<html:link href="javascript: ;" styleClass="lnkFilename"
							onclick="<%= runHref %>">
							<%= StaticFuncs.stripFileExtension(document.getName()) %>
						</html:link>
				</TD>
				<TD class="versionName" colspan="3" valign="bottom">
					<bean:write name="document" property="description"/>					
				</TD>
				<TD class="detail">
					&nbsp;
				</TD>
			</TR>
		</logic:notEqual>
		<% pageContext.setAttribute("previousName", filename, PageContext.PAGE_SCOPE); %>
	</logic:iterate>

	<SCRIPT>
		queryCount = <%= printedCount %>;
	</SCRIPT>

	<TR><TD colspan=5>&nbsp;</TD></TR>
	<TR><TD colspan=5>&nbsp;</TD></TR>

</logic:greaterThan>

<!---------------------------------------------------------------------------->
<!-- Reports You Can Run --> 
<!---------------------------------------------------------------------------->

<logic:greaterThan name="executableCount" value="0">

	<TR>
		<TD colspan="1" id="colorBG"
				onmouseover="window.status='<%= executableCount %> <bean:message key="MSGT_EXES"/>'">
			<font id="fntFileBar">&nbsp;&nbsp;Run Reports</font>
		</TD>
		<TD colspan="1" id="colorBG">
			<font id="fntFileBar">&nbsp;&nbsp;Version</font>
		</TD>
		<TD colspan="1" id="colorBG">
			<font id="fntFileBar">&nbsp;&nbsp;Date</font>
		</TD>
		<TD width="100%" colspan="2" id="colorBG">
			<font id="fntFileBar">&nbsp;&nbsp;</font>
		</TD>
	</TR>

	<% pageContext.setAttribute("previousName", "", PageContext.PAGE_SCOPE); %>

	<!-- Iterate through the list of executables --------------------------->

	<logic:iterate id="document" type="com.actuate.schemas.File"
		indexId="index" collection="<%= listOfExecutables %>">
		<%
			String filename = document.getName().toLowerCase();
			String encyclopediaName = StaticFuncs.encode(folderPath+document.getName()+";"+String.valueOf(document.getVersion()));
			String latestEncyclopediaName = StaticFuncs.encode(folderPath + document.getName());
		  	String smallIconURL = ftm.getFileTypeSmallIconURL(acLocale,userinfobean.getServerurl(),
				userinfobean.getVolume(), document.getFileType(), userinfobean.getAuthid());
		  	String fileDetailPage = "/getfiledetails.do?name="+ encyclopediaName;

		  	String syncDocumentPage = "/acweb/newrequest/do_executereport.jsp?__requesttype=immediate&__executableName="+encyclopediaName;
		  	String asyncDocumentPage = "/submitjob.do?__requesttype=scheduled&__executableName="+encyclopediaName;
		  	String syncLatestDocumentPage = "/acweb/newrequest/do_executereport.jsp?__requesttype=immediate&__executableName="+latestEncyclopediaName;
		  	String asyncLatestDocumentPage = "/submitjob.do?__requesttype=scheduled&__executableName="+latestEncyclopediaName;
			String hrefString1 = "javascript: fillHref('" + syncDocumentPage + "', '" + encyclopediaName + "', this);";
			String hrefString2 = "javascript: fillHref('" + syncLatestDocumentPage + "', '" + latestEncyclopediaName + "', this);";
			
			
			String nameWithoutExt = StaticFuncs.stripFileExtension(document.getName());
			
			int jReport = 0;
			String foundFlag = "false";
			String reportName = "";
			String reportLabel = StaticFuncs.stripFileExtension(document.getName());
			while (reports[jReport][0] != null && foundFlag == "false") {
				reportName = reports[jReport][0];
				if (reportName.compareTo(nameWithoutExt) == 0) {
					reportLabel = reports[jReport][1];
					foundFlag = "true";
				}
			jReport++;
			}
		%>

		<logic:greaterThan name="index" value="0">
			<logic:notEqual name="previousName" value="<%= filename %>">
				<TR><TD colspan="5"><IMG src="<html:rewrite page="/images/horzline.gif"/>" width="100%" height="1" border="0"></TD></TR>
			</logic:notEqual>
		</logic:greaterThan>
		<TR>
			<TD class="fileName">
				<!-- only display the name if it's different from the previous line -->
				<logic:notEqual name="previousName" value="<%= filename %>">
					<html:link page="<%= syncLatestDocumentPage  %>" styleClass="lnkFilename" onmouseover="<%= hrefString2  %>">
						<%= reportLabel %>
					</html:link>
				</logic:notEqual>
			</TD>
			<TD class="versionName" nowrap>
				<html:link page="<%=syncLatestDocumentPage%>" styleClass="lnkFilename" onmouseover="<%= hrefString2  %>" >
				  <logic:equal name="document" property="versionName" value="<%= emptyString %>">
					<bean:message key="LBL_VERSION"/>
					<bean:write name="document" property="version"/>
				  </logic:equal>
				  <logic:notEqual name="document" property="versionName" value="<%= emptyString %>">
					<bean:write name="document" property="versionName"/>
				  </logic:notEqual>
				</html:link>
			</TD>
			<TD class="timeStamp" nowrap>
				<font id="fntFileTime">
					<%= simpleDateFormat.format(adjustTimezone(document.getTimeStamp(),timeZone).getTime()) %>
				</font>
			</TD>
			<TD class="fileSize" nowrap
				onmouseover="window.status='<bean:write name="document" property="size"/> bytes'"
				onmouseout="window.status=''">
			</TD>
			<TD class="detail">
			  &nbsp;
			</TD>
		</TR>
		<% pageContext.setAttribute("previousName", filename, PageContext.PAGE_SCOPE); %>
	</logic:iterate>

	<TR><TD colspan=5>&nbsp;</TD></TR>
</logic:greaterThan>

<!---------------------------------------------------------------------------->
<!-- Documents You Can View --> 
<!---------------------------------------------------------------------------->

<logic:greaterThan name="documentCount" value="0">

	<TR>
		<TD colspan="1" id="colorBG" 
			onmouseover="window.status='<%= documentCount %> <bean:message key="MSGT_DOCS"/>'">
			<font id="fntFileBar">&nbsp;&nbsp;View Reports</font>
		</TD>
		<TD colspan="1" id="colorBG">
			<font id="fntFileBar">&nbsp;&nbsp;Version</font>
		</TD>
		<TD colspan="1" id="colorBG">
			<font id="fntFileBar">&nbsp;&nbsp;Date</font>
		</TD>
		<TD width="100%" colspan="2" id="colorBG">
			<font id="fntFileBar">&nbsp;&nbsp;</font>
		</TD>
	</TR>

	<!-- Iterate through the list of documents --------------------------->

		<% 
		 com.actuate.schemas.File [] sortedDocuments = 
		  (com.actuate.schemas.File [])listOfDocuments.toArray(new com.actuate.schemas.File[listOfDocuments.size()]); 
		 java.util.Arrays.sort(sortedDocuments, 
		  new java.util.Comparator() { 
		   public int compare(Object o1, Object o2) { 
		    com.actuate.schemas.File file1 = (com.actuate.schemas.File)o1; 
		    com.actuate.schemas.File file2 = (com.actuate.schemas.File)o2; 
		    if (file2.getTimeStamp().after( // change after or before 
		     file1.getTimeStamp())) 
		     return 1;  
		    else 
		     return -1; 
		   } 
		  }); 
		 %> 
	 <logic:iterate id="document" type="com.actuate.schemas.File" 
	  indexId="index" collection="<%= sortedDocuments %>"> 

		<%
			String filename = document.getName().toLowerCase();
			String encyclopediaName = folderPath+ document.getName() +";"+String.valueOf(document.getVersion());
			String latestEncyclopediaName = folderPath + document.getName();
		  	String smallIconURL = ftm.getFileTypeSmallIconURL(acLocale,userinfobean.getServerurl(),
				userinfobean.getVolume(), document.getFileType(), userinfobean.getAuthid());
		  	String fileDetailPage = "/getfiledetails.do?name="+ StaticFuncs.encode(encyclopediaName);

			// default clicking this is downloading
		  	String clickPage = "javascript:struts_viewDocument('" +	StaticFuncs.jsEncode(request.getContextPath()) 
		  				+ "','" + StaticFuncs.jsEncode(encyclopediaName) + "','" + StaticFuncs.jsEncode(userinfobean.getServerurl()) + "','" 
						+ StaticFuncs.jsEncode(userinfobean.getVolume()) + "','" +  openNewWindow + "');";
		  	
		  	String clickLatestPage = "javascript:struts_viewDocument('" + StaticFuncs.jsEncode(request.getContextPath()) + "','" 
		  				+ StaticFuncs.jsEncode(latestEncyclopediaName)  + "','" + StaticFuncs.jsEncode(userinfobean.getServerurl()) + "','" 
						+ StaticFuncs.jsEncode(userinfobean.getVolume()) + "','" +  openNewWindow  +  "');";
		  			  		  	
			
			
			boolean doiOrRoi = false;
			
			if ("ROI".equalsIgnoreCase(document.getFileType()) || "DOI".equalsIgnoreCase(document.getFileType()) )
			{
				doiOrRoi = true;
			}
						
			// DOV = running
		  	if ("DOV".equalsIgnoreCase(document.getFileType())) {
		  		clickPage = "/query/execute.do?dataSourceName="+encyclopediaName;
		  		clickLatestPage = "/query/execute.do?dataSourceName="+latestEncyclopediaName;
		  	}
			
			String sDisplayedSize = "";
			if ( ! doiOrRoi )
			{
				sDisplayedSize = StaticFuncs.getFileSize(document.getSize().longValue(),	acLocale);
			}
			String newFileName = StaticFuncs.stripFileExtension(document.getName());
			String fractureString = "";
			int breakIndex = newFileName.indexOf(".1.");
			if (breakIndex > -1) {
				fractureString = newFileName.substring(0, breakIndex);
				newFileName = fractureString;
			}
			
			
		%>

		<logic:greaterThan name="index" value="0">
			<logic:notEqual name="previousName" value="<%= filename %>">
				<TR><TD colspan="5"><IMG src="<html:rewrite page="/images/horzline.gif"/>" width="100%" height="1" border="0"></TD></TR>
			</logic:notEqual>
		</logic:greaterThan>
		<TR>
			<TD class="fileName">
				
				<!-- only display the name if it's different from the previous line -->
				<TABLE width="100%" border="0" cellspacing="0" cellpadding="0">
					<TR>
						<TD nowrap>
							<logic:notEqual name="previousName" value="<%= filename %>">
								<html:link href="<%=clickLatestPage%>" styleClass="lnkFilename">
									<%=newFileName %>
								</html:link>
							</logic:notEqual>
						</TD>
						<TD nowrap>
							<logic:equal name="document" property="fileType" value="DOI">
								<DIV align=right>
									<%
										String clickHrefPDF = "javascript:"+
											"openViewer('"+StaticFuncs.jsEncode(encyclopediaName)+
											"'," + AcBrowserSettings.openNewBrowserForViewing() + ",'PDF');";
										String clickHrefXLS = "javascript:openViewer('"+StaticFuncs.jsEncode(encyclopediaName)+
											"'," + AcBrowserSettings.openNewBrowserForViewing() + ",'ExcelDataDump');";
										String clickHrefEANALYSIS = "javascript:openViewer('"+StaticFuncs.jsEncode(encyclopediaName)+
											"'," + AcBrowserSettings.openNewBrowserForViewing() + ",'analysis');";
									 %>
									<html:link href="<%=clickHrefPDF%>" styleClass="lnkFilename">
										<IMG src="<html:rewrite page="/images/pdficon.gif"/>" border="0"
											alt="<bean:message key="query.list.tooltip.viewpdf"/>" title="<bean:message key="query.list.tooltip.viewpdf"/>">
									</html:link>
									<html:link href="<%=clickHrefXLS%>" styleClass="lnkFilename">
										<IMG src="<html:rewrite page="/images/xlsicon.gif"/>" border="0"
											alt="<bean:message key="query.list.tooltip.excel"/>" title="<bean:message key="query.list.tooltip.excel"/>" >
									</html:link>
									
									<logic:equal name="userinfobean" property="eanalysisOptionEnabled" value="true">
								
									<html:link href="<%=clickHrefEANALYSIS%>" styleClass="lnkFilename">
										<IMG src="<html:rewrite page="/images/eAnalysisIcon.gif"/>" border="0"
											alt="<bean:message key="query.list.tooltip.eanalysis"/>"  title="<bean:message key="query.list.tooltip.eanalysis"/>" >
									</html:link>
								
									</logic:equal>
								
								</DIV>
							</logic:equal>
						</TD>
					</TR>
				</TABLE>
			</TD>
			<TD class="versionName" nowrap>
				<html:link href="<%= clickPage %>" styleClass="lnkFilename">
				  <logic:equal name="document" property="versionName" value="<%= emptyString %>">
					<bean:message key="LBL_VERSION"/>
					<bean:write name="document" property="version"/>
				  </logic:equal>
				  <logic:notEqual name="document" property="versionName" value="<%= emptyString %>">
					<bean:write name="document" property="versionName"/>
				  </logic:notEqual>
				</html:link>
			</TD>
			<TD class="timeStamp" nowrap>
				<font id="fntFileTime">
					<%= simpleDateFormat.format(adjustTimezone(document.getTimeStamp(),timeZone).getTime()) %>
				</font>
			</TD>
			<TD class="fileSize" nowrap 
				onmouseover="window.status='<%=sDisplayedSize%>'" onmouseout="window.status=''">
				<%=sDisplayedSize%>
			</TD>
			<TD class="detail">
				&nbsp;
			</TD>
		</TR>
		<% pageContext.setAttribute("previousName", filename, PageContext.PAGE_SCOPE); %>
	</logic:iterate>

	<TR><TD colspan=5>&nbsp;</TD></TR>

</logic:greaterThan>
	

	
</TABLE>
<form name="runReportForm" action="" method="post" >
<INPUT TYPE="hidden" NAME="ParmPassword">
<INPUT TYPE="hidden" NAME="ParmUserName">
<INPUT TYPE="hidden" NAME="mroSite">
<INPUT TYPE="hidden" NAME="mroOrg">
<input type="hidden" name="__wait" value="wait" checked>
<input type="hidden" checked name="__scheduleType" value="immediate">
<input type="hidden" checked name="__overwrite" value="new">
<input type="hidden" name="schema">
<input type="hidden" name="locale">
<input type="hidden" name="connectString">
<input type="hidden" name="postback" value="true">

<input type="hidden" name="jobType" value="sync">
<input type="hidden" name="selectedTab" value="0">
<input type="hidden" name="invokeSubmit" value="true">
<input type="hidden" name="inputfile" value="">
</form>

<SCRIPT>
<%-- HELP LINK JAVASCRIPT ------------------------------------------------ --%>
	if (window.attachHelp)
		attachHelpPage("<%= request.getContextPath() %>", "Document_list", "<%= pageContext.getAttribute("com.actuate.help.context", pageContext.APPLICATION_SCOPE) %>");
<%-- --------------------------------------------------------------------- --%>

<%-- SCR 55457 ---------------------------------------------- --%>
<%
	if (startupMsg != null && startupMsg.length() > 0)
	{
%>
		alert("<%= startupMsg %>");
<%
	}
	String myNextFolder = (String) request.getParameter("folder");
%>
		if (document.referrer == "" || document.referrer == null) {
			if (<%=((myNextFolder != null) && (myNextFolder.indexOf("rpt") > -1))%>) {
			//
			} else {
				var myFolderPath = Get_Cookie("folder");
   				gotoFolder('', myFolderPath);
			}
		}
 
function Get_Cookie(name) 
{
	var start = document.cookie.indexOf(name+"=");
	var len = start+name.length+1;
	
	if ((!start) && (name != document.cookie.substring(0,name.length))) return null;
	if (start == -1) return null;
	
	var end = document.cookie.indexOf("||",len);
	
	if (end == -1) end = document.cookie.length;
	
	return unescape(document.cookie.substring(len,end));
}
var userName = Get_Cookie("userName").replace(/\+/gi, " ");
var password = Get_Cookie("password");
var mroSite = Get_Cookie("mroSite").replace(/\+/gi, " ");
var mroOrg = Get_Cookie("mroOrg").replace(/\+/gi, " ");
var locale = Get_Cookie("locale").replace(/\+/gi, " ");
var schema = Get_Cookie("schema").replace(/\+/gi, " ");
var connectString = Get_Cookie("connectString").replace(/\+/gi, " ");

document.runReportForm.ParmPassword.value = unescape(password);
document.runReportForm.ParmUserName.value = unescape(userName);
document.runReportForm.mroSite.value = unescape(mroSite);
document.runReportForm.mroOrg.value = unescape(mroOrg);
document.runReportForm.schema.value = unescape(schema);
document.runReportForm.locale.value = unescape(locale);
document.runReportForm.connectString.value = unescape(connectString);
 
function runReport(actionString) {
	var actionString2 = "&ParmPassword=" + unescape(password) + "&ParmUserName=" + unescape(userName) + "&mroSite=" + unescape(mroSite) + "&mroOrg=" + unescape(mroOrg);
	actionString2 = actionString2 + "&schema=" + unescape(schema) + "&locale=" + unescape(locale) + "&connectString=" + unescape(connectString);
	actionString2 = actionString2 + "&__scheduleType=immediate&__overwrite=new&__wait=wait";
	document.runReportForm.action = actionString + actionString2;
	<%  session.setAttribute("repType", "request");     %>
	document.runReportForm.submit();
}

function fillHref(hrefString, reportName, thisObj) {
	thisObj.href = "javascript: runReport('" + hrefString + "');";
	document.all("inputfile").value = unescape(reportName);
}
</SCRIPT>
