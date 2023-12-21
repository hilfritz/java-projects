<%-- 
	This TABLE represents the upper banner that holds
	the logo and displays global properties. In addition,
	it has shortcuts to logout, context sensitive help 
	and editing user options.

	@author 	Actuate Corporation
				Copyright (C) 2003 Actuate Corporation. All rights reserved.
	@version	1.0
--%>
<%@ page contentType="text/html; charset=utf-8" %>



<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>


<%-- --------------------------------------------------------------------------
	BEANS
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 
	scope="session"/>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
<!-- Actuate Include "banner.achtml" -->
<tr>
<td rowspan="2" width="65" height="58" bgcolor="#EDEDED"><img src="/actuate/default/images/hpnav_appicon.gif" width="65" height="58"></td>
<td height="31" class="tdback" class="navrow" align="left" valign="bottom"><font face="Verdana, Arial, Helvetica, sans-serif" size="2"><b><font color="#000000">Business Analysis and Reporting</font></b></font></td>
<td height="31">&nbsp;</td>
<td rowspan="2" width="136" height="58" bgcolor="#EDEDED"><img src="/actuate/default/images/hpnav_pwrdbyactuate.gif" width="136" height="58"></td>	
</tr>
<tr> 
<td colspan="2" height="27" background="/actuate/default/images/hpnav_horizlines.gif" bgcolor="#EDEDED">&nbsp;</td>
</tr>
</table>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
<tr>
<td width="154" valign="top" height="2" bgcolor="#EDEDED" nowrap colspan="3"><img src="/actuate/default/images/img_space.gif" border="0" height="1" width="154"></td>
<td valign="top" bgcolor="#EDEDED" nowrap><img src="/actuate/default/images/img_space.gif" border="0" height="2" width="645"></td>
</tr>
<!-- Banner End --> 
<!-- PageHeader Begin -->
<!-- We test the variable "folderListHeader" in pageheaderx.achtml to tell us if we are displaying the folderlist template -->
<script language"javascript">
function preload( imageObject, imageSource )
{
	if ( document.images ) 
	{
		eval( imageObject + ' = new Image()' )		
		eval( imageObject + '.src = "' + imageSource + '"' )	
	}
}
if ( document.images ) 
{
	preload( 'myreportsn', '/actuate/default/images/tab_history_n.gif' );
	preload( 'myreportsm', '/actuate/default/images/tab_history_m.gif' );
	preload( 'kpin', '/actuate/default/images/tab_kpis_n.gif' );
	preload( 'kpim', '/actuate/default/images/tab_kpis_m.gif' );
	preload( 'gohomen', '/actuate/default/images/cmd_home_n.gif' );
	preload( 'gohomem', '/actuate/default/images/cmd_home_m.gif' );
	preload( 'otherfoldersn', '/actuate/default/images/tab_reports_n.gif' );
	preload( 'otherfoldersm', '/actuate/default/images/tab_reports_m.gif' );
	preload( 'requestsn', '/actuate/default/images/tab_status_n.gif' );
	preload( 'requestsm', '/actuate/default/images/tab_status_m.gif' );
	preload( 'queryn', '/actuate/default/images/tab_query_n.gif' );
	preload( 'querym', '/actuate/default/images/tab_query_m.gif' );
	preload( 'administrationn', '/actuate/default/images/tab_administration_n.gif' );
	preload( 'administrationm', '/actuate/default/images/tab_administration_m.gif' );
	preload( 'myprofilen', '/actuate/default/images/tab_myprofile_n.gif' );
	preload( 'myprofilem', '/actuate/default/images/tab_myprofile_m.gif' );
	preload( 'helpn', '/actuate/default/images/cmd_help_n.gif' );
	preload( 'helpm', '/actuate/default/images/cmd_help_m.gif' );
	preload( 'agentadminn', '/actuate/default/images/cmd_reportcastadmin_n.gif' );
	preload( 'agentadminm', '/actuate/default/images/cmd_reportcastadmin_m.gif' );
	preload( 'arrow1n', '/actuate/default/images/img_arrow_n.gif' );
	preload( 'arrow1m', '/actuate/default/images/img_arrow_m.gif' );
	preload( 'arrow2n', '/actuate/default/images/img_arrow_n.gif' );
	preload( 'arrow2m', '/actuate/default/images/img_arrow_m.gif' );
	preload( 'arrow3n', '/actuate/default/images/img_arrow_n.gif' );
	preload( 'arrow3m', '/actuate/default/images/img_arrow_m.gif' );
	preload( 'arrow4n', '/actuate/default/images/img_arrow_n.gif' );
	preload( 'arrow4m', '/actuate/default/images/img_arrow_m.gif' );
	preload( 'arrow5n', '/actuate/default/images/img_arrow_n.gif' );
	preload( 'arrow5m', '/actuate/default/images/img_arrow_m.gif' );
	preload( 'personalizen', '/actuate/default/images/cmd_personalize_n.gif' );
	preload( 'personalizem', '/actuate/default/images/cmd_personalize_a.gif' );
	preload( 'applyn', '/actuate/default/images/cmd_apply_n.gif' );
	preload( 'applym', '/actuate/default/images/cmd_apply_m.gif' );
	preload( 'savepdfn', '/actuate/default/images/btntxt_saveaspdf.gif' );
	preload( 'savepdfm', '/actuate/default/images/btntxt_saveaspdf_on.gif' );
	preload( 'viewpdfn', '/actuate/default/images/btntxt_generateprintfile.gif' );
	preload( 'viewpdfm', '/actuate/default/images/btntxt_generateprintfile_on.gif' );
	preload( 'dwnlacrn', '/actuate/default/images/btntxt_download.gif' );
	preload( 'dwnlacrm', '/actuate/default/images/btntxt_download_on.gif' );
	preload( 'deletechanneln', '/actuate/default/images/cmd_deletechannel_n.gif' );
	preload( 'deletechannelm', '/actuate/default/images/cmd_deletechannel_m.gif' );
	preload( 'cancelrequestn', '/actuate/default/images/cmd_cancelrequest_n.gif' );
	preload( 'cancelrequestm', '/actuate/default/images/cmd_cancelrequest_m.gif' );
	preload( 'requeststatusn', '/actuate/default/images/cmd_requeststatus_n.gif' );
	preload( 'requeststatusm', '/actuate/default/images/cmd_requeststatus_m.gif' );
	preload( 'viewreportn', '/actuate/default/images/cmd_open_n.gif' );
	preload( 'viewreportm', '/actuate/default/images/cmd_open_m.gif' );
	preload( 'deletenoticen', '/actuate/default/images/cmd_deletenotice_n.gif' );
	preload( 'deletenoticem', '/actuate/default/images/cmd_deletenotice_m.gif' );
	preload( 'newchanneln', '/actuate/default/images/cmd_newchannel_n.gif' );
	preload( 'newchannelm', '/actuate/default/images/cmd_newchannel_m.gif' );
	preload( 'deleten', '/actuate/default/images/cmd_delete_n.gif' );
	preload( 'deletem', '/actuate/default/images/cmd_delete_m.gif' );
	preload( 'submitrequestn', '/actuate/default/images/cmd_submitrequest_n.gif' );
	preload( 'submitrequestm', '/actuate/default/images/cmd_submitrequest_m.gif' );
	preload( 'submitrequest2n', '/actuate/default/images/cmd_submitrequest_n.gif' );
	preload( 'submitrequest2m', '/actuate/default/images/cmd_submitrequest_m.gif' );
	preload( 'newrequestn', '/actuate/default/images/cmd_newrequest_n.gif' );
	preload( 'newrequestm', '/actuate/default/images/cmd_newrequest_m.gif' );
	preload( 'changepasswordn', '/actuate/default/images/cmd_changepassword_n.gif' );
	preload( 'changepasswordm', '/actuate/default/images/cmd_changepassword_m.gif' );
	preload( 'changepreferencen', '/actuate/default/images/cmd_changepreference_n.gif' );
	preload( 'changepreferencem', '/actuate/default/images/cmd_changepreference_m.gif' );
	preload( 'mydocumentsn', '/actuate/default/images/cmd_mydocuments_n.gif' );
	preload( 'mydocumentsm', '/actuate/default/images/cmd_mydocuments_m.gif' );
	preload( 'loginn', '/actuate/default/images/cmd_logon_n.gif' );
	preload( 'loginm', '/actuate/default/images/cmd_logon_m.gif' );
	preload( 'login2n', '/actuate/default/images/cmd_logon2_n.gif' );
	preload( 'login2m', '/actuate/default/images/cmd_logon2_m.gif' );
	preload( 'logoutn', '/actuate/default/images/cmd_logout_n.gif' );
	preload( 'logoutm', '/actuate/default/images/cmd_logout_m.gif' );
}
function act(imgName) {
  if (document.images) 
    document[imgName].src = eval(imgName + "m.src");
}
function inact(imgName) {
  if (document.images)
    document[imgName].src = eval(imgName + "n.src");
}
</script>

