<!-- begin jsp\app\wotrack\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Work Order's Main Form.
This page is used to create a new work order, view an existing work order, and edit a work order.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.security.*, psdi.server.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*, java.util.*"%>


<%  String curURI = (String)session.getAttribute("currentURI");  %>
	

<%@ include file="../../common/system/header.jsp" %>


<%	
	if (curURI != null)
		session.setAttribute("currentURI", curURI);
	

	String osversion = "";
	String userID = "";
	String os = "";
	String database = "";
	String licenseKey = "";
	String dbURL = "";
	MXSession s = (MXSession)session.getValue("MXSession");
	String appName = "";
	if(s != null && s.isConnected())
	{
		UserInfo userInfo = s.getUserInfo();
		userID = userInfo.getUserName();
		MXServerRemote remote = s.getMXServerRemote();
		Properties props = (Properties)remote.getSystemProperties();
		os = props.getProperty("os.name");
		osversion = props.getProperty("os.version");
		database = remote.getDatabaseProductName() ;
		licenseKey = remote.getUserLicenseKey();
		Properties DBconfig = (Properties)remote.getConfig();
		dbURL = DBconfig.getProperty("mxe.db.url");
		appName = remote.getAppServerNameandVersion();		
	} %>	
	
	




<LINK rel='StyleSheet' href='../../css/popup.css'>

<html xmlns:mro>


<HEAD>

 <title>About MAXIMO</title>
 <BODY>
 
 <psdi:dialogtitle title="About Maximo" height="250" width="510"/> 

<%@ include file="../../common/system/menubarpopup.jsp" %>



  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td height="73" class="bgtable2" background="../../images/bgtile_aboutmaximo.gif">
        <table width="480" border="0" cellspacing="0" cellpadding="0" height="73">
          <tr>
            <td valign="bottom" width="10">&nbsp;</td>
            <td valign="bottom"><img src="../../images/maximologo_aboutmaximo.gif" width="179" height="27" vspace="5"></td>
            <td align="right" valign="top"><img src="../../images/mrologo_aboutmaximo.gif" width="118" height="16" vspace="3"></td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td class="bggridline1"><img src="../../images/spacer_transparentpixel.gif" width="1" height="1"></td>
    </tr>
    <tr>
      <td><img src="../../images/spacer_transparentpixel.gif" width="10" height="10"></td>
    </tr>
  </table>
  <table width="100%" border="0" cellspacing="0" cellpadding="0">
    <tr>
      <td width="10">&nbsp;</td>
      <td class="textdatalabel_left"><%=Version.productName%></td>
      <td>&nbsp;</td>
    </tr>
    <tr>
      <td colspan="3" class="bggridlinedotted">&nbsp;</td>
    </tr>
    <tr>
      <td colspan="3"><img src="../../images/spacer_transparentpixel.gif" width="10" height="10"></td>
    </tr>
    <tr>
      <td width="10">&nbsp;</td>
      <td valign="top">
        
<%	if(s != null && s.isConnected())
	{	%>
        
        <table border="0" cellspacing="0" cellpadding="2">
          <tr>
            <td class="textdatalabel_left" valign="top">App Server:<span class="texttabledata">
              <%=appName%></span></td>
          </tr>
          <tr>
            <td class="textdatalabel_left" valign="top">User Name:<span class="texttabledata">
              <%=userID%></span></td>
          </tr>
          <tr>
            <td class="textdatalabel_left">Version:<span class="texttabledata">
              <%=Version.getString()%></span></td>
          </tr>
          <tr>
            <td class="textdatalabel_left">Server OS:<span class="texttabledata">
              <%=os + " " + osversion%></span></td>
          </tr>
          <tr>
            <td class="textdatalabel_left" valign="top">License #:<span class="texttabledata">
              <%=licenseKey%></span></td>
          </tr>
        </table>
      </td>
      <td valign="top" align="center">
        <table border="0" cellspacing="0" cellpadding="2">
          <tr>
            <td class="textmessage1_centered">
            </td>
          </tr>
        </table>
      </td>
    </tr>
    <tr>
      <td colspan="3"><img src="../../images/spacer_transparentpixel.gif" width="10" height="10"></td>
    </tr>
  </table>
  <table width="100%" border="0" cellspacing="0" cellpadding="0" align="center" height="100%">
    <tr>
      <td align="right" class="bggridline1" height="1" colspan="4"><img src="../../images/spacer_transparentpixel.gif" width="1" height="1"></td>
    </tr>
    <tr valign="middle">
      <td height="25" class="bgtable1" width="10">&nbsp;</td>
      <td height="25" class="bgtable1"><span class="texttabledata">Copyright &copy;
        1993-2003 MRO Software, Inc.</span></td>
      <td align="right" class="bgtable1" height="25">&nbsp; </td>
      <td align="right" class="bgtable1" height="25" width="10">&nbsp;</td>
    </tr>
    <tr>
      <td class="bgtable1" height="100%" colspan="4">&nbsp;</td>
    </tr>
  </table>


		<div id="devTeam" style="position:absolute;top:110;left:320;width:200;height:95;border:0" >
	   <APPLET id="devTeamApplet" CODE=jsp.applet.Scroller archive="<%= request.getContextPath()%>/dynamic.jar" WIDTH=200 HEIGHT=95>
<% 	}
	else
	{ 	%>
		<center>
			 <p style="position:relative;top:100"><b>Not Connected to Server! Please Login Again.<b></p>
		</center>

		<div id="devTeam" style="position:absolute;top:205;left:10;width:320;height:115;border:0" >
	   <APPLET id="devTeamApplet" CODE=jsp.applet.Scroller archive="<%= request.getContextPath()%>/dynamic.jar" WIDTH=250 HEIGHT=115>
<% 	} 	%>

		<param name="FONTSIZE" 	value="11">
		<param name="SPACING"	value="20">
		<param name="FONTNAME" 	value="Arial">
		<param name="FGCOLOR" 	value="336699">
		<param name="BGCOLOR" 	value="FFFFFF">
		<param name="DELAY" 	value="30">
		<param name="AUTO" 		value="true">
		<param name="STARTDELAY" value="1000">
		
	</APPLET>

	</div>

	<input type=hidden id="cancel_button_hidden" onmouseover="this.focus();" onclick="javascript:self.top.hidePopupWindow();"/>

	

</BODY>

</HTML>

<%@ include file="../../common/system/footer.jsp" %>
