<%@page import="java.util.Collections,
                java.util.List, 
                java.util.Iterator,
				java.util.ArrayList,
				itransport.stm.constants.StaticConstant,
				itransport.stm.dao.entity.StatFunc,
				itransport.stm.dao.entity.StatAdminFunc,
				itransport.stm.dao.vo.StatUserVO,
				itransport.stm.constants.basecode.FunctionTypeCode,
				itransport.stm.utils.SessionUtil,
				org.apache.commons.lang.StringUtils" %>


<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
	 return;
%>
<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>STAT Content Page</title>
<LINK REL="StyleSheet" HREF="css/stat.css" TYPE="text/css"/>
<base target="main">
</HEAD>

<%@ include file="webaddress.jsp" %>

<script language="javascript">
/*
Auto center window script- Eric King (http://redrival.com/eak/index.shtml)
Permission granted to Dynamic Drive to feature script in archive
For full source, usage terms, and 100's more DHTML scripts, visit http://dynamicdrive.com
*/

var win = null;
function NewWindow(mypage,myname,w,h,scroll)
{
  LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
  TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
  settings = 'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',resizable'
  win = window.open(mypage,myname,settings)
}
</script>

<script language="javascript">
function popMsg(Msg){
    alert(Msg);
    top.document.location = "<%=STATweb%>Template.jsp";
}
</script>


<BODY bgcolor="#d0dafd" text="#0000CC" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF" onload="welcometext()">

<center><font color="#000000">Welcome, <b><%= sessionUtil.getUser().getUsername() %></b></font></center>
<br><br>
<ul class="collapsed_menu">
<hr>
<%
  if (!sessionUtil.checkIsSpecialUser()) 
  {
%>  
	<%
	  List reportList = sessionUtil.getFunctionType(FunctionTypeCode.REPORT.getKey());
	  if (reportList != null && reportList.size() > 0)
	  {
	%>
	<li><a href="<%=STATweb%>ReportListing.jsp"><b><font size="2" color="#0000CC" face="Arial">Report Listing</font></b></a></li>
	<% } %>

	<%
	  List uploadDownloadList = sessionUtil.getFunctionType(FunctionTypeCode.UPLOAD_DOWNLOAD.getKey());
	  if (uploadDownloadList != null && uploadDownloadList.size() > 0)
	  {
	%>
	<li><a href="<%=STATweb%>UploadDownload.jsp"><b><font size="2" color="#0000CC" face="Arial">Upload/Download</font></b></a></li>
	<% } %>

    <%
	  List reportConfigList = sessionUtil.getFunctionType(FunctionTypeCode.REPORT_CONFIG.getKey());
	  for (Iterator itr = reportConfigList.iterator(); itr.hasNext(); )
	  {
		 StatFunc statFunc = (StatFunc) itr.next();
		 if (StringUtils.isEmpty(statFunc.getFuncPath()))
			 continue;
	%>
	<li><a href="<%=STATweb%><%= statFunc.getFuncPath() %>"><b><font size="2" color="#0000CC" face="Arial">Report Configuration</font></b></a></li>
    <% } %>

	<%
	  List gisMapList = sessionUtil.getFunctionType(FunctionTypeCode.VIEW_GIS_MAP.getKey());
	  if (gisMapList != null && gisMapList.size() > 0)
	  {
	%>
	<li><a href="<%=STATweb%>ViewGISMap.jsp"><b><font size="2" color="#0000CC" face="Arial">View GIS Map</font></b></a></li>
	<% } %>

	<%
	  List routeEditingList = sessionUtil.getFunctionType(FunctionTypeCode.ROUTE_EDITING.getKey());
	  if (routeEditingList != null && routeEditingList.size() > 0)
	  {
	%>
	<li><a href="<%=STATweb%>RouteEditing.jsp"><b><font size="2" color="#0000CC" face="Arial">Route Editing</font></b></a></li>
	<% } %>
<% } %>

<% if (sessionUtil != null && sessionUtil.checkIsAdministrator()) { 
  
   if (sessionUtil.checkIsSpecialUser()) 
   {
%>
<li><a href="<%=STATweb%>ReportListing.jsp"><b><font size="2" color="#0000CC" face="Arial">Report Listing</font></b></a></li>
<li><a href="<%=STATweb%>UploadDownload.jsp"><b><font size="2" color="#0000CC" face="Arial">Upload/Download</font></b></a></li>
<li><a href="<%=STATweb%>ReportConfiguration.jsp"><b><font size="2" color="#0000CC" face="Arial">Report Configuration</font></b></a></li>
<li><a href="<%=STATweb%>ViewGISMap.jsp"><b><font size="2" color="#0000CC" face="Arial">View GIS Map</font></b></a></li>
<li><a href="<%=STATweb%>RouteEditing.jsp"><b><font size="2" color="#0000CC" face="Arial">Route Editing</font></b></a></li>
<%  
    } 
%>

<%
	List adminFuncList = sessionUtil.getAdminFunction();
	if (sessionUtil.checkIsSpecialUser() || adminFuncList != null && adminFuncList.size() > 0)
	{
%>
<li><a href="<%=STATweb%>AdminFunctions.jsp"><b><font size="2" color="#0000CC" face="Arial">Admin Function</font></b></a></li>
<%   } %>
<% } %>
<hr>

<%
    boolean hasDiscovererAccess = sessionUtil.checkIsDiscovererUser();
	if (sessionUtil.checkIsSpecialUser() || hasDiscovererAccess)
	{
%>
<br>
<font face="Arial" size="2"><b>
<a href="<%=DISCOVERweb%>" target="_blank" style="padding: 0px;margin:0px;"><font color="#0000CC"><b>Discoverer Plus</b></font></a>
<%   }  %>

<%@ include file="CommonFunctions.jsp" %>

</ul>


<script language="javascript">
	if ( moz  ){
		document.getElementById("treemenu").style.position="absolute";
		document.getElementById("treemenu").style.left="5px";
	}
</script>
<br><br>

</BODY>
</HTML>