<SCRIPT language="JavaScript">

function getTodayDate() {
Style = 3; //pick a style from below

/*------------------------------
Style 1: March 17, 2000
Style 2: Mar 17, 2000
Style 3: Saturday March 17, 2000
Style 4: Sat Mar 17, 2000
Style 5: Sat March 17, 2000
Style 6: 17 March 2000
Style 7: 17 Mar 2000
Style 8: 17 Mar 00
Style 9: 3/17/00
Style 10: 3-17-00
Style 11: Saturday March 17
--------------------------------*/

months = new Array();
months[1] = "January";  months[7] = "July";
months[2] = "February"; months[8] = "August";
months[3] = "March";    months[9] = "September";
months[4] = "April";    months[10] = "October";
months[5] = "May";      months[11] = "November";
months[6] = "June";     months[12] = "December";

months2 = new Array();
months2[1] = "Jan"; months2[7] = "Jul";
months2[2] = "Feb"; months2[8] = "Aug";
months2[3] = "Mar"; months2[9] = "Sep";
months2[4] = "Apr"; months2[10] = "Oct";
months2[5] = "May"; months2[11] = "Nov";
months2[6] = "Jun"; months2[12] = "Dec";

days = new Array();
days[1] = "Sunday";    days[5] = "Thursday";
days[2] = "Monday";    days[6] = "Friday";
days[3] = "Tuesday";   days[7] = "Saturday";
days[4] = "Wednesday";

days2 = new Array();
days2[1] = "Sun"; days2[5] = "Thu";
days2[2] = "Mon"; days2[6] = "Fri";
days2[3] = "Tue"; days2[7] = "Sat";
days2[4] = "Wed";

todaysdate = new Date();
date  = todaysdate.getDate();
day  = todaysdate.getDay() + 1;
month = todaysdate.getMonth() + 1;
yy = todaysdate.getYear();
year = (yy < 1000) ? yy + 1900 : yy;
year2 = 2000 - year; year2 = (year2 < 10) ? "0" + year2 : year2;

dateline = new Array();
dateline[1] = months[month] + " " + date + ", " + year;
dateline[2] = months2[month] + " " + date + ", " + year;
dateline[3] = days[day] + " " + months[month] + " " + date + ", " + year;
dateline[4] = days2[day] + " " + months2[month] + " " + date + ", " + year;
dateline[5] = days2[day] + " " + months[month] + " " + date + ", " + year;
dateline[6] = date + " " + months[month] + " " + year;
dateline[7] = date + " " + months2[month] + " " + year;
dateline[8] = date + " " + months2[month] + " " + year2;
dateline[9] = month + "/" + date + "/" + year2;
dateline[10] = month + "-" + date + "-" + year2;
dateline[11] = days[day] + " " + months[month] + " " + date;

return(dateline[Style]);

}
</SCRIPT>
<TR>
	<TD WIDTH="150" HEIGHT="40" ALIGN="center" VALIGN="top" BGCOLOR="#EDEDED">
		<BR><FONT FACE="Verdana,Arial,Helvetica" SIZE="1"></FONT><BR>
	</TD>
	<!-- We adjust the colspan setting if we are in the folderlist template -->
	<!-- The variable folderListHeader should only be set to TRUE in folderlist.achtml -->
	<TD WIDTH="100%" HEIGHT="10" COLSPAN="3" VALIGN="bottom" BGCOLOR="#EDEDED">
		<TABLE HEIGHT="10" BORDER="0" CELLSPACING="3" CELLPADDING="0">
		<TR>
			<TD WIDTH="100%"  HEIGHT="20" NOWRAP><FONT FACE="Arial,Verdana,Helvetica" SIZE="4" COLOR="#84A3C1"><B></B></FONT></TD>
			<TD HEIGHT="20" ALIGN="right" NOWRAP><FONT FACE="Arial,Verdana,Helvetica" SIZE="2" COLOR="#84A3C1"><B><script>document.write(getTodayDate());</script></B></FONT></TD>
		</TR>
		</TABLE>
		<TABLE WIDTH="100%" BORDER="0" CELLSPACING="0" CELLPADDING="0">
		<TR>
			<TD>
			<div id="divTabs" name="divTabs" style="visibility:hidden">&nbsp;</div>
			</TD>
			<TD ALIGN="right"></TD>
		</TR>
		</TABLE>
	</td>
</table>
<script language="javascript">
	var divStr = "";
	var loc = window.location.toString();
	if (loc.toLowerCase().indexOf("kpi") > -1) {
		divStr = "<A name='reports' HREF='javascript:switchFolders(" + '"reports"' + ");' onMouseOver='act(" + '"otherfolders"' + ")' onMouseOut='inact(" + '"otherfolders"' + ")'><IMG NAME='otherfolders' SRC='/actuate/default/images/tab_reports_n.gif' BORDER=0 ALT='Reports'></A>";
		divStr = divStr + "<A name='kpis'><IMG NAME='kpi' SRC='/actuate/default/images/tab_kpis_m.gif' BORDER=0 ALT='KPIs'></A>";
		//divStr = divStr + "<IMG NAME='query' SRC='/actuate/default/images/tab_query_n.gif' BORDER=0 ALT='Query'>";
		divStr = divStr + "<A name='status' HREF='javascript:switchFolders(" + '"requests"' + ");' onMouseOver='act(" + '"requests"' + ")' onMouseOut='inact(" + '"requests"' + ")'><IMG NAME='requests' SRC='/actuate/default/images/tab_status_n.gif' BORDER=0 ALT='Status'>";
		divStr = divStr + "</A><IMG NAME='end' SRC='/actuate/default/images/tab_end.gif' BORDER=0 ALT=''>";
		document.all.divTabs.innerHTML = divStr;
		document.all.divTabs.style.visibility = "visible";
	} else if (loc.indexOf("selectjobs") > -1) {
		divStr = "<A name='reports' HREF='javascript:switchFolders(" + '"reports"' + ");' onMouseOver='act(" + '"otherfolders"' + ")' onMouseOut='inact(" + '"otherfolders"' + ")'><IMG NAME='otherfolders' SRC='/actuate/default/images/tab_reports_n.gif' BORDER=0 ALT='Reports'></A>";
		divStr = divStr + "<A href='javascript:switchFolders(" + '"kpi"' + ");' name='kpis' onMouseOver='act(" + '"kpi"' + ")' onMouseOut='inact(" + '"kpi"' + ")'><IMG NAME='kpi' SRC='/actuate/default/images/tab_kpis_n.gif' BORDER=0 ALT='KPIs'></A>";
		//divStr = divStr + "<IMG NAME='query' SRC='/actuate/default/images/tab_query_n.gif' BORDER=0 ALT='Query'>";
		divStr = divStr + "<A name='status'><IMG NAME='requests' SRC='/actuate/default/images/tab_status_m.gif' BORDER=0 ALT='Status'>";
		divStr = divStr + "</A><IMG NAME='end' SRC='/actuate/default/images/tab_end.gif' BORDER=0 ALT=''>";
		document.all.divTabs.innerHTML = divStr;
		document.all.divTabs.style.visibility = "visible";
	} 
	else {
		divStr = '<A name="reports"><IMG NAME="otherfolders" SRC="/actuate/default/images/tab_reports_m.gif" BORDER=0 ALT="Reports"></A>';
	  	divStr = divStr + "<A href='javascript:switchFolders(" + '"kpi"' + ");' name='kpis' onMouseOver='act(" + '"kpi"' + ")' onMouseOut='inact(" + '"kpi"' + ")'><IMG NAME='kpi' SRC='/actuate/default/images/tab_kpis_n.gif' BORDER=0 ALT='KPIs'></A>";
	  	//divStr = divStr + "<IMG NAME='query' SRC='/actuate/default/images/tab_query_n.gif' BORDER=0 ALT='Query'>";
	  	divStr = divStr + "<A name='status' HREF='javascript:switchFolders(" + '"requests"' + ");' onMouseOver='act(" + '"requests"' + ")' onMouseOut='inact(" + '"requests"' + ")'><IMG NAME='requests' SRC='/actuate/default/images/tab_status_n.gif' BORDER=0 ALT='Status'>";
		divStr = divStr + "</A><IMG NAME='end' SRC='/actuate/default/images/tab_end.gif' BORDER=0 ALT=''>";
		document.all.divTabs.innerHTML = divStr;
		document.all.divTabs.style.visibility = "visible";
	}
	
function switchFolders(folderName) {
	<%
	String folderPath2 = userinfobean.getCurrentfolder();
	int lenStrPath = 0;
	int splitMarkPath = 0;
	String folderPathTemp = "";
	lenStrPath = folderPath2.length();
	folderPathTemp = folderPath2.substring(1, lenStrPath);
	splitMarkPath = folderPathTemp.indexOf("/");
	splitMarkPath++;
	String folderPathTest = "";
	folderPathTest = folderPath2.substring(0, splitMarkPath);
	%>
	if (folderName == "reports") {
		window.location="../../../../acweb/getfolderitems.do?folder=<%=folderPathTest%>";
	} else if (folderName == "kpi") {
		window.location="../../../../acweb/getfolderitems.do?folder=<%=folderPathTest%>/kpi";
	} else if (folderName == "requests") {
		window.location="../../../../acweb/selectjobs.do?subpage=_pending";
	} else if (folderName == "home") {
		window.location="../../../../acweb/getfolderitems.do?folder=<%=folderPathTest%>";
	}
}
</script>
<table width="100%" border="0" cellspacing="0" cellpadding="0">
<!-- PageTitle Begin --> 
	<TR>
		<TD WIDTH="149" BGCOLOR="#EDEDED" VALIGN="TOP" NOWRAP><IMG SRC="/actuate/default/images/img_space.gif" HEIGHT="5" WIDTH="149"></TD>
		<TD HEIGHT="25" VALIGN="top" BGCOLOR="#999999"><IMG SRC="/actuate/default/images/img_space.gif" WIDTH="5" HEIGHT="10" BORDER="0"></TD>
		<TD HEIGHT="25" WIDTH="435" BGCOLOR="#999999" NOWRAP><FONT FACE="Arial,Verdana,Helvetica" SIZE="2" COLOR="white">
			<A name="home" href="javascript:switchFolders('home');" onMouseOver="act('gohome')" onMouseOut="inact('gohome')"><IMG NAME="gohome" SRC="/actuate/default/images/cmd_home_n.gif" BORDER=0 ALT="Home"></A></FONT>
		</TD>
		<TD HEIGHT="25" WIDTH="100%" ALIGN="right" VALIGN="center" BGCOLOR="#999999"></A><A HREF="/actuate/default/help/viewhelp.html" onMouseOver="act('help')" onMouseOut="inact('help')"><IMG NAME="help" SRC="/actuate/default/images/cmd_help_n.gif" BORDER=0 ALT="Help"></A></TD>
	</TR>
</table>